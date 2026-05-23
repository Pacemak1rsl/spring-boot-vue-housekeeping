<script setup>
import { onMounted, reactive, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import SectionTitle from '@/components/SectionTitle.vue'
import ServiceCard from '@/components/ServiceCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import { useServiceStore } from '@/stores/service'

const route = useRoute()
const router = useRouter()
const serviceStore = useServiceStore()

const filters = reactive({
  keyword: '',
  categoryType: 'all',
  price: 'all',
  score: 'all',
  distance: 'all',
  sort: 'recommend',
})

async function loadData() {
  await serviceStore.loadCategories()
  await serviceStore.loadServices(filters)
}

function syncQuery() {
  Object.assign(filters, {
    keyword: route.query.keyword || '',
    categoryType: route.query.categoryType || 'all',
    price: route.query.price || 'all',
    score: route.query.score || 'all',
    distance: route.query.distance || 'all',
    sort: route.query.sort || 'recommend',
  })
  loadData()
}

function applyFilters() {
  router.replace({ query: { ...filters } })
}

onMounted(syncQuery)
watch(() => route.query, syncQuery)
</script>

<template>
  <div class="page-container page-stack">
    <section class="page-banner">
      <h1>服务列表</h1>
      <p class="text-muted">按关键词、分类、价格、评分、距离和排序筛选服务。</p>
    </section>

    <section class="panel-card">
      <el-form inline label-position="top" class="service-list__filters">
        <el-form-item label="关键词">
          <el-input v-model="filters.keyword" placeholder="请输入关键词" clearable />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="filters.categoryType" placeholder="全部分类">
            <el-option label="全部分类" value="all" />
            <el-option v-for="item in serviceStore.categories" :key="item.id" :label="item.categoryName" :value="item.categoryType" />
          </el-select>
        </el-form-item>
        <el-form-item label="价格">
          <el-select v-model="filters.price">
            <el-option label="全部" value="all" />
            <el-option label="200 以内" value="0-200" />
            <el-option label="200-500" value="200-500" />
            <el-option label="500 以上" value="500+" />
          </el-select>
        </el-form-item>
        <el-form-item label="评分">
          <el-select v-model="filters.score">
            <el-option label="全部" value="all" />
            <el-option label="4.9 分以上" value="4.9" />
            <el-option label="4.8 分以上" value="4.8" />
            <el-option label="4.5 分以上" value="4.5" />
          </el-select>
        </el-form-item>
        <el-form-item label="距离">
          <el-select v-model="filters.distance">
            <el-option label="全部" value="all" />
            <el-option label="3km 内" value="3" />
            <el-option label="5km 内" value="5" />
          </el-select>
        </el-form-item>
        <el-form-item label="排序">
          <el-select v-model="filters.sort">
            <el-option label="推荐优先" value="recommend" />
            <el-option label="评分最高" value="score" />
            <el-option label="销量最高" value="sales" />
            <el-option label="价格从低到高" value="priceAsc" />
            <el-option label="价格从高到低" value="priceDesc" />
            <el-option label="距离最近" value="distance" />
          </el-select>
        </el-form-item>
        <el-form-item class="service-list__submit">
          <el-button type="primary" @click="applyFilters">应用筛选</el-button>
        </el-form-item>
      </el-form>
    </section>

    <section class="page-section">
      <SectionTitle :title="`共找到 ${serviceStore.total} 项服务`" subtitle="统一使用服务卡片布局，图片比例固定 4:3" />
      <div v-if="serviceStore.services.length" class="section-grid-4">
        <ServiceCard v-for="item in serviceStore.services" :key="item.id" :service="item" />
      </div>
      <EmptyState v-else description="当前筛选条件下暂无服务" />
    </section>
  </div>
</template>

<style scoped>
.service-list__filters {
  display: flex;
  flex-wrap: wrap;
}

.service-list__submit {
  display: flex;
  align-items: flex-end;
}
</style>
