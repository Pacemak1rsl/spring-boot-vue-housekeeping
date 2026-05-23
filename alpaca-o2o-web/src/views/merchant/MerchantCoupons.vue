<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import StatCard from '@/components/merchant/StatCard.vue'
import EmptyState from '@/components/merchant/EmptyState.vue'
import { COUPON_STATUS_OPTIONS } from '@/constants/merchant'
import { useMerchantCouponStore } from '@/stores/merchantCoupon'
import { useMerchantServiceStore } from '@/stores/merchantService'
import { formatArrayText, formatCouponStatus, formatCurrency } from '@/utils/merchantFormat'

const couponStore = useMerchantCouponStore()
const serviceStore = useMerchantServiceStore()
const dialogVisible = ref(false)
const saving = ref(false)
const editingId = ref(null)

const form = reactive({
  name: '',
  amount: 0,
  condition: 0,
  applyServices: [],
  startTime: '',
  endTime: '',
  totalCount: 0,
  instruction: '',
})

const serviceOptions = computed(() => serviceStore.options?.serviceNames || [])
const summary = computed(() => {
  const total = couponStore.coupons.length
  const received = couponStore.coupons.reduce((sum, item) => sum + Number(item.receivedCount || 0), 0)
  const used = couponStore.coupons.reduce((sum, item) => sum + Number(item.usedCount || 0), 0)
  const usageRate = received ? `${((used / received) * 100).toFixed(1)}%` : '0%'
  return { total, received, used, usageRate }
})

async function fetchData() {
  await Promise.all([
    couponStore.fetchCoupons(),
    serviceStore.fetchOptions(),
  ])
}

function resetForm() {
  editingId.value = null
  form.name = ''
  form.amount = 0
  form.condition = 0
  form.applyServices = []
  form.startTime = ''
  form.endTime = ''
  form.totalCount = 0
  form.instruction = ''
}

function openCreateDialog() {
  resetForm()
  dialogVisible.value = true
}

function openEditDialog(row) {
  editingId.value = row.id
  form.name = row.name
  form.amount = Number(row.amount || 0)
  form.condition = Number(row.condition || 0)
  form.applyServices = [...(row.applyServices || [])]
  form.startTime = row.startTime
  form.endTime = row.endTime
  form.totalCount = Number(row.totalCount || 0)
  form.instruction = row.instruction || ''
  dialogVisible.value = true
}

async function submitForm() {
  if (!form.name || !form.startTime || !form.endTime) {
    ElMessage.warning('请完整填写优惠券名称和有效期')
    return
  }
  saving.value = true
  try {
    const payload = { ...form }
    if (editingId.value) {
      await couponStore.updateCoupon(editingId.value, payload)
      ElMessage.success('优惠券已更新')
    } else {
      await couponStore.createCoupon(payload)
      ElMessage.success('优惠券已创建')
    }
    dialogVisible.value = false
    fetchData()
  } finally {
    saving.value = false
  }
}

async function toggleStatus(row) {
  try {
    const enable = row.status !== 'active'
    await ElMessageBox.confirm(
      enable ? `确认上架优惠券“${row.name}”吗？` : `确认下架优惠券“${row.name}”吗？`,
      enable ? '上架优惠券' : '下架优惠券',
      { type: 'warning' },
    )
    if (enable) {
      await couponStore.enableCoupon(row.id)
      ElMessage.success('优惠券已上架')
    } else {
      await couponStore.disableCoupon(row.id)
      ElMessage.success('优惠券已下架')
    }
    fetchData()
  } catch {}
}

async function handleDelete(row) {
  try {
    await ElMessageBox.confirm(`确认删除优惠券“${row.name}”吗？`, '删除优惠券', { type: 'warning' })
    await couponStore.deleteCoupon(row.id)
    ElMessage.success('优惠券已删除')
    fetchData()
  } catch {}
}

function tagType(status) {
  if (status === 'active') return 'success'
  if (status === 'disabled') return 'info'
  return 'warning'
}

onMounted(fetchData)
</script>

