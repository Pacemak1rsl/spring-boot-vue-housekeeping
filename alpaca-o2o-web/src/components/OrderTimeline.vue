<script setup>
defineProps({
  items: {
    type: Array,
    default: () => [],
  },
})
</script>

<template>
  <el-timeline>
    <el-timeline-item
      v-for="item in items"
      :key="`${item.label}-${item.time}`"
      :timestamp="item.time"
      placement="top"
      color="#2F6BFF"
    >
      <div class="order-timeline__label">{{ item.label }}</div>
      <div class="text-muted">{{ item.desc }}</div>
    </el-timeline-item>
  </el-timeline>
</template>

<style scoped>
.order-timeline__label {
  font-weight: 700;
  margin-bottom: 6px;
}
</style>
