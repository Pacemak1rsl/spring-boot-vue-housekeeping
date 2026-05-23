<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import SmsCodeButton from '@/components/SmsCodeButton.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const userStore = useUserStore()

const form = reactive({
  username: '',
  phone: '',
  code: '123456',
  password: '',
  confirmPassword: '',
  agreed: true,
})

async function submitRegister() {
  if (!form.username.trim()) {
    ElMessage.warning('请输入用户名')
    return
  }
  if (!/^1\d{10}$/.test(form.phone)) {
    ElMessage.warning('请输入正确的手机号')
    return
  }
  if (!form.code.trim()) {
    ElMessage.warning('请输入短信验证码')
    return
  }
  if (!form.password.trim() || !form.confirmPassword.trim()) {
    ElMessage.warning('请输入并确认密码')
    return
  }
  if (form.password !== form.confirmPassword) {
    ElMessage.error('两次输入的密码不一致')
    return
  }
  if (!form.agreed) {
    ElMessage.warning('请先同意用户协议')
    return
  }
  try {
    await userStore.register(form)
    ElMessage.success('注册成功，请登录')
    router.push('/login')
  } catch (error) {
    ElMessage.error(error.message || '注册失败，请稍后再试')
  }
}
</script>

<template>
  <div class="page-container register-page">
    <div class="panel-card register-page__card">
      <SectionTitle title="创建用户账号" subtitle="用于预约下单、支付和订单管理" />
      <el-form label-position="top">
        <el-form-item label="用户名">
          <el-input v-model="form.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="短信验证码">
          <div class="register-page__code">
            <el-input v-model="form.code" placeholder="请输入验证码" />
            <SmsCodeButton :phone="form.phone" scene="register" />
          </div>
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" type="password" show-password placeholder="请输入密码" />
        </el-form-item>
        <el-form-item label="确认密码">
          <el-input v-model="form.confirmPassword" type="password" show-password placeholder="请再次输入密码" />
        </el-form-item>
        <el-form-item>
          <el-checkbox v-model="form.agreed">我已阅读并同意《用户协议》</el-checkbox>
        </el-form-item>
        <el-button type="primary" size="large" class="register-page__submit" @click="submitRegister">注册账号</el-button>
      </el-form>
    </div>
  </div>
</template>

<style scoped>
.register-page {
  display: flex;
  justify-content: center;
}

.register-page__card {
  width: min(560px, 100%);
}

.register-page__code {
  display: grid;
  grid-template-columns: 1fr auto;
  gap: 12px;
}

.register-page__submit {
  width: 100%;
}
</style>
