<script setup>
defineProps({
  description: {
    type: String,
    default: '暂时没有数据',
  },
})
</script>

<template>
  <div class="empty-state surface-card">
    <el-empty :description="description" />
  </div>
</template>

<style scoped>
.empty-state {
  padding: 24px 12px;
}
</style>
