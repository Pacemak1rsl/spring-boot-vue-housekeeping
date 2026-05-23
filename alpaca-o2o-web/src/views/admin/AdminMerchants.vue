<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import StatusTag from '@/components/admin/StatusTag.vue'
import { disableMerchant, enableMerchant, getAdminMerchantDetail, getAdminMerchants } from '@/api/adminMerchant'
import { formatArrayText } from '@/utils/adminFormat'

const loading = ref(false)
const drawerVisible = ref(false)
const detail = ref(null)
const pageData = ref({ records: [], total: 0, page: 1, size: 10 })
const filters = reactive({ keyword: '', status: '', page: 1, size: 10 })

async function fetchData() {
  loading.value = true
  try {
    pageData.value = await getAdminMerchants(filters)
  } finally {
    loading.value = false
  }
}

async function showDetail(id) {
  detail.value = await getAdminMerchantDetail(id)
  drawerVisible.value = true
}

async function toggleStatus(row, action) {
  await ElMessageBox.confirm(`确认${action === 'enable' ? '启用' : '禁用'}该商家吗？`, '操作确认', { type: 'warning' })
  await (action === 'enable' ? enableMerchant(row.id) : disableMerchant(row.id))
  ElMessage.success('操作成功')
  fetchData()
}

onMounted(fetchData)
</script>

<template>
  <div class="admin-page">
    <div class="admin-panel">
      <div class="admin-toolbar">
        <div class="admin-page__header">
          <div>
            <h2>商家管理</h2>
            <p>管理商家状态，并查看商家服务、订单与评价数据。</p>
          </div>
        </div>
        <div class="admin-filter-bar">
          <el-input v-model="filters.keyword" placeholder="搜索店铺 / 联系人 / 电话" clearable @keyup.enter="fetchData" />
          <el-select v-model="filters.status" placeholder="商家状态" clearable>
            <el-option label="正常经营" value="enabled" />
            <el-option label="已禁用" value="disabled" />
          </el-select>
          <el-button @click="fetchData">查询</el-button>
        </div>
      </div>

      <el-table :data="pageData.records" v-loading="loading">
        <el-table-column prop="name" label="商家名称" min-width="160" />
        <el-table-column prop="contactName" label="联系人" min-width="110" />
        <el-table-column prop="phone" label="联系电话" min-width="140" />
        <el-table-column label="主营服务" min-width="170">
          <template #default="{ row }">{{ formatArrayText(row.mainServices) }}</template>
        </el-table-column>
        <el-table-column prop="orderCount" label="订单数" min-width="90" />
        <el-table-column prop="score" label="评分" min-width="80" />
        <el-table-column label="状态" min-width="110">
          <template #default="{ row }">
            <StatusTag :status="row.status" :text="row.statusText" />
          </template>
        </el-table-column>
        <el-table-column label="操作" min-width="220" fixed="right">
          <template #default="{ row }">
            <div class="admin-table-actions">
              <el-button link type="primary" @click="showDetail(row.id)">查看详情</el-button>
              <el-button v-if="row.status === 'enabled'" link type="danger" @click="toggleStatus(row, 'disable')">禁用</el-button>
              <el-button v-else link type="success" @click="toggleStatus(row, 'enable')">启用</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <div class="admin-pagination">
        <el-pagination v-model:current-page="filters.page" v-model:page-size="filters.size" layout="total, prev, pager, next" :total="pageData.total" @current-change="fetchData" />
      </div>
    </div>

    <el-drawer v-model="drawerVisible" title="商家详情" size="760px">
      <template v-if="detail">
        <div class="admin-detail-grid">
          <div class="admin-detail-item"><span>商家名称</span><strong>{{ detail.name }}</strong></div>
          <div class="admin-detail-item"><span>联系人</span><strong>{{ detail.contactName }}</strong></div>
          <div class="admin-detail-item"><span>联系电话</span><strong>{{ detail.phone }}</strong></div>
          <div class="admin-detail-item"><span>主营服务</span><strong>{{ formatArrayText(detail.mainServices) }}</strong></div>
        </div>
        <div class="admin-panel" style="margin-top: 18px;">
          <div class="admin-panel__title">服务列表</div>
          <el-table :data="detail.services" size="small">
            <el-table-column prop="name" label="服务名称" min-width="150" />
            <el-table-column prop="categoryName" label="分类" min-width="110" />
            <el-table-column prop="statusText" label="状态" min-width="110" />
          </el-table>
        </div>
      </template>
    </el-drawer>
  </div>
</template>
