<script setup>
import { computed, onMounted, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import OrderStatusTag from '@/components/merchant/OrderStatusTag.vue'
import EmptyState from '@/components/merchant/EmptyState.vue'
import { ORDER_STATUS_OPTIONS } from '@/constants/merchant'
import { useMerchantOrderStore } from '@/stores/merchantOrder'
import { formatCurrency } from '@/utils/merchantFormat'

const router = useRouter()
const orderStore = useMerchantOrderStore()

const filters = reactive({
  orderNo: '',
  serviceName: '',
  status: '',
  dateRange: [],
})

const orders = computed(() => orderStore.orders || [])

async function fetchOrders() {
  await orderStore.fetchOrders({
    orderNo: filters.orderNo,
    serviceName: filters.serviceName,
    status: filters.status,
    dateRange: filters.dateRange,
  })
}

function resetFilters() {
  filters.orderNo = ''
  filters.serviceName = ''
  filters.status = ''
  filters.dateRange = []
  fetchOrders()
}

function goDetail(id) {
  router.push(`/merchant/order/${id}`)
}

async function handleAccept(row) {
  try {
    await ElMessageBox.confirm(`确认接收订单 ${row.orderNo} 吗？`, '确认接单', { type: 'warning' })
    await orderStore.accept(row.id)
    ElMessage.success('接单成功')
    fetchOrders()
  } catch {}
}

async function handleFinish(row) {
  try {
    await ElMessageBox.confirm(`确认将订单 ${row.orderNo} 标记为完成吗？`, '完成服务', { type: 'warning' })
    await orderStore.finish(row.id)
    ElMessage.success('已标记为待评价')
    fetchOrders()
  } catch {}
}

async function handleCancel(row) {
  try {
    await ElMessageBox.confirm(`确认取消订单 ${row.orderNo} 吗？`, '取消订单', { type: 'warning' })
    await orderStore.cancel(row.id)
    ElMessage.success('订单已取消')
    fetchOrders()
  } catch {}
}

function handleContact(row) {
  ElMessage.success(`已为你打开联系入口：${row.userPhone}`)
}

onMounted(fetchOrders)
</script>

<template>
  <div class="merchant-page">
    <div class="merchant-page__header">
      <div>
        <h2>订单处理</h2>
        <p>查看新订单、处理服务状态并跟踪退款与评价进度。</p>
      </div>
    </div>

    <div class="merchant-panel">
      <div class="merchant-filter-bar">
        <el-input v-model="filters.orderNo" placeholder="搜索订单编号" clearable style="width: 220px;" />
        <el-input v-model="filters.serviceName" placeholder="搜索服务名称" clearable style="width: 220px;" />
        <el-select v-model="filters.status" placeholder="订单状态" clearable style="width: 180px;">
          <el-option v-for="item in ORDER_STATUS_OPTIONS" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-date-picker
          v-model="filters.dateRange"
          type="daterange"
          value-format="YYYY-MM-DD"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        />
        <el-button type="primary" @click="fetchOrders">查询</el-button>
        <el-button @click="resetFilters">重置</el-button>
      </div>

      <el-table v-loading="orderStore.loading" :data="orders" style="margin-top: 16px;">
        <template #empty>
          <EmptyState title="暂无订单数据" description="当前筛选条件下没有匹配订单。" />
        </template>
        <el-table-column prop="orderNo" label="订单编号" min-width="170" />
        <el-table-column prop="serviceName" label="服务名称" min-width="170" />
        <el-table-column prop="userName" label="用户姓名" min-width="100" />
        <el-table-column prop="userPhone" label="联系电话" min-width="130" />
        <el-table-column prop="serviceAddress" label="服务地址" min-width="240" show-overflow-tooltip />
        <el-table-column prop="appointmentTime" label="预约时间" min-width="170" />
        <el-table-column label="订单金额" min-width="120">
          <template #default="{ row }">
            {{ formatCurrency(row.payAmount) }}
          </template>
        </el-table-column>
        <el-table-column label="订单状态" min-width="120">
          <template #default="{ row }">
            <OrderStatusTag :status="row.status" />
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="下单时间" min-width="170" />
        <el-table-column label="操作" fixed="right" min-width="280">
          <template #default="{ row }">
            <div class="merchant-table-actions">
              <el-button link type="primary" @click="goDetail(row.id)">查看详情</el-button>
              <el-button
                v-if="row.status === 'pending_accept'"
                link
                type="success"
                @click="handleAccept(row)"
              >
                确认接单
              </el-button>
              <el-button
                v-if="row.status === 'in_service'"
                link
                type="warning"
                @click="handleFinish(row)"
              >
                标记完成
              </el-button>
              <el-button
                v-if="row.status === 'pending_accept'"
                link
                type="danger"
                @click="handleCancel(row)"
              >
                取消订单
              </el-button>
              <el-button link @click="handleContact(row)">联系用户</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>
