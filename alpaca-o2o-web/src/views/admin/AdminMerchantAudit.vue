<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import AuditDialog from '@/components/admin/AuditDialog.vue'
import StatusTag from '@/components/admin/StatusTag.vue'
import { approveMerchantApplication, getMerchantApplicationDetail, getMerchantApplications, rejectMerchantApplication } from '@/api/adminMerchant'

const loading = ref(false)
const auditVisible = ref(false)
const current = ref(null)
const pageData = ref({ records: [], total: 0, page: 1, size: 10 })
const filters = reactive({ keyword: '', status: '', page: 1, size: 10 })

async function fetchData() {
  loading.value = true
  try {
    pageData.value = await getMerchantApplications(filters)
  } finally {
    loading.value = false
  }
}

async function openAudit(row) {
  current.value = await getMerchantApplicationDetail(row.id)
  auditVisible.value = true
}

async function handleApprove() {
  await approveMerchantApplication(current.value.id)
  ElMessage.success('审核通过')
  auditVisible.value = false
  fetchData()
}

async function handleReject(reason) {
  await rejectMerchantApplication(current.value.id, { reason })
  ElMessage.success('已驳回申请')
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
            <h2>商家入驻审核</h2>
            <p>审核商家资料、联系人、资质材料与主营服务信息。</p>
          </div>
        </div>
        <div class="admin-filter-bar">
          <el-input v-model="filters.keyword" placeholder="搜索店铺 / 联系人 / 电话" clearable @keyup.enter="fetchData" />
          <el-select v-model="filters.status" placeholder="审核状态" clearable>
            <el-option label="待审核" value="pending" />
            <el-option label="已通过" value="approved" />
            <el-option label="已驳回" value="rejected" />
          </el-select>
          <el-button @click="fetchData">查询</el-button>
        </div>
      </div>

      <el-table :data="pageData.records" v-loading="loading">
        <el-table-column prop="shopName" label="店铺名称" min-width="160" />
        <el-table-column prop="contactName" label="联系人" min-width="110" />
        <el-table-column prop="phone" label="联系电话" min-width="140" />
        <el-table-column prop="mainServiceType" label="主营服务" min-width="120" />
        <el-table-column prop="createTime" label="申请时间" min-width="180" />
        <el-table-column label="审核状态" min-width="110">
          <template #default="{ row }">
            <StatusTag :status="row.status" :text="row.statusText" />
          </template>
        </el-table-column>
        <el-table-column label="操作" min-width="180" fixed="right">
          <template #default="{ row }">
            <div class="admin-table-actions">
              <el-button link type="primary" @click="openAudit(row)">查看审核</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <div class="admin-pagination">
        <el-pagination v-model:current-page="filters.page" v-model:page-size="filters.size" layout="total, prev, pager, next" :total="pageData.total" @current-change="fetchData" />
      </div>
    </div>

    <AuditDialog
      v-model="auditVisible"
      title="商家入驻审核"
      :summary="current ? [
        { label: '店铺名称', value: current.shopName },
        { label: '联系人', value: current.contactName },
        { label: '联系电话', value: current.phone },
        { label: '主营服务', value: current.mainServiceType },
      ] : []"
      @approve="handleApprove"
      @reject="handleReject"
    >
      <template v-if="current">
        <div class="admin-detail-grid" style="margin-bottom: 18px;">
          <div class="admin-detail-item"><span>店铺地址</span><strong>{{ current.address }}</strong></div>
          <div class="admin-detail-item"><span>服务区域</span><strong>{{ current.serviceArea }}</strong></div>
          <div class="admin-detail-item"><span>营业时间</span><strong>{{ current.businessHours }}</strong></div>
          <div class="admin-detail-item"><span>登录账号</span><strong>{{ current.account }}</strong></div>
        </div>
        <div class="admin-panel__desc" style="margin-bottom: 18px;">{{ current.description }}</div>
        <div class="admin-cover-list" style="margin-bottom: 18px;">
          <img v-for="item in current.licenses" :key="item" :src="item" alt="资质材料" />
        </div>
      </template>
    </AuditDialog>
  </div>
</template>
