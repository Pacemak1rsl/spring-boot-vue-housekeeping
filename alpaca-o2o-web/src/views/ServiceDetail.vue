<script setup>
import { onMounted } from 'vue'
import { useRoute } from 'vue-router'
import SectionTitle from '@/components/SectionTitle.vue'
import PriceText from '@/components/PriceText.vue'
import ServiceCard from '@/components/ServiceCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import { useServiceStore } from '@/stores/service'

const route = useRoute()
const serviceStore = useServiceStore()

onMounted(async () => {
  await serviceStore.loadServiceDetail(route.params.id)
})
</script>

<template>
  <div class="page-container page-stack" v-if="serviceStore.currentService">
    <section class="split-layout-wide">
      <div class="panel-card">
        <div class="cover-4-3">
          <img :src="serviceStore.currentService.coverImage" :alt="serviceStore.currentService.serviceName">
        </div>
      </div>

      <div class="panel-card">
        <div class="tag-list">
          <span v-for="tag in serviceStore.currentService.tags" :key="tag" class="tag-chip">{{ tag }}</span>
        </div>
        <h1 class="service-detail__title">{{ serviceStore.currentService.serviceName }}</h1>
        <p class="text-muted">{{ serviceStore.currentService.description }}</p>
        <div class="inline-meta">
          <span>评分 {{ serviceStore.currentService.score }}</span>
          <span>销量 {{ serviceStore.currentService.sales }}</span>
          <span>距离 {{ serviceStore.currentService.distance }}km</span>
          <span>服务时长 {{ serviceStore.currentService.duration }}</span>
        </div>
        <PriceText :price="serviceStore.currentService.price" :original-price="serviceStore.currentService.originalPrice" size="lg" />
        <div class="text-muted">服务商家：{{ serviceStore.currentService.shop.shopName }}</div>
        <div class="text-muted">服务区域：{{ serviceStore.currentService.serviceArea }}</div>
        <div class="service-detail__actions">
          <RouterLink :to="`/order/submit/${serviceStore.currentService.id}`">
            <el-button type="primary" size="large" round>立即预约</el-button>
          </RouterLink>
          <RouterLink :to="`/chat/${serviceStore.currentService.shop.id}`">
            <el-button size="large" round plain>在线咨询</el-button>
          </RouterLink>
          <RouterLink :to="`/shop/${serviceStore.currentService.shop.id}`">
            <el-button size="large" round>进入店铺</el-button>
          </RouterLink>
        </div>
      </div>
    </section>

    <section class="panel-card">
      <el-tabs>
        <el-tab-pane label="服务介绍">
          <p class="text-muted service-detail__paragraph">{{ serviceStore.currentService.description }}</p>
          <div class="inline-meta">
            <span>所属分类：{{ serviceStore.currentService.categoryName }}</span>
            <span>默认券信息：{{ serviceStore.currentService.couponText }}</span>
          </div>
        </el-tab-pane>
        <el-tab-pane label="服务流程">
          <ul class="list-reset service-detail__list">
            <li v-for="item in serviceStore.currentService.processList" :key="item">{{ item }}</li>
          </ul>
        </el-tab-pane>
        <el-tab-pane label="服务保障">
          <ul class="list-reset service-detail__list">
            <li v-for="item in serviceStore.currentService.guaranteeList" :key="item">{{ item }}</li>
          </ul>
          <SectionTitle title="预约须知" subtitle="下单前请留意这些说明" />
          <ul class="list-reset service-detail__list">
            <li v-for="item in serviceStore.currentService.noticeList" :key="item">{{ item }}</li>
          </ul>
        </el-tab-pane>
        <el-tab-pane :label="`用户评价（${serviceStore.currentService.reviewCount}）`">
          <div v-if="serviceStore.currentService.reviews.length" class="service-detail__reviews">
            <div v-for="item in serviceStore.currentService.reviews" :key="item.id" class="surface-card service-detail__review">
              <div class="service-detail__review-head">
                <strong>{{ item.userName }}</strong>
                <span class="text-light">{{ item.createTime }}</span>
              </div>
              <div class="inline-meta">
                <span>综合 {{ item.score }}</span>
                <span>态度 {{ item.attitudeScore }}</span>
                <span>质量 {{ item.qualityScore }}</span>
                <span>准时 {{ item.punctualScore }}</span>
              </div>
              <p class="text-muted">{{ item.content }}</p>
            </div>
          </div>
          <EmptyState v-else description="当前服务还没有用户评价" />
        </el-tab-pane>
      </el-tabs>
    </section>

    <section class="page-section">
      <SectionTitle title="同店更多服务" subtitle="统一详情页设计，可继续查看其他服务" />
      <div class="section-grid-3">
        <ServiceCard v-for="item in serviceStore.currentService.relatedServices" :key="item.id" :service="item" />
      </div>
    </section>
  </div>
</template>

<style scoped>
.service-detail__title {
  margin: 14px 0 12px;
  font-size: 34px;
}

.service-detail__actions {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin-top: 20px;
}

.service-detail__paragraph {
  line-height: 1.9;
}

.service-detail__list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.service-detail__list li {
  padding: 14px 16px;
  border-radius: 16px;
  background: #f8faff;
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
