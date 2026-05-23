<script setup>
import { onMounted, ref } from 'vue'
import { useRoute } from 'vue-router'
import SectionTitle from '@/components/SectionTitle.vue'
import ServiceCard from '@/components/ServiceCard.vue'
import { getShopDetail } from '@/api/shop'

const route = useRoute()
const detail = ref(null)

onMounted(async () => {
  detail.value = await getShopDetail(route.params.id)
})
</script>

<template>
  <div class="page-container page-stack" v-if="detail">
    <section class="page-banner shop-detail__banner">
      <div class="shop-detail__info">
        <div class="shop-detail__head">
          <img :src="detail.logo" :alt="detail.shopName">
          <div>
            <h1>{{ detail.shopName }}</h1>
            <div class="inline-meta">
              <span>评分 {{ detail.score }}</span>
              <span>{{ detail.status }}</span>
              <span>{{ detail.businessHours }}</span>
            </div>
          </div>
        </div>
        <p class="text-muted">{{ detail.description }}</p>
        <div class="inline-meta">
          <span>主营服务：{{ detail.mainServices }}</span>
          <span>服务区域：{{ detail.serviceArea }}</span>
          <span>联系电话：{{ detail.phone }}</span>
        </div>
        <div class="text-muted">商家地址：{{ detail.location?.address || detail.address || '暂无' }}</div>
        <div class="shop-detail__actions">
          <RouterLink :to="`/chat/${detail.id}`">
            <el-button type="primary" round>在线咨询</el-button>
          </RouterLink>
        </div>
      </div>
      <div class="cover-landscape shop-detail__cover">
        <img :src="detail.coverImage" :alt="detail.shopName">
      </div>
    </section>

    <section class="page-section">
      <SectionTitle title="商家服务" subtitle="统一服务卡片风格展示该商家的服务项目" />
      <div class="section-grid-3">
        <ServiceCard v-for="item in detail.services" :key="item.id" :service="item" />
      </div>
    </section>

    <section class="panel-card">
      <SectionTitle title="用户评价" subtitle="服务详情页和商家详情页共用评价数据" />
      <div class="service-detail__reviews">
        <div v-for="item in detail.reviews" :key="item.id" class="surface-card service-detail__review">
          <div class="service-detail__review-head">
            <strong>{{ item.userName }}</strong>
            <span class="text-light">{{ item.createTime }}</span>
          </div>
          <div class="inline-meta">
            <span>{{ item.serviceName }}</span>
            <span>评分 {{ item.score }}</span>
          </div>
          <p class="text-muted">{{ item.content }}</p>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
.shop-detail__banner {
  display: grid;
  grid-template-columns: minmax(0, 1fr) 420px;
  gap: 24px;
  align-items: center;
}

.shop-detail__head {
  display: flex;
  gap: 16px;
  align-items: center;
}

.shop-detail__head img {
  width: 78px;
  height: 78px;
  border-radius: 24px;
  object-fit: cover;
}

.shop-detail__head h1 {
  margin: 0 0 10px;
}

.shop-detail__actions {
  display: flex;
  gap: 12px;
  margin-top: 18px;
}

.shop-detail__cover {
  min-height: 280px;
}

.service-detail__reviews {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.service-detail__review {
  padding: 18px;
}

.service-detail__review-head {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  margin-bottom: 10px;
}
</style>
