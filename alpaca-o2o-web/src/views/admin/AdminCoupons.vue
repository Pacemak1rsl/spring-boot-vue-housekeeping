<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import StatusTag from '@/components/admin/StatusTag.vue'
import {
  createAdminCoupon,
  deleteAdminCoupon,
  disableAdminCoupon,
  enableAdminCoupon,
  getAdminCoupons,
  updateAdminCoupon,
} from '@/api/adminCoupon'

const loading = ref(false)
const dialogVisible = ref(false)
const editingId = ref(null)
const pageData = ref({ records: [], total: 0, page: 1, size: 10 })
const filters = reactive({ keyword: '', status: '', page: 1, size: 10 })
const form = reactive({
  name: '',
  amount: 20,
  condition: 100,
  applyCategory: '家政保洁',
  startTime: '',
  endTime: '',
  totalCount: 100,
})

function resetForm() {
  Object.assign(form, { name: '', amount: 20, condition: 100, applyCategory: '家政保洁', startTime: '', endTime: '', totalCount: 100 })
  editingId.value = null
}

async function fetchData() {
  loading.value = true
  try {
    pageData.value = await getAdminCoupons(filters)
  } finally {
    loading.value = false
  }
}

function openCreate() {
  resetForm()
  dialogVisible.value = true
}

function openEdit(row) {
  editingId.value = row.id
  Object.assign(form, row)
  dialogVisible.value = true
}

async function submitForm() {
  if (editingId.value) await updateAdminCoupon(editingId.value, form)
  else await createAdminCoupon(form)
  ElMessage.success('优惠券已保存')
  dialogVisible.value = false
  fetchData()
}

async function handleAction(row, action) {
  if (action === 'enable') await enableAdminCoupon(row.id)
  if (action === 'disable') await disableAdminCoupon(row.id)
  if (action === 'delete') {
    await ElMessageBox.confirm('确认删除该优惠券吗？', '删除确认', { type: 'warning' })
    await deleteAdminCoupon(row.id)
  }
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
            <h2>优惠券管理</h2>
            <p>统一管理平台优惠券和商家优惠券，并查看发放与使用情况。</p>
          </div>
        </div>
        <div class="admin-filter-bar">
          <el-input v-model="filters.keyword" placeholder="搜索优惠券 / 分类" clearable @keyup.enter="fetchData" />
          <el-select v-model="filters.status" placeholder="状态" clearable>
            <el-option label="已上架" value="active" />
            <el-option label="已下架" value="disabled" />
            <el-option label="已过期" value="ended" />
          </el-select>
          <el-button @click="fetchData">查询</el-button>
          <el-button type="primary" @click="openCreate">新建优惠券</el-button>
        </div>
      </div>

      <el-table :data="pageData.records" v-loading="loading">
        <el-table-column prop="name" label="优惠券名称" min-width="160" />
        <el-table-column prop="creatorType" label="创建方" min-width="100" />
        <el-table-column prop="amount" label="优惠金额" min-width="90" />
        <el-table-column prop="condition" label="使用门槛" min-width="90" />
        <el-table-column prop="applyCategory" label="适用分类" min-width="110" />
        <el-table-column prop="receivedCount" label="已领取" min-width="90" />
        <el-table-column prop="usedCount" label="已使用" min-width="90" />
        <el-table-column label="状态" min-width="100">
          <template #default="{ row }"><StatusTag :status="row.status" :text="row.statusText" /></template>
        </el-table-column>
        <el-table-column label="操作" min-width="240" fixed="right">
          <template #default="{ row }">
            <div class="admin-table-actions">
              <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
              <el-button v-if="row.status !== 'active'" link type="success" @click="handleAction(row, 'enable')">上架</el-button>
              <el-button v-else link type="warning" @click="handleAction(row, 'disable')">下架</el-button>
              <el-button link type="danger" @click="handleAction(row, 'delete')">删除</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <div class="admin-pagination">
        <el-pagination v-model:current-page="filters.page" v-model:page-size="filters.size" layout="total, prev, pager, next" :total="pageData.total" @current-change="fetchData" />
      </div>
    </div>

    <el-dialog v-model="dialogVisible" :title="editingId ? '编辑优惠券' : '新建优惠券'" width="680px">
      <el-form label-position="top" class="admin-form-grid">
        <el-form-item label="优惠券名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="适用分类"><el-input v-model="form.applyCategory" /></el-form-item>
        <el-form-item label="优惠金额"><el-input-number v-model="form.amount" :min="1" /></el-form-item>
        <el-form-item label="使用门槛"><el-input-number v-model="form.condition" :min="0" /></el-form-item>
        <el-form-item label="开始时间"><el-input v-model="form.startTime" /></el-form-item>
        <el-form-item label="结束时间"><el-input v-model="form.endTime" /></el-form-item>
        <el-form-item label="发放数量"><el-input-number v-model="form.totalCount" :min="1" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>
