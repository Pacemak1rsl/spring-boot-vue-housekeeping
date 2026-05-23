<script setup>
import { onMounted } from 'vue'
import SectionTitle from '@/components/SectionTitle.vue'
import ServiceCard from '@/components/ServiceCard.vue'
import { useRecommendStore } from '@/stores/recommend'

const recommendStore = useRecommendStore()

onMounted(async () => {
  await recommendStore.loadRecommendSections()
})
</script>

<template>
  <div class="page-container page-stack">
    <section class="page-banner">
      <h1>智能推荐</h1>
      <p class="text-muted">按新上架、评分高、销量高、距离近四种规则推荐服务。</p>
    </section>

    <section v-if="recommendStore.sections">
      <SectionTitle title="新上架服务" subtitle="最新上架的服务，抢先体验" />
      <div class="section-grid-4">
        <ServiceCard v-for="item in recommendStore.sections.newest" :key="item.id" :service="item" />
      </div>
    </section>

    <section v-if="recommendStore.sections">
      <SectionTitle title="评分最高" subtitle="优先展示综合评分更高的服务" />
      <div class="section-grid-4">
        <ServiceCard v-for="item in recommendStore.sections.highScore" :key="item.id" :service="item" />
      </div>
    </section>

    <section v-if="recommendStore.sections">
      <SectionTitle title="销量最高" subtitle="适合快速了解平台热卖服务" />
      <div class="section-grid-4">
        <ServiceCard v-for="item in recommendStore.sections.hotSales" :key="item.id" :service="item" />
      </div>
    </section>

    <section v-if="recommendStore.sections">
      <SectionTitle title="距离最近" subtitle="优先展示离你更近、响应更快的服务" />
      <div class="section-grid-4">
        <ServiceCard v-for="item in recommendStore.sections.nearby" :key="item.id" :service="item" />
      </div>
    </section>
  </div>
</template>
