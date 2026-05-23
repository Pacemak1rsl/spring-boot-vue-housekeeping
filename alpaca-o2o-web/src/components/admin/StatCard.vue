<script setup>
defineProps({
  title: { type: String, default: '' },
  value: { type: [String, Number], default: '--' },
  tip: { type: String, default: '' },
  accent: { type: String, default: 'blue' },
})
</script>

<template>
  <div class="admin-stat-card" :class="`admin-stat-card--${accent}`">
    <div class="admin-stat-card__head">
      <span class="admin-stat-card__title">{{ title }}</span>
      <slot name="icon" />
    </div>
    <div class="admin-stat-card__value">{{ value }}</div>
    <div v-if="tip" class="admin-stat-card__tip">{{ tip }}</div>
  </div>
</template>
