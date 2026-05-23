<script setup>
defineProps({
  title: { type: String, default: '暂无数据' },
  description: { type: String, default: '当前筛选条件下还没有可展示的内容。' },
})
</script>

<template>
  <div class="admin-empty-state">
    <div class="admin-empty-state__icon">ALP</div>
    <h3>{{ title }}</h3>
    <p>{{ description }}</p>
    <slot />
  </div>
</template>
