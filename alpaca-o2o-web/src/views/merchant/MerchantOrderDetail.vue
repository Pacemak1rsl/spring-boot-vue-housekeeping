<script setup>
import { computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import OrderStatusTag from '@/components/merchant/OrderStatusTag.vue'
import EmptyState from '@/components/merchant/EmptyState.vue'
import { useMerchantOrderStore } from '@/stores/merchantOrder'
import { formatCurrency, formatOptionPairs } from '@/utils/merchantFormat'

const route = useRoute()
const router = useRouter()
const orderStore = useMerchantOrderStore()

const detail = computed(() => orderStore.orderDetail)
const optionPairs = computed(() => formatOptionPairs(detail.value?.serviceOptions || {}))

async function fetchDetail() {
  await orderStore.fetchOrderDetail(route.params.id)
}

function backToList() {
  router.push('/merchant/orders')
}

async function handleAccept() {
  try {
    await ElMessageBox.confirm('确认接收当前订单吗？', '确认接单', { type: 'warning' })
    await orderStore.accept(detail.value.id)
    ElMessage.success('接单成功')
    fetchDetail()
  } catch {}
}

async function handleFinish() {
  try {
    await ElMessageBox.confirm('确认将当前订单标记为完成吗？', '完成服务', { type: 'warning' })
    await orderStore.finish(detail.value.id)
    ElMessage.success('已标记为待评价')
    fetchDetail()
  } catch {}
}

async function handleCancel() {
  try {
    await ElMessageBox.confirm('确认取消当前订单吗？', '取消订单', { type: 'warning' })
    await orderStore.cancel(detail.value.id)
    ElMessage.success('订单已取消')
    fetchDetail()
  } catch {}
}

onMounted(fetchDetail)
</script>

<template>
  <div class="merchant-page">
    <div class="merchant-page__header">
      <div>
        <h2>订单详情</h2>
        <p>完整查看服务选项、金额组成与订单处理时间线。</p>
      </div>
      <el-button @click="backToList">返回列表</el-button>
    </div>

    <div v-if="detail" class="merchant-grid-2">
      <div class="merchant-panel">
        <div class="merchant-panel__title">基本信息</div>
        <div class="merchant-detail-grid" style="margin-top: 18px;">
          <div class="merchant-detail-item">
            <span>订单编号</span>
            <strong>{{ detail.orderNo }}</strong>
          </div>
          <div class="merchant-detail-item">
            <span>当前状态</span>
            <OrderStatusTag :status="detail.status" />
          </div>
          <div class="merchant-detail-item">
            <span>服务名称</span>
            <strong>{{ detail.serviceName }}</strong>
          </div>
          <div class="merchant-detail-item">
            <span>服务分类</span>
            <strong>{{ detail.serviceCategory }}</strong>
          </div>
          <div class="merchant-detail-item">
            <span>用户姓名</span>
            <strong>{{ detail.userName }}</strong>
          </div>
          <div class="merchant-detail-item">
            <span>联系电话</span>
            <strong>{{ detail.userPhone }}</strong>
          </div>
          <div class="merchant-detail-item merchant-detail-item--wide">
            <span>服务地址</span>
            <strong>{{ detail.serviceAddress }}</strong>
          </div>
          <div class="merchant-detail-item">
            <span>预约时间</span>
            <strong>{{ detail.appointmentTime }}</strong>
          </div>
          <div class="merchant-detail-item">
            <span>下单时间</span>
            <strong>{{ detail.createTime }}</strong>
          </div>
          <div class="merchant-detail-item">
            <span>支付时间</span>
            <strong>{{ detail.payTime || '--' }}</strong>
          </div>
          <div class="merchant-detail-item merchant-detail-item--wide">
            <span>备注说明</span>
            <strong>{{ detail.remark || '无' }}</strong>
          </div>
        </div>
      </div>

      <div class="merchant-panel">
        <div class="merchant-panel__title">金额信息</div>
        <div class="merchant-detail-grid" style="margin-top: 18px;">
          <div class="merchant-detail-item">
            <span>服务金额</span>
            <strong>{{ formatCurrency(detail.amount) }}</strong>
          </div>
          <div class="merchant-detail-item">
            <span>优惠金额</span>
            <strong>{{ formatCurrency(detail.couponAmount) }}</strong>
          </div>
          <div class="merchant-detail-item">
            <span>实付金额</span>
            <strong>{{ formatCurrency(detail.payAmount) }}</strong>
          </div>
          <div class="merchant-detail-item">
            <span>支付方式</span>
            <strong>{{ detail.payType }}</strong>
          </div>
        </div>

        <div class="merchant-panel__title" style="margin-top: 24px;">服务选项</div>
        <div v-if="optionPairs.length" class="merchant-detail-grid" style="margin-top: 18px;">
          <div v-for="item in optionPairs" :key="item.label" class="merchant-detail-item">
            <span>{{ item.label }}</span>
            <strong>{{ item.value }}</strong>
          </div>
        </div>
        <EmptyState v-else title="暂无服务选项" description="当前订单没有额外的服务配置项。" />
      </div>

      <div class="merchant-panel">
        <div class="merchant-panel__title">状态时间线</div>
        <el-timeline style="margin-top: 20px;">
          <el-timeline-item
            v-for="(item, index) in detail.timeline"
            :key="`${item.title}-${index}`"
            :type="item.done ? 'primary' : 'info'"
            :hollow="!item.done"
            :timestamp="item.time || '待更新'"
          >
            {{ item.title }}
          </el-timeline-item>
        </el-timeline>
      </div>

      <div class="merchant-panel">
        <div class="merchant-panel__title">操作中心</div>
        <p style="margin: 14px 0 24px; color: var(--color-text-secondary); line-height: 1.8;">
          你可以在这里完成接单、取消或标记完成操作，所有变更会实时同步到数据库。
        </p>
        <div class="merchant-page__actions">
          <el-button v-if="detail.status === 'pending_accept'" type="primary" @click="handleAccept">确认接单</el-button>
          <el-button v-if="detail.status === 'in_service'" type="success" @click="handleFinish">标记完成</el-button>
          <el-button v-if="detail.status === 'pending_accept'" type="danger" plain @click="handleCancel">取消订单</el-button>
          <el-button @click="backToList">返回订单列表</el-button>
        </div>
      </div>
    </div>

    <div v-else class="merchant-panel">
      <EmptyState title="订单不存在" description="请返回订单列表重新选择要查看的订单。" />
    </div>
  </div>
</template>
