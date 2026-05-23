<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import StatusTag from '@/components/admin/StatusTag.vue'
import { disableUser, enableUser, getAdminUserDetail, getAdminUsers } from '@/api/adminUser'

const loading = ref(false)
const drawerVisible = ref(false)
const detail = ref(null)
const filters = reactive({ keyword: '', status: '', page: 1, size: 10 })
const pageData = ref({ records: [], total: 0, page: 1, size: 10 })

async function fetchData() {
  loading.value = true
  try {
    pageData.value = await getAdminUsers(filters)
  } finally {
    loading.value = false
  }
}

async function showDetail(id) {
  detail.value = await getAdminUserDetail(id)
  drawerVisible.value = true
}

async function toggleStatus(row, action) {
  await ElMessageBox.confirm(`确认${action === 'enable' ? '启用' : '禁用'}该用户吗？`, '操作确认', { type: 'warning' })
  await (action === 'enable' ? enableUser(row.id) : disableUser(row.id))
  ElMessage.success('操作成功')
  fetchData()
  if (detail.value?.id === row.id) detail.value = await getAdminUserDetail(row.id)
}

onMounted(fetchData)
</script>

<template>
  <div class="admin-page">
    <div class="admin-panel">
      <div class="admin-toolbar">
        <div class="admin-page__header">
          <div>
            <h2>用户管理</h2>
            <p>支持用户查询、启用、禁用与订单查看。</p>
          </div>
        </div>
        <div class="admin-filter-bar">
          <el-input v-model="filters.keyword" placeholder="搜索昵称 / 手机 / 城市" clearable @keyup.enter="fetchData" />
          <el-select v-model="filters.status" placeholder="账号状态" clearable>
            <el-option label="启用中" value="enabled" />
            <el-option label="已禁用" value="disabled" />
          </el-select>
          <el-button @click="fetchData">查询</el-button>
        </div>
      </div>

      <el-table :data="pageData.records" v-loading="loading">
        <el-table-column prop="nickname" label="用户昵称" min-width="120" />
        <el-table-column prop="phone" label="手机号" min-width="140" />
        <el-table-column prop="city" label="城市" min-width="100" />
        <el-table-column prop="orderCount" label="订单数" min-width="90" />
        <el-table-column prop="registerTime" label="注册时间" min-width="180" />
        <el-table-column label="账号状态" min-width="110">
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
        <el-pagination
          v-model:current-page="filters.page"
          v-model:page-size="filters.size"
          layout="total, prev, pager, next"
          :total="pageData.total"
          @current-change="fetchData"
        />
      </div>
    </div>

    <el-drawer v-model="drawerVisible" title="用户详情" size="560px">
      <template v-if="detail">
        <div class="admin-detail-grid">
          <div class="admin-detail-item"><span>昵称</span><strong>{{ detail.nickname }}</strong></div>
          <div class="admin-detail-item"><span>手机号</span><strong>{{ detail.phone }}</strong></div>
          <div class="admin-detail-item"><span>城市</span><strong>{{ detail.city }}</strong></div>
          <div class="admin-detail-item"><span>状态</span><strong>{{ detail.statusText }}</strong></div>
          <div class="admin-detail-item"><span>注册时间</span><strong>{{ detail.registerTime }}</strong></div>
          <div class="admin-detail-item"><span>备注</span><strong>{{ detail.remark }}</strong></div>
        </div>
        <div class="admin-panel" style="margin-top: 18px;">
          <div class="admin-panel__title">用户订单</div>
          <el-table :data="detail.orders" size="small">
            <el-table-column prop="orderNo" label="订单编号" min-width="160" />
            <el-table-column prop="serviceName" label="服务名称" min-width="150" />
            <el-table-column prop="merchantName" label="商家" min-width="140" />
            <el-table-column prop="orderStatusText" label="订单状态" min-width="110" />
          </el-table>
        </div>
      </template>
    </el-drawer>
  </div>
</template>
