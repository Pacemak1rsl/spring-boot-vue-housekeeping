<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
  modelValue: {
    type: Boolean,
    default: false,
  },
  title: {
    type: String,
    default: '选择服务地址',
  },
})

const emit = defineEmits(['update:modelValue', 'confirm'])

const address = ref('')
const lng = ref(null)
const lat = ref(null)

watch(() => props.modelValue, (value) => {
  if (!value) {
    address.value = ''
    lng.value = null
    lat.value = null
  }
})

function handleConfirm() {
  if (!address.value.trim()) return
  emit('confirm', {
    fullAddress: address.value.trim(),
    lng: lng.value || 0,
    lat: lat.value || 0,
  })
  handleClose()
}

function handleClose() {
  emit('update:modelValue', false)
}
</script>

<template>
  <el-dialog :model-value="modelValue" :title="title" width="500px" @close="handleClose">
    <div class="address-picker">
      <el-form label-position="top">
        <el-form-item label="详细地址">
          <el-input
            v-model="address"
            type="textarea"
            :rows="3"
            placeholder="请输入详细地址，如：XX市XX区XX街道XX小区XX号"
          />
        </el-form-item>
      </el-form>
    </div>

    <template #footer>
      <el-button @click="handleClose">取消</el-button>
      <el-button type="primary" :disabled="!address.trim()" @click="handleConfirm">确认选择</el-button>
    </template>
  </el-dialog>
</template>

<style scoped>
.address-picker {
  padding: 10px 0;
}
</style>
