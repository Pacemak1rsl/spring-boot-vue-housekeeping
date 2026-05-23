<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import StatusTag from '@/components/admin/StatusTag.vue'
import { getAdminOptions } from '@/api/adminSettings'
import { getAdminOrders, markOrderAbnormal, refundOrder } from '@/api/adminOrder'
import { SERVICE_CATEGORY_OPTIONS } from '@/constants/admin'

const router = useRouter()
const loading = ref(false)
const options = ref({ merchants: [], users: [] })
const pageData = ref({ records: [], total: 0, page: 1, size: 10 })
const filters = reactive({
  keyword: '',
  userId: '',
  merchantId: '',
  categoryType: '',
  orderStatus: '',
  payStatus: '',
  dateRange: [],
  page: 1,
  size: 10,
})

async function fetchOptions() {
  options.value = await getAdminOptions()
}

async function fetchData() {
  loading.value = true
  try {
    pageData.value = await getAdminOrders(filters)
  } finally {
    loading.value = false
  }
}

async function handleAbnormal(row) {
  await ElMessageBox.confirm('确认标记该订单为异常订单吗？', '操作确认', { type: 'warning' })
  await markOrderAbnormal(row.id)
  ElMessage.success('订单已标记异常')
  fetchData()
}

async function handleRefund(row) {
  await ElMessageBox.confirm('确认处理该订单退款吗？', '退款确认', { type: 'warning' })
  await refundOrder(row.id)
  ElMessage.success('退款已处理')
  fetchData()
}

onMounted(async () => {
  await Promise.all([fetchOptions(), fetchData()])
})
</script>

<template>
  <div class="admin-page">
    <div class="admin-panel">
      <div class="admin-page__header">
        <div>
          <h2>订单管理</h2>
          <p>监管全平台订单、支付状态、异常订单与退款流程。</p>
        </div>
      </div>

      <div class="admin-filter-bar">
        <el-input v-model="filters.keyword" placeholder="搜索订单 / 用户 / 商家 / 服务" clearable @keyup.enter="fetchData" />
        <el-select v-model="filters.userId" placeholder="用户" clearable>
          <el-option v-for="item in options.users" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-select v-model="filters.merchantId" placeholder="商家" clearable>
          <el-option v-for="item in options.merchants" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-select v-model="filters.categoryType" placeholder="服务分类" clearable>
          <el-option v-for="item in SERVICE_CATEGORY_OPTIONS" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-select v-model="filters.orderStatus" placeholder="订单状态" clearable>
          <el-option label="待支付" value="pending_payment" />
          <el-option label="待接单" value="pending_accept" />
          <el-option label="服务中" value="in_service" />
          <el-option label="待评价" value="pending_review" />
          <el-option label="已评价" value="reviewed" />
          <el-option label="已取消" value="canceled" />
          <el-option label="退款中" value="refunding" />
          <el-option label="已退款" value="refunded" />
        </el-select>
        <el-select v-model="filters.payStatus" placeholder="支付状态" clearable>
          <el-option label="未支付" value="unpaid" />
          <el-option label="已支付" value="paid" />
          <el-option label="退款中" value="refunding" />
          <el-option label="已退款" value="refunded" />
        </el-select>
        <el-date-picker v-model="filters.dateRange" type="daterange" value-format="YYYY-MM-DD" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" />
        <el-button @click="fetchData">查询</el-button>
      </div>

      <el-table :data="pageData.records" v-loading="loading" style="margin-top: 18px;">
        <el-table-column prop="orderNo" label="订单编号" min-width="170" />
        <el-table-column prop="serviceName" label="服务名称" min-width="180" />
        <el-table-column prop="userName" label="用户" min-width="100" />
        <el-table-column prop="merchantName" label="商家" min-width="140" />
        <el-table-column label="订单状态" min-width="110">
          <template #default="{ row }"><StatusTag :status="row.orderStatus" :text="row.orderStatusText" /></template>
        </el-table-column>
        <el-table-column label="支付状态" min-width="110">
          <template #default="{ row }"><StatusTag :status="row.payStatus" :text="row.payStatusText" /></template>
        </el-table-column>
        <el-table-column prop="payAmount" label="实付金额" min-width="100" />
        <el-table-column prop="createTime" label="下单时间" min-width="180" />
        <el-table-column label="操作" min-width="260" fixed="right">
          <template #default="{ row }">
            <div class="admin-table-actions">
              <el-button link type="primary" @click="router.push(`/admin/order/${row.id}`)">查看详情</el-button>
              <el-button link type="warning" @click="handleAbnormal(row)">标记异常</el-button>
              <el-button v-if="['refunding', 'paid'].includes(row.payStatus)" link type="danger" @click="handleRefund(row)">退款处理</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <div class="admin-pagination">
        <el-pagination v-model:current-page="filters.page" v-model:page-size="filters.size" layout="total, prev, pager, next" :total="pageData.total" @current-change="fetchData" />
      </div>
    </div>
  </div>
</template>
