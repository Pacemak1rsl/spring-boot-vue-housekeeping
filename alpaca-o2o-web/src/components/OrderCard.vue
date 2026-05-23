<script setup>
import OrderStatusTag from './OrderStatusTag.vue'
import PriceText from './PriceText.vue'

defineProps({
  order: {
    type: Object,
    required: true,
  },
})

defineEmits(['cancel', 'pay', 'detail', 'review', 'track'])
</script>

<template>
  <div class="order-card surface-card">
    <div class="order-card__cover">
      <img :src="order.coverImage" :alt="order.serviceName">
    </div>
    <div class="order-card__content">
      <div class="order-card__head">
        <div>
          <div class="order-card__title">{{ order.serviceName }}</div>
          <div class="text-light">订单号 {{ order.orderNo }}</div>
        </div>
        <OrderStatusTag :status="order.status" />
      </div>
      <div class="inline-meta">
        <span>{{ order.shopName }}</span>
        <span>{{ order.appointmentDate }} {{ order.appointmentTimeRange }}</span>
      </div>
      <div class="text-muted line-clamp-2">{{ order.serviceAddress }}</div>
    </div>
    <div class="order-card__side">
      <PriceText :price="order.payAmount" />
      <div class="order-card__actions">
        <el-button text @click="$emit('detail', order)">订单详情</el-button>
        <el-button v-if="order.status === 'pending_payment'" type="primary" @click="$emit('pay', order)">去支付</el-button>
        <el-button v-if="order.status === 'pending_payment'" @click="$emit('cancel', order)">取消订单</el-button>
        <el-button v-if="order.status === 'pending_review'" type="primary" plain @click="$emit('review', order)">去评价</el-button>
        <el-button text @click="$emit('track', order)">查看进度</el-button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.order-card {
  display: grid;
  grid-template-columns: 180px minmax(0, 1fr) 180px;
  gap: 18px;
  padding: 18px;
}

.order-card__cover img {
  width: 100%;
  aspect-ratio: 4 / 3;
  object-fit: cover;
  border-radius: 18px;
}

.order-card__content {
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.order-card__head {
  display: flex;
  justify-content: space-between;
  gap: 12px;
}

.order-card__title {
  font-size: 18px;
  font-weight: 700;
  margin-bottom: 6px;
}

.order-card__side {
  display: flex;
  flex-direction: column;
  align-items: flex-end;
  justify-content: space-between;
  gap: 12px;
}

.order-card__actions {
  display: flex;
  flex-direction: column;
  align-items: flex-end;
  gap: 8px;
}
</style>
