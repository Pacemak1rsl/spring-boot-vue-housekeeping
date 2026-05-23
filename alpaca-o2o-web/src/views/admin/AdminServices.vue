<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import StatusTag from '@/components/admin/StatusTag.vue'
import { getAdminOptions } from '@/api/adminSettings'
import { getAdminServiceDetail, getAdminServices, offlineService } from '@/api/adminService'
import { SERVICE_CATEGORY_OPTIONS } from '@/constants/admin'

const loading = ref(false)
const drawerVisible = ref(false)
const detail = ref(null)
const pageData = ref({ records: [], total: 0, page: 1, size: 10 })
const merchantOptions = ref([])
const filters = reactive({ keyword: '', categoryType: '', merchantId: '', status: '', page: 1, size: 10 })

async function fetchOptions() {
  const data = await getAdminOptions()
  merchantOptions.value = data.merchants
}

async function fetchData() {
  loading.value = true
  try {
    pageData.value = await getAdminServices(filters)
  } finally {
    loading.value = false
  }
}

async function showDetail(id) {
  detail.value = await getAdminServiceDetail(id)
  drawerVisible.value = true
}

async function forceOffline(row) {
  await ElMessageBox.confirm('确认强制下架该服务吗？', '操作确认', { type: 'warning' })
  await offlineService(row.id)
  ElMessage.success('服务已下架')
  fetchData()
}

onMounted(async () => {
  await Promise.all([fetchOptions(), fetchData()])
})
</script>

<template>
  <div class="admin-page">
    <div class="admin-panel">
      <div class="admin-toolbar">
        <div class="admin-page__header">
          <div>
            <h2>服务管理</h2>
            <p>查看全平台服务，并支持必要时强制下架违规服务。</p>
          </div>
        </div>
        <div class="admin-filter-bar">
          <el-input v-model="filters.keyword" placeholder="搜索服务 / 商家" clearable @keyup.enter="fetchData" />
          <el-select v-model="filters.categoryType" placeholder="服务分类" clearable>
            <el-option v-for="item in SERVICE_CATEGORY_OPTIONS" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
          <el-select v-model="filters.merchantId" placeholder="所属商家" clearable>
            <el-option v-for="item in merchantOptions" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
          <el-select v-model="filters.status" placeholder="服务状态" clearable>
            <el-option label="草稿" value="draft" />
            <el-option label="待审核" value="pending_review" />
            <el-option label="已上架" value="online" />
            <el-option label="已下架" value="offline" />
            <el-option label="审核不通过" value="rejected" />
          </el-select>
          <el-button @click="fetchData">查询</el-button>
        </div>
      </div>

      <el-table :data="pageData.records" v-loading="loading">
        <el-table-column prop="name" label="服务名称" min-width="180" />
        <el-table-column prop="merchantName" label="商家" min-width="150" />
        <el-table-column prop="categoryName" label="分类" min-width="110" />
        <el-table-column prop="price" label="价格" min-width="90" />
        <el-table-column prop="sales" label="销量" min-width="90" />
        <el-table-column prop="score" label="评分" min-width="90" />
        <el-table-column label="状态" min-width="110">
          <template #default="{ row }">
            <StatusTag :status="row.status" :text="row.statusText" />
          </template>
        </el-table-column>
        <el-table-column prop="updateTime" label="更新时间" min-width="180" />
        <el-table-column label="操作" min-width="200" fixed="right">
          <template #default="{ row }">
            <div class="admin-table-actions">
              <el-button link type="primary" @click="showDetail(row.id)">查看详情</el-button>
              <el-button v-if="row.status === 'online'" link type="danger" @click="forceOffline(row)">强制下架</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <div class="admin-pagination">
        <el-pagination v-model:current-page="filters.page" v-model:page-size="filters.size" layout="total, prev, pager, next" :total="pageData.total" @current-change="fetchData" />
      </div>
    </div>

    <el-drawer v-model="drawerVisible" title="服务详情" size="620px">
      <template v-if="detail">
        <img :src="detail.coverImage" class="admin-cover" alt="服务图" />
        <div class="admin-detail-grid" style="margin-top: 18px;">
          <div class="admin-detail-item"><span>服务名称</span><strong>{{ detail.name }}</strong></div>
          <div class="admin-detail-item"><span>所属商家</span><strong>{{ detail.merchantName }}</strong></div>
          <div class="admin-detail-item"><span>服务分类</span><strong>{{ detail.categoryName }}</strong></div>
          <div class="admin-detail-item"><span>服务状态</span><strong>{{ detail.statusText }}</strong></div>
          <div class="admin-detail-item"><span>驳回原因</span><strong>{{ detail.rejectReason || '--' }}</strong></div>
        </div>
      </template>
    </el-drawer>
  </div>
</template>
