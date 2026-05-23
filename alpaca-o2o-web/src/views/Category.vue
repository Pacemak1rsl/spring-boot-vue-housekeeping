<script setup>
import { onMounted } from 'vue'
import CategoryCard from '@/components/CategoryCard.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import { useServiceStore } from '@/stores/service'

const serviceStore = useServiceStore()

onMounted(async () => {
  await serviceStore.loadCategories()
})
</script>

<template>
  <div class="page-container page-stack">
    <section class="page-banner">
      <h1>服务分类</h1>
      <p class="text-muted">涵盖保洁、清洗、维修、搬家、陪护等核心家政服务类型，快速找到所需服务。</p>
    </section>

    <section class="page-section">
      <SectionTitle title="全部分类" subtitle="点击任意分类卡片进入对应服务列表" />
      <div class="section-grid-4">
        <CategoryCard v-for="item in serviceStore.categories" :key="item.id" :category="item" />
      </div>
    </section>
  </div>
</template>
