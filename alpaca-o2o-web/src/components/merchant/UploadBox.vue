<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { uploadFile } from '@/api/upload'

defineProps({
  modelValue: { type: String, default: '' },
  title: { type: String, default: '上传图片' },
  tip: { type: String, default: '支持 JPG / PNG 格式' },
})

const emit = defineEmits(['update:modelValue'])
const loading = ref(false)

async function handleUpload(option) {
  loading.value = true
  try {
    const data = await uploadFile(option.file)
    emit('update:modelValue', data.url)
    option.onSuccess?.(data)
    ElMessage.success('上传成功')
  } catch (error) {
    option.onError?.(error)
    ElMessage.error(error.message || '上传失败')
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="upload-box">
    <div v-if="modelValue" class="upload-box__preview">
      <img :src="modelValue" alt="上传预览" />
    </div>
    <el-upload :show-file-list="false" action="#" :http-request="handleUpload" class="upload-box__action">
      <el-button :loading="loading" plain>{{ title }}</el-button>
    </el-upload>
    <p>{{ tip }}</p>
  </div>
</template>
