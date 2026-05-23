<script setup>
import PriceText from './PriceText.vue'

defineProps({
  service: {
    type: Object,
    required: true,
  },
})
</script>

<template>
  <div class="service-card surface-card">
    <RouterLink :to="`/service/${service.id}`" class="service-card__cover cover-4-3">
      <img :src="service.coverImage" :alt="service.serviceName">
    </RouterLink>

    <div class="service-card__body">
      <RouterLink :to="`/service/${service.id}`" class="service-card__title line-clamp-2">
        {{ service.serviceName }}
      </RouterLink>
      <p class="service-card__desc line-clamp-2">{{ service.description }}</p>

      <div class="inline-meta">
        <span>评分 {{ service.score }}</span>
        <span>销量 {{ service.sales }}</span>
        <span>{{ service.distance }}km</span>
      </div>

      <div class="tag-list">
        <span v-for="tag in service.tags.slice(0, 2)" :key="tag" class="tag-chip">{{ tag }}</span>
      </div>

      <div class="service-card__footer">
        <PriceText :price="service.price" :original-price="service.originalPrice" />
        <RouterLink :to="`/order/submit/${service.id}`">
          <el-button type="primary" round>立即预约</el-button>
        </RouterLink>
      </div>
    </div>
  </div>
</template>

<style scoped>
.service-card {
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

.service-card__body {
  padding: 18px;
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.service-card__title {
  font-size: 18px;
  font-weight: 700;
}

.service-card__desc {
  margin: 0;
  color: var(--color-text-secondary);
  min-height: 44px;
}

.service-card__footer {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
}
</style>
