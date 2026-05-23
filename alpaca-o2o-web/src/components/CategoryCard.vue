<script setup>
defineProps({
  category: {
    type: Object,
    required: true,
  },
})
</script>

<template>
  <RouterLink :to="`/services?categoryType=${category.categoryType}`" class="category-card surface-card">
    <div class="category-card__icon">{{ category.iconText }}</div>
    <div class="category-card__name">{{ category.categoryName }}</div>
    <div class="text-muted">{{ category.subtitle }}</div>
  </RouterLink>
</template>

<style scoped>
.category-card {
  min-height: 158px;
  padding: 22px;
  display: flex;
  flex-direction: column;
  gap: 14px;
  transition: var(--transition-base);
}

.category-card:hover {
  transform: translateY(-4px);
  box-shadow: var(--shadow-float);
}

.category-card__icon {
  width: 52px;
  height: 52px;
  border-radius: 18px;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, rgba(47, 107, 255, 0.12), rgba(47, 107, 255, 0.24));
  color: var(--color-primary);
  font-size: 22px;
  font-weight: 800;
}

.category-card__name {
  font-size: 18px;
  font-weight: 700;
}
</style>
