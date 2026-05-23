<script setup>
defineProps({
  timeline: { type: Array, default: () => [] },
})
</script>

<template>
  <el-timeline v-if="timeline.length">
    <el-timeline-item
      v-for="item in timeline"
      :key="`${item.label}-${item.time}`"
      :timestamp="item.time"
      type="primary"
    >
      {{ item.label }}
    </el-timeline-item>
  </el-timeline>
  <div v-else class="admin-empty-inline">暂无时间线</div>
</template>
