<script setup>
import { onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import PriceText from '@/components/PriceText.vue'
import { useOrderStore } from '@/stores/order'

const route = useRoute()
const router = useRouter()
const orderStore = useOrderStore()
const payType = ref('balance')

onMounted(async () => {
  await orderStore.loadOrderDetail(route.params.orderId)
})

async function confirmPay() {
  try {
    await orderStore.pay(route.params.orderId, payType.value)
    ElMessage.success('支付成功，订单已进入待接单状态')
    router.push(`/order/${route.params.orderId}`)
  } catch (error) {
    ElMessage.error(error.message || '支付失败，请稍后再试')
  }
}
</script>

<template>
  <div v-if="orderStore.currentOrder" class="page-container pay-page">
    <div class="panel-card pay-page__card">
      <h1>确认支付</h1>
      <PriceText :price="orderStore.currentOrder.payAmount" size="lg" />

      <div class="pay-page__meta">
        <div>订单编号：{{ orderStore.currentOrder.orderNo }}</div>
        <div>服务名称：{{ orderStore.currentOrder.serviceName }}</div>
        <div>服务类型：{{ orderStore.currentOrder.categoryName }}</div>
        <div>商家名称：{{ orderStore.currentOrder.shopName }}</div>
        <div>服务地址：{{ orderStore.currentOrder.serviceAddress }}</div>
        <div>
          预约时间：{{ orderStore.currentOrder.appointmentDate }}
          {{ orderStore.currentOrder.appointmentTimeRange }}
        </div>
        <div>订单金额：￥{{ orderStore.currentOrder.amount }}</div>
        <div>优惠金额：￥{{ orderStore.currentOrder.discountAmount }}</div>
        <div>应付金额：￥{{ orderStore.currentOrder.payAmount }}</div>
      </div>

      <el-radio-group v-model="payType" class="pay-page__radio">
        <el-radio-button label="balance" value="balance">平台余额</el-radio-button>
      </el-radio-group>

      <div class="pay-page__tip">
        <p>点击下方按钮完成支付</p>
      </div>

      <el-button type="primary" size="large" @click="confirmPay">确认支付</el-button>
    </div>
  </div>
</template>

<style scoped>
.pay-page {
  display: flex;
  justify-content: center;
}

.pay-page__card {
  width: min(720px, 100%);
  text-align: center;
}

.pay-page__card h1 {
  margin-top: 0;
  margin-bottom: 16px;
}

.pay-page__meta {
  margin: 24px 0;
  display: grid;
  gap: 10px;
  text-align: left;
}

.pay-page__radio {
  margin-bottom: 24px;
}

.pay-page__tip {
  margin-bottom: 24px;
  color: #666;
}
</style>
