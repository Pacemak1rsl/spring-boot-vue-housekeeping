<script setup>
defineProps({
  title: { type: String, default: '' },
  value: { type: [String, Number], default: '--' },
  tip: { type: String, default: '' },
  accent: { type: String, default: 'blue' },
})
</script>

<template>
  <div class="merchant-stat-card" :class="`merchant-stat-card--${accent}`">
    <div class="merchant-stat-card__head">
      <span class="merchant-stat-card__title">{{ title }}</span>
      <slot name="icon" />
    </div>
    <div class="merchant-stat-card__value">{{ value }}</div>
    <div v-if="tip" class="merchant-stat-card__tip">{{ tip }}</div>
  </div>
</template>
