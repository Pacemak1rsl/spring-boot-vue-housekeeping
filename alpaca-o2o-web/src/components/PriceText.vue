<script setup>
import { computed } from 'vue'

const props = defineProps({
  price: {
    type: Number,
    required: true,
  },
  originalPrice: {
    type: Number,
    default: 0,
  },
  size: {
    type: String,
    default: 'md',
  },
})

const fontSize = computed(() => ({ sm: '16px', md: '22px', lg: '30px' }[props.size] || '22px'))
</script>

<template>
  <div class="price-text">
    <span class="price-text__current" :style="{ fontSize }">¥{{ Number(price).toFixed(0) }}</span>
    <span v-if="originalPrice" class="price-text__origin">¥{{ Number(originalPrice).toFixed(0) }}</span>
  </div>
</template>

<style scoped>
.price-text {
  display: inline-flex;
  align-items: baseline;
  gap: 10px;
}

.price-text__current {
  color: var(--color-accent);
  font-weight: 800;
  line-height: 1;
}

.price-text__origin {
  color: var(--color-text-light);
  text-decoration: line-through;
  font-size: 14px;
}
</style>
