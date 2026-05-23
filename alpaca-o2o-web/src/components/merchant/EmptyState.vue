<script setup>
defineProps({
  title: { type: String, default: '暂无数据' },
  description: { type: String, default: '当前条件下还没有可展示的内容。' },
})
</script>

<template>
  <div class="merchant-empty-state">
    <div class="merchant-empty-state__icon">YT</div>
    <h3>{{ title }}</h3>
    <p>{{ description }}</p>
    <slot />
  </div>
</template>
