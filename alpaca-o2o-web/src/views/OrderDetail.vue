<script setup>
import { onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import OrderStatusTag from '@/components/OrderStatusTag.vue'
import OrderTimeline from '@/components/OrderTimeline.vue'
import PriceText from '@/components/PriceText.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import { useOrderStore } from '@/stores/order'

const route = useRoute()
const router = useRouter()
const orderStore = useOrderStore()

onMounted(async () => {
  await orderStore.loadOrderDetail(route.params.orderId)
})

async function runAction(action) {
  try {
    if (action === 'accept') {
      await orderStore.mockAccept(route.params.orderId)
      ElMessage.success('商家已接单，订单状态变为服务中')
    }
    if (action === 'complete') {
      await orderStore.mockComplete(route.params.orderId)
      ElMessage.success('服务已完成，订单状态变为待评价')
    }
    if (action === 'cancel') {
      await orderStore.cancel(route.params.orderId)
      ElMessage.success('订单已取消')
    }
    if (action === 'refund') {
      await orderStore.refund(route.params.orderId)
      ElMessage.success('退款申请已提交')
    }
  } catch (error) {
    ElMessage.error(error.message || '订单操作失败，请稍后再试')
  }
}
</script>

<template>
  <div class="page-container page-stack" v-if="orderStore.currentOrder">
    <section class="panel-card">
      <div class="order-detail__head">
        <div>
          <h1>{{ orderStore.currentOrder.serviceName }}</h1>
          <div class="inline-meta">
            <span>订单号 {{ orderStore.currentOrder.orderNo }}</span>
            <span>{{ orderStore.currentOrder.appointmentDate }} {{ orderStore.currentOrder.appointmentTimeRange }}</span>
          </div>
        </div>
        <OrderStatusTag :status="orderStore.currentOrder.status" />
      </div>
      <div class="order-detail__actions">
        <el-button v-if="orderStore.currentOrder.status === 'pending_payment'" type="primary" @click="router.push(`/pay/${orderStore.currentOrder.id}`)">去支付</el-button>
        <el-button v-if="orderStore.currentOrder.status === 'pending_payment'" @click="runAction('cancel')">取消订单</el-button>
        <el-button v-if="orderStore.currentOrder.status === 'pending_accept'" type="primary" plain @click="runAction('accept')">确认接单</el-button>
        <el-button v-if="orderStore.currentOrder.status === 'in_service'" type="success" plain @click="runAction('complete')">确认完成</el-button>
        <el-button v-if="['pending_accept', 'in_service'].includes(orderStore.currentOrder.status)" @click="runAction('refund')">申请退款</el-button>
        <el-button v-if="orderStore.currentOrder.status === 'pending_review'" type="primary" plain @click="router.push(`/review/${orderStore.currentOrder.id}`)">去评价</el-button>
      </div>
    </section>

    <section class="split-layout">
      <div class="page-stack">
        <div class="panel-card">
          <SectionTitle title="服务信息" subtitle="统一服务详情和订单详情信息结构" />
          <div class="order-detail__service">
            <img :src="orderStore.currentOrder.coverImage" :alt="orderStore.currentOrder.serviceName">
            <div>
              <div class="order-detail__service-name">{{ orderStore.currentOrder.serviceName }}</div>
              <div class="text-muted">{{ orderStore.currentOrder.shopName }}</div>
              <div class="text-muted">{{ orderStore.currentOrder.serviceAddress }}</div>
            </div>
          </div>
        </div>

        <div class="panel-card">
          <SectionTitle title="订单轨迹" subtitle="支持独立订单进度页和详情页内联展示" />
          <OrderTimeline :items="orderStore.currentOrder.timeline" />
        </div>
      </div>

      <aside class="panel-card sticky-card">
        <SectionTitle title="金额信息" subtitle="订单金额、优惠金额与实付金额汇总" />
        <div class="page-stack">
          <div class="inline-meta"><span>订单金额</span><strong>¥{{ orderStore.currentOrder.amount }}</strong></div>
          <div class="inline-meta"><span>优惠金额</span><strong>- ¥{{ orderStore.currentOrder.discountAmount }}</strong></div>
          <div class="inline-meta"><span>实付金额</span><PriceText :price="orderStore.currentOrder.payAmount" /></div>
          <RouterLink :to="`/order/track/${orderStore.currentOrder.id}`">
            <el-button plain>查看独立轨迹页</el-button>
          </RouterLink>
        </div>
      </aside>
    </section>
  </div>
</template>

<style scoped>
.order-detail__head {
  display: flex;
  justify-content: space-between;
  gap: 18px;
}

.order-detail__head h1 {
  margin: 0 0 10px;
}

.order-detail__actions {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin-top: 18px;
}

.order-detail__service {
  display: grid;
  grid-template-columns: 180px minmax(0, 1fr);
  gap: 18px;
}

.order-detail__service img {
  width: 100%;
  aspect-ratio: 4 / 3;
  object-fit: cover;
  border-radius: 18px;
}

.order-detail__service-name {
  font-size: 22px;
  font-weight: 700;
  margin-bottom: 10px;
}
</style>
