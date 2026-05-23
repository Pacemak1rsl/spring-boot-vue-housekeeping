<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import StatusTag from '@/components/admin/StatusTag.vue'
import { getAdminReviews, hideReview, restoreReview } from '@/api/adminReview'

const loading = ref(false)
const pageData = ref({ records: [], total: 0, page: 1, size: 10 })
const filters = reactive({ serviceName: '', score: '', lowScoreOnly: false, status: '', page: 1, size: 10 })

async function fetchData() {
  loading.value = true
  try {
    pageData.value = await getAdminReviews(filters)
  } finally {
    loading.value = false
  }
}

async function toggle(row, action) {
  await ElMessageBox.confirm(`确认${action === 'hide' ? '隐藏' : '恢复'}该评价吗？`, '操作确认', { type: 'warning' })
  await (action === 'hide' ? hideReview(row.id) : restoreReview(row.id))
  ElMessage.success('操作成功')
  fetchData()
}

onMounted(fetchData)
</script>

<template>
  <div class="admin-page">
    <div class="admin-panel">
      <div class="admin-page__header">
        <div>
          <h2>评价反馈管理</h2>
          <p>查看评价、低分反馈和投诉信息，并可隐藏违规评价。</p>
        </div>
      </div>

      <div class="admin-filter-bar">
        <el-input v-model="filters.serviceName" placeholder="搜索服务 / 商家 / 用户" clearable @keyup.enter="fetchData" />
        <el-select v-model="filters.score" placeholder="评分筛选" clearable>
          <el-option v-for="score in [5,4,3,2,1]" :key="score" :label="`${score} 分`" :value="score" />
        </el-select>
        <el-select v-model="filters.status" placeholder="展示状态" clearable>
          <el-option label="展示中" value="visible" />
          <el-option label="已隐藏" value="hidden" />
        </el-select>
        <el-switch v-model="filters.lowScoreOnly" active-text="仅低分评价" />
        <el-button @click="fetchData">查询</el-button>
      </div>

      <el-table :data="pageData.records" v-loading="loading" style="margin-top: 18px;">
        <el-table-column prop="userName" label="用户昵称" min-width="100" />
        <el-table-column prop="merchantName" label="商家" min-width="140" />
        <el-table-column prop="serviceName" label="服务名称" min-width="160" />
        <el-table-column prop="orderNo" label="订单编号" min-width="160" />
        <el-table-column prop="score" label="总评分" min-width="90" />
        <el-table-column prop="content" label="评价内容" min-width="260" show-overflow-tooltip />
        <el-table-column label="状态" min-width="100">
          <template #default="{ row }">
            <StatusTag :status="row.status" :text="row.statusText" />
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="评价时间" min-width="180" />
        <el-table-column label="操作" min-width="180" fixed="right">
          <template #default="{ row }">
            <el-button v-if="row.status === 'visible'" link type="danger" @click="toggle(row, 'hide')">隐藏评价</el-button>
            <el-button v-else link type="success" @click="toggle(row, 'restore')">恢复评价</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="admin-pagination">
        <el-pagination v-model:current-page="filters.page" v-model:page-size="filters.size" layout="total, prev, pager, next" :total="pageData.total" @current-change="fetchData" />
      </div>
    </div>
  </div>
</template>
