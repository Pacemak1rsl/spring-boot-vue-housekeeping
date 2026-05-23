<script setup>
defineProps({
  title: { type: String, default: '' },
  value: { type: [String, Number], default: '--' },
  description: { type: String, default: '' },
})
</script>

<template>
  <div class="finance-card">
    <div class="finance-card__title">{{ title }}</div>
    <div class="finance-card__value">{{ value }}</div>
    <div v-if="description" class="finance-card__desc">{{ description }}</div>
  </div>
</template>
