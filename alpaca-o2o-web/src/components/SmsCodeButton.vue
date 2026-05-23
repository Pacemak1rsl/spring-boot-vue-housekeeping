<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { sendSmsCode } from '@/api/sms'

const props = defineProps({
  phone: {
    type: String,
    default: '',
  },
  scene: {
    type: String,
    default: 'login',
  },
})

const emit = defineEmits(['sent'])
const counting = ref(false)
const seconds = ref(60)

function startCountdown() {
  counting.value = true
  seconds.value = 60
  const timer = window.setInterval(() => {
    seconds.value -= 1
    if (seconds.value <= 0) {
      window.clearInterval(timer)
      counting.value = false
      seconds.value = 60
    }
  }, 1000)
}

async function handleSend() {
  if (!props.phone) {
    ElMessage.warning('请先输入手机号')
    return
  }
  try {
    const result = await sendSmsCode(props.phone, props.scene)
    ElMessage.success(result.message)
    emit('sent', result)
    startCountdown()
  } catch (error) {
    ElMessage.error(error.message || '验证码发送失败，请稍后再试')
  }
}
</script>

<template>
  <el-button :disabled="counting" @click="handleSend">
    {{ counting ? `${seconds}s 后重发` : '获取验证码' }}
  </el-button>
</template>
