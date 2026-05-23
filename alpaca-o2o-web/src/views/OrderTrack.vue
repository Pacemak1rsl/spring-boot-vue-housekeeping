<script setup>
import { onMounted } from 'vue'
import { useRoute } from 'vue-router'
import SectionTitle from '@/components/SectionTitle.vue'
import OrderTimeline from '@/components/OrderTimeline.vue'
import { useOrderStore } from '@/stores/order'

const route = useRoute()
const orderStore = useOrderStore()

onMounted(async () => {
  await orderStore.loadOrderDetail(route.params.orderId)
})
</script>

<template>
  <div class="page-container page-stack" v-if="orderStore.currentOrder">
    <section class="page-banner">
      <h1>订单进度</h1>
      <p class="text-muted">{{ orderStore.currentOrder.orderNo }} · {{ orderStore.currentOrder.serviceName }}</p>
    </section>
    <section class="panel-card">
      <SectionTitle title="时间轴跟踪" subtitle="从下单到支付、接单、完成、评价统一展示" />
      <OrderTimeline :items="orderStore.currentOrder.timeline" />
    </section>
  </div>
</template>
