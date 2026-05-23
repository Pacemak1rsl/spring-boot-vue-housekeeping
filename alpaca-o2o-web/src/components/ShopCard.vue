<script setup>
defineProps({
  shop: {
    type: Object,
    required: true,
  },
})
</script>

<template>
  <div class="shop-card surface-card">
    <RouterLink :to="`/shop/${shop.id}`" class="cover-landscape">
      <img :src="shop.coverImage" :alt="shop.shopName">
    </RouterLink>
    <div class="shop-card__body">
      <div class="shop-card__top">
        <div>
          <RouterLink :to="`/shop/${shop.id}`" class="shop-card__title">{{ shop.shopName }}</RouterLink>
          <div class="inline-meta">
            <span>评分 {{ shop.score }}</span>
            <span>{{ shop.serviceArea }}</span>
          </div>
        </div>
        <span class="tag-chip">{{ shop.status }}</span>
      </div>
      <p class="shop-card__desc line-clamp-2">{{ shop.mainServices }}</p>
      <div class="shop-card__actions">
        <RouterLink :to="`/shop/${shop.id}`">
          <el-button round>进入店铺</el-button>
        </RouterLink>
        <RouterLink :to="`/chat/${shop.id}`">
          <el-button type="primary" round plain>在线咨询</el-button>
        </RouterLink>
      </div>
    </div>
  </div>
</template>

<style scoped>
.shop-card {
  overflow: hidden;
}

.shop-card__body {
  padding: 18px;
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.shop-card__top {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
}

.shop-card__title {
  font-size: 18px;
  font-weight: 700;
}

.shop-card__desc {
  margin: 0;
  color: var(--color-text-secondary);
}

.shop-card__actions {
  display: flex;
  gap: 12px;
}
</style>