<template>
  <div class="merchant-page">
    <div class="merchant-page__header">
      <div>
        <h2>优惠券管理</h2>
        <p>管理店铺发券策略、有效期和领取使用情况。</p>
      </div>
      <el-button type="primary" @click="openCreateDialog">新建优惠券</el-button>
    </div>

    <div class="merchant-grid-4">
      <StatCard title="已发布优惠券" :value="summary.total" tip="当前商家侧已创建的优惠券总数" />
      <StatCard title="已领取" :value="summary.received" tip="累计已领取数量" accent="orange" />
      <StatCard title="已使用" :value="summary.used" tip="累计已核销数量" accent="green" />
      <StatCard title="使用率" :value="summary.usageRate" tip="已使用 / 已领取" accent="orange" />
    </div>

    <div class="merchant-panel">
      <el-table v-if="couponStore.coupons.length" v-loading="couponStore.loading" :data="couponStore.coupons">
        <el-table-column prop="name" label="优惠券名称" min-width="170" />
        <el-table-column label="优惠金额" min-width="120">
          <template #default="{ row }">
            {{ formatCurrency(row.amount) }}
          </template>
        </el-table-column>
        <el-table-column label="使用门槛" min-width="120">
          <template #default="{ row }">
            满 {{ formatCurrency(row.condition) }} 可用
          </template>
        </el-table-column>
        <el-table-column label="适用服务" min-width="200" show-overflow-tooltip>
          <template #default="{ row }">
            {{ formatArrayText(row.applyServices) }}
          </template>
        </el-table-column>
        <el-table-column label="有效期" min-width="220">
          <template #default="{ row }">
            {{ row.startTime }} - {{ row.endTime }}
          </template>
        </el-table-column>
        <el-table-column prop="totalCount" label="发放数量" min-width="100" />
        <el-table-column prop="receivedCount" label="已领取" min-width="90" />
        <el-table-column prop="usedCount" label="已使用" min-width="90" />
        <el-table-column label="状态" min-width="120">
          <template #default="{ row }">
            <el-tag :type="tagType(row.status)">{{ formatCouponStatus(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" fixed="right" min-width="220">
          <template #default="{ row }">
            <div class="merchant-table-actions">
              <el-button link type="primary" @click="openEditDialog(row)">编辑</el-button>
              <el-button link :type="row.status === 'active' ? 'warning' : 'success'" @click="toggleStatus(row)">
                {{ row.status === 'active' ? '下架' : '上架' }}
              </el-button>
              <el-button link type="danger" @click="handleDelete(row)">删除</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <EmptyState v-else title="暂无优惠券" description="创建首张优惠券后，这里会展示发放和使用统计。" />
    </div>

    <el-dialog v-model="dialogVisible" :title="editingId ? '编辑优惠券' : '新建优惠券'" width="760px">
      <el-form label-width="110px">
        <div class="merchant-form-grid">
          <el-form-item label="优惠券名称">
            <el-input v-model="form.name" placeholder="请输入优惠券名称" />
          </el-form-item>
          <el-form-item label="优惠金额">
            <el-input-number v-model="form.amount" :min="0" :step="5" />
          </el-form-item>
          <el-form-item label="使用门槛">
            <el-input-number v-model="form.condition" :min="0" :step="10" />
          </el-form-item>
          <el-form-item label="发放数量">
            <el-input-number v-model="form.totalCount" :min="0" :step="10" />
          </el-form-item>
          <el-form-item label="开始时间">
            <el-date-picker v-model="form.startTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="开始时间" />
          </el-form-item>
          <el-form-item label="结束时间">
            <el-date-picker v-model="form.endTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" placeholder="结束时间" />
          </el-form-item>
          <el-form-item label="适用服务" class="merchant-form-item--wide">
            <el-select v-model="form.applyServices" multiple collapse-tags collapse-tags-tooltip placeholder="选择适用服务">
              <el-option v-for="item in serviceOptions" :key="item" :label="item" :value="item" />
            </el-select>
          </el-form-item>
          <el-form-item label="使用说明" class="merchant-form-item--wide">
            <el-input v-model="form.instruction" type="textarea" :rows="4" placeholder="补充使用规则、不可叠加说明和适用场景" />
          </el-form-item>
        </div>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="submitForm">保存优惠券</el-button>
      </template>
    </el-dialog>
  </div>
</template>
