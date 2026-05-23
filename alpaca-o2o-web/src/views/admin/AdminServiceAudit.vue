<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import AuditDialog from '@/components/admin/AuditDialog.vue'
import StatusTag from '@/components/admin/StatusTag.vue'
import { approveService, getAdminServiceDetail, getServiceAudits, rejectService } from '@/api/adminService'
import { SERVICE_CATEGORY_OPTIONS } from '@/constants/admin'

const loading = ref(false)
const auditVisible = ref(false)
const current = ref(null)
const pageData = ref({ records: [], total: 0, page: 1, size: 10 })
const filters = reactive({ keyword: '', categoryType: '', page: 1, size: 10 })

async function fetchData() {
  loading.value = true
  try {
    pageData.value = await getServiceAudits(filters)
  } finally {
    loading.value = false
  }
}

async function openAudit(row) {
  current.value = await getAdminServiceDetail(row.id)
  auditVisible.value = true
}

async function handleApprove() {
  await approveService(current.value.id)
  ElMessage.success('服务审核通过')
  auditVisible.value = false
  fetchData()
}

async function handleReject(reason) {
  await rejectService(current.value.id, { reason })
  ElMessage.success('服务已驳回')
  auditVisible.value = false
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
            <h2>服务审核</h2>
            <p>审核商家新提交的服务内容，审核通过后可在用户端展示。</p>
          </div>
        </div>
        <div class="admin-filter-bar">
          <el-input v-model="filters.keyword" placeholder="搜索服务 / 商家" clearable @keyup.enter="fetchData" />
          <el-select v-model="filters.categoryType" placeholder="服务分类" clearable>
            <el-option v-for="item in SERVICE_CATEGORY_OPTIONS" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
          <el-button @click="fetchData">查询</el-button>
        </div>
      </div>

      <el-table :data="pageData.records" v-loading="loading">
        <el-table-column label="服务图片" min-width="110">
          <template #default="{ row }">
            <img :src="row.coverImage" class="admin-cover" alt="服务图" />
          </template>
        </el-table-column>
        <el-table-column prop="name" label="服务名称" min-width="180" />
        <el-table-column prop="merchantName" label="所属商家" min-width="150" />
        <el-table-column prop="categoryName" label="分类" min-width="110" />
        <el-table-column prop="price" label="价格" min-width="90" />
        <el-table-column label="状态" min-width="110">
          <template #default="{ row }">
            <StatusTag :status="row.status" :text="row.statusText" />
          </template>
        </el-table-column>
        <el-table-column label="操作" min-width="180" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" @click="openAudit(row)">查看审核</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="admin-pagination">
        <el-pagination v-model:current-page="filters.page" v-model:page-size="filters.size" layout="total, prev, pager, next" :total="pageData.total" @current-change="fetchData" />
      </div>
    </div>

    <AuditDialog
      v-model="auditVisible"
      title="服务审核处理"
      :summary="current ? [
        { label: '服务名称', value: current.name },
        { label: '所属商家', value: current.merchantName },
        { label: '服务分类', value: current.categoryName },
        { label: '价格', value: `¥${current.price}` },
      ] : []"
      @approve="handleApprove"
      @reject="handleReject"
    >
      <template v-if="current">
        <img :src="current.coverImage" class="admin-cover" alt="服务图" style="margin-bottom: 18px;" />
        <div class="admin-detail-item" style="margin-bottom: 18px;">
          <span>审核说明</span>
          <strong>{{ current.rejectReason || '请核对服务图片、价格、商家归属与服务描述后再做审核。' }}</strong>
        </div>
      </template>
    </AuditDialog>
  </div>
</template>
