<script setup>
import { onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import StatusTag from '@/components/admin/StatusTag.vue'
import OrderTimeline from '@/components/admin/OrderTimeline.vue'
import { getAdminOrderDetail } from '@/api/adminOrder'
import { formatCurrency } from '@/utils/adminFormat'

const route = useRoute()
const router = useRouter()
const detail = ref(null)

onMounted(async () => {
  detail.value = await getAdminOrderDetail(route.params.id)
})
</script>

<template>
  <div class="admin-page" v-if="detail">
    <div class="admin-page__header">
      <div>
        <h2>订单详情</h2>
        <p>查看订单、支付、评价与平台处理记录。</p>
      </div>
      <el-button @click="router.push('/admin/orders')">返回列表</el-button>
    </div>

    <div class="admin-grid-2">
      <div class="admin-panel">
        <div class="admin-panel__title">基本信息</div>
        <div class="admin-detail-grid" style="margin-top: 16px;">
          <div class="admin-detail-item"><span>订单编号</span><strong>{{ detail.orderNo }}</strong></div>
          <div class="admin-detail-item"><span>订单状态</span><strong><StatusTag :status="detail.orderStatus" :text="detail.orderStatusText" /></strong></div>
          <div class="admin-detail-item"><span>用户信息</span><strong>{{ detail.userName }}</strong></div>
          <div class="admin-detail-item"><span>商家信息</span><strong>{{ detail.merchantName }}</strong></div>
          <div class="admin-detail-item"><span>服务名称</span><strong>{{ detail.serviceName }}</strong></div>
          <div class="admin-detail-item"><span>服务分类</span><strong>{{ detail.categoryName }}</strong></div>
          <div class="admin-detail-item"><span>服务地址</span><strong>{{ detail.serviceAddress }}</strong></div>
          <div class="admin-detail-item"><span>预约时间</span><strong>{{ detail.appointmentTime }}</strong></div>
        </div>
      </div>

      <div class="admin-panel">
        <div class="admin-panel__title">金额与支付信息</div>
        <div class="admin-detail-grid" style="margin-top: 16px;">
          <div class="admin-detail-item"><span>订单金额</span><strong>{{ formatCurrency(detail.amount) }}</strong></div>
          <div class="admin-detail-item"><span>优惠金额</span><strong>{{ formatCurrency(detail.couponAmount) }}</strong></div>
          <div class="admin-detail-item"><span>实付金额</span><strong>{{ formatCurrency(detail.payAmount) }}</strong></div>
          <div class="admin-detail-item"><span>支付方式</span><strong>{{ detail.payType || '--' }}</strong></div>
          <div class="admin-detail-item"><span>支付状态</span><strong><StatusTag :status="detail.payStatus" :text="detail.payStatusText" /></strong></div>
          <div class="admin-detail-item"><span>支付时间</span><strong>{{ detail.payTime || '--' }}</strong></div>
        </div>
      </div>
    </div>

    <div class="admin-grid-2">
      <div class="admin-panel">
        <div class="admin-panel__title">服务选项</div>
        <el-descriptions :column="1" border style="margin-top: 16px;">
          <el-descriptions-item v-for="(value, key) in detail.serviceOptions" :key="key" :label="key">{{ value }}</el-descriptions-item>
        </el-descriptions>
      </div>

      <div class="admin-panel">
        <div class="admin-panel__title">订单时间线</div>
        <div style="margin-top: 16px;">
          <OrderTimeline :timeline="detail.timeline" />
        </div>
      </div>
    </div>

    <div class="admin-panel" v-if="detail.review">
      <div class="admin-panel__title">评价信息</div>
      <div class="admin-detail-grid" style="margin-top: 16px;">
        <div class="admin-detail-item"><span>评分</span><strong>{{ detail.review.score }}</strong></div>
        <div class="admin-detail-item"><span>评价时间</span><strong>{{ detail.review.createTime }}</strong></div>
        <div class="admin-detail-item" style="grid-column: 1 / -1;"><span>评价内容</span><strong>{{ detail.review.content }}</strong></div>
      </div>
    </div>
  </div>
</template>
