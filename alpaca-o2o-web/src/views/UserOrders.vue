<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import OrderCard from '@/components/OrderCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import { useOrderStore } from '@/stores/order'

const router = useRouter()
const orderStore = useOrderStore()
const activeTab = ref('all')

async function loadData() {
  await orderStore.loadOrders(activeTab.value)
}

async function handleCancel(order) {
  try {
    await orderStore.cancel(order.id)
    ElMessage.success('订单已取消')
    await loadData()
  } catch (error) {
    ElMessage.error(error.message || '订单取消失败，请稍后再试')
  }
}

onMounted(loadData)
</script>

<template>
  <div class="page-container page-stack">
    <section class="page-banner">
      <h1>我的订单</h1>
      <p class="text-muted">查看全部订单状态，支持支付、取消、评价等操作。</p>
    </section>

    <section class="panel-card">
      <el-tabs v-model="activeTab" @tab-change="loadData">
        <el-tab-pane label="全部" name="all" />
        <el-tab-pane label="待支付" name="pending_payment" />
        <el-tab-pane label="待接单" name="pending_accept" />
        <el-tab-pane label="服务中" name="in_service" />
        <el-tab-pane label="待评价" name="pending_review" />
      </el-tabs>
      <div v-if="orderStore.orders.length" class="page-stack">
        <OrderCard
          v-for="item in orderStore.orders"
          :key="item.id"
          :order="item"
          @detail="router.push(`/order/${item.id}`)"
          @pay="router.push(`/pay/${item.id}`)"
          @review="router.push(`/review/${item.id}`)"
          @track="router.push(`/order/track/${item.id}`)"
          @cancel="handleCancel"
        />
      </div>
      <EmptyState v-else description="当前没有对应状态的订单" />
    </section>
  </div>
</template>
