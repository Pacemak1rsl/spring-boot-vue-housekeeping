<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import EmptyState from '@/components/merchant/EmptyState.vue'
import ServiceStatusTag from '@/components/merchant/ServiceStatusTag.vue'
import { SERVICE_CATEGORIES, SERVICE_STATUS_OPTIONS, resolveServiceDisplayStatus } from '@/constants/merchant'
import { useMerchantServiceStore } from '@/stores/merchantService'
import { formatCurrency } from '@/utils/merchantFormat'

const router = useRouter()
const serviceStore = useMerchantServiceStore()
const loading = ref(false)
const drawerVisible = ref(false)
const detail = ref(null)

const filters = reactive({
  keyword: '',
  categoryType: '',
  status: '',
})

async function fetchData() {
  loading.value = true
  try {
    await serviceStore.fetchServices(filters)
  } finally {
    loading.value = false
  }
}

async function showDetail(id) {
  detail.value = await serviceStore.fetchServiceDetail(id)
  drawerVisible.value = true
}

async function handleDelete(row) {
  try {
    await ElMessageBox.confirm('确认删除该服务吗？', '删除确认', { type: 'warning' })
    await serviceStore.remove(row.id)
    ElMessage.success('服务已删除')
    fetchData()
  } catch {}
}

async function handleOnline(row) {
  await serviceStore.goOnline(row.id)
  ElMessage.success('服务已上架')
  fetchData()
}

async function handleOffline(row) {
  await serviceStore.goOffline(row.id)
  ElMessage.success('服务已下架')
  fetchData()
}

onMounted(fetchData)
</script>

<template>
  <div class="merchant-page">
    <div class="merchant-panel">
      <div class="merchant-toolbar">
        <div class="merchant-page__header">
          <div>
            <h2>服务管理</h2>
            <p>查看当前店铺所有服务，支持发布、编辑、上下架和删除。</p>
          </div>
        </div>
        <div class="merchant-filter-bar">
          <el-input v-model="filters.keyword" placeholder="搜索服务名称" clearable @keyup.enter="fetchData" />
          <el-select v-model="filters.categoryType" placeholder="分类筛选" clearable>
            <el-option v-for="item in SERVICE_CATEGORIES" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
          <el-select v-model="filters.status" placeholder="状态筛选" clearable>
            <el-option v-for="item in SERVICE_STATUS_OPTIONS" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
          <el-button @click="fetchData">查询</el-button>
          <el-button type="primary" @click="router.push('/merchant/service/create')">发布服务</el-button>
        </div>
      </div>

      <el-table v-if="serviceStore.services.length" :data="serviceStore.services" v-loading="loading" style="margin-top: 18px;">
        <el-table-column label="服务图片" min-width="110">
          <template #default="{ row }">
            <img :src="row.coverImage" alt="服务图片" style="width: 72px; height: 72px; border-radius: 16px; object-fit: cover;" />
          </template>
        </el-table-column>
        <el-table-column prop="name" label="服务名称" min-width="180" />
        <el-table-column prop="categoryName" label="服务分类" min-width="110" />
        <el-table-column label="价格" min-width="100">
          <template #default="{ row }">
            {{ formatCurrency(row.price) }}
          </template>
        </el-table-column>
        <el-table-column prop="sales" label="销量" min-width="90" />
        <el-table-column prop="score" label="评分" min-width="90" />
        <el-table-column label="状态" min-width="120">
          <template #default="{ row }">
            <ServiceStatusTag :status="resolveServiceDisplayStatus(row)" />
          </template>
        </el-table-column>
        <el-table-column prop="updateTime" label="更新时间" min-width="180" />
        <el-table-column label="操作" min-width="240" fixed="right">
          <template #default="{ row }">
            <div class="merchant-table-actions">
              <el-button link type="primary" @click="router.push(`/merchant/service/edit/${row.id}`)">编辑</el-button>
              <el-button link type="primary" @click="showDetail(row.id)">查看详情</el-button>
              <el-button v-if="resolveServiceDisplayStatus(row) === 'online'" link type="warning" @click="handleOffline(row)">下架</el-button>
              <el-button v-else-if="resolveServiceDisplayStatus(row) === 'offline'" link type="success" @click="handleOnline(row)">上架</el-button>
              <el-button link type="danger" @click="handleDelete(row)">删除</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <EmptyState v-else title="暂无服务数据" description="先发布一个服务，之后就可以在这里进行上下架和编辑管理。" />
    </div>

    <el-drawer v-model="drawerVisible" title="服务详情" size="620px">
      <template v-if="detail">
        <img :src="detail.coverImage" alt="服务封面" style="width: 100%; height: 220px; border-radius: 20px; object-fit: cover;" />
        <div class="merchant-detail-grid" style="margin-top: 18px;">
          <div class="merchant-detail-item"><span>服务名称</span><strong>{{ detail.name }}</strong></div>
          <div class="merchant-detail-item"><span>服务分类</span><strong>{{ detail.categoryName }}</strong></div>
          <div class="merchant-detail-item"><span>服务价格</span><strong>{{ formatCurrency(detail.price) }}</strong></div>
          <div class="merchant-detail-item"><span>服务时长</span><strong>{{ detail.duration }}</strong></div>
          <div class="merchant-detail-item merchant-detail-item--wide"><span>服务简介</span><strong>{{ detail.description }}</strong></div>
        </div>
      </template>
    </el-drawer>
  </div>
</template>
