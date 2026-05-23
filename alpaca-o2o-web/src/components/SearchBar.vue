<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
  modelValue: {
    type: String,
    default: '',
  },
  placeholder: {
    type: String,
    default: '搜索你需要的家政服务',
  },
})

const emit = defineEmits(['update:modelValue', 'search'])
const keyword = ref(props.modelValue)

watch(() => props.modelValue, (value) => {
  keyword.value = value
})

function triggerSearch() {
  emit('update:modelValue', keyword.value)
  emit('search', keyword.value)
}
</script>

<template>
  <div class="search-bar">
    <el-input v-model="keyword" :placeholder="placeholder" size="large" @keyup.enter="triggerSearch" />
    <el-button type="primary" size="large" @click="triggerSearch">立即搜索</el-button>
  </div>
</template>

<style scoped>
.search-bar {
  display: grid;
  grid-template-columns: 1fr auto;
  gap: 12px;
}
</style>
