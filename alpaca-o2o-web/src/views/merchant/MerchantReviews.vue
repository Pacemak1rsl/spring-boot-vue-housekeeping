<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import StatCard from '@/components/merchant/StatCard.vue'
import ReviewScore from '@/components/merchant/ReviewScore.vue'
import EmptyState from '@/components/merchant/EmptyState.vue'
import { useMerchantReviewStore } from '@/stores/merchantReview'
import { useMerchantOrderStore } from '@/stores/merchantOrder'

const router = useRouter()
const reviewStore = useMerchantReviewStore()
const orderStore = useMerchantOrderStore()
const dialogVisible = ref(false)
const replying = ref(false)
const currentReview = ref(null)
const replyText = ref('')

const filters = reactive({
  serviceName: '',
  score: '',
  replied: '',
  dateRange: [],
})

const summary = computed(() => {
  const list = reviewStore.reviews || []
  const total = list.length
  const avgScore = total
    ? (list.reduce((sum, item) => sum + Number(item.score || 0), 0) / total).toFixed(1)
    : '0.0'
  const goodRate = total
    ? `${((list.filter((item) => Number(item.score || 0) >= 4).length / total) * 100).toFixed(1)}%`
    : '0%'
  const pendingReply = list.filter((item) => !item.reply).length
  return { total, avgScore, goodRate, pendingReply }
})

async function fetchData() {
  await reviewStore.fetchReviews({
    serviceName: filters.serviceName,
    score: filters.score,
    replied: filters.replied,
    dateRange: filters.dateRange,
  })
}

function resetFilters() {
  filters.serviceName = ''
  filters.score = ''
  filters.replied = ''
  filters.dateRange = []
  fetchData()
}

function openReplyDialog(row) {
  currentReview.value = row
  replyText.value = row.reply || ''
  dialogVisible.value = true
}

async function submitReply() {
  if (!currentReview.value) return
  replying.value = true
  try {
    await reviewStore.replyReview(currentReview.value.id, { reply: replyText.value })
    ElMessage.success('回复已提交')
    dialogVisible.value = false
    fetchData()
  } finally {
    replying.value = false
  }
}

async function viewOrder(row) {
  const records = await orderStore.fetchOrders({ orderNo: row.orderNo })
  const target = records.find((item) => item.orderNo === row.orderNo)
  if (!target) {
    ElMessage.warning('未找到对应订单')
    return
  }
  router.push(`/merchant/order/${target.id}`)
}

onMounted(fetchData)
</script>

<template>
  <div class="merchant-page">
    <div class="merchant-page__header">
      <div>
        <h2>评价管理</h2>
        <p>查看用户反馈、维护回复内容，并作为店铺服务质量展示的一部分。</p>
      </div>
    </div>

    <div class="merchant-grid-4">
      <StatCard title="总评价数" :value="summary.total" tip="当前店铺累计评价总数" />
      <StatCard title="平均评分" :value="summary.avgScore" tip="综合星级均值" accent="green" />
      <StatCard title="好评率" :value="summary.goodRate" tip="4 分及以上评价占比" accent="orange" />
      <StatCard title="待回复评价" :value="summary.pendingReply" tip="尚未回复的评价数量" accent="orange" />
    </div>

    <div class="merchant-panel">
      <div class="merchant-filter-bar">
        <el-input v-model="filters.serviceName" placeholder="服务名称" clearable style="width: 220px;" />
        <el-select v-model="filters.score" placeholder="评分筛选" clearable style="width: 160px;">
          <el-option label="5 分" :value="5" />
          <el-option label="4 分" :value="4" />
          <el-option label="3 分" :value="3" />
          <el-option label="2 分" :value="2" />
          <el-option label="1 分" :value="1" />
        </el-select>
        <el-select v-model="filters.replied" placeholder="回复状态" clearable style="width: 160px;">
          <el-option label="已回复" :value="true" />
          <el-option label="未回复" :value="false" />
        </el-select>
        <el-date-picker
          v-model="filters.dateRange"
          type="daterange"
          value-format="YYYY-MM-DD"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        />
        <el-button type="primary" @click="fetchData">查询</el-button>
        <el-button @click="resetFilters">重置</el-button>
      </div>

      <el-table v-if="reviewStore.reviews.length" v-loading="reviewStore.loading" :data="reviewStore.reviews" style="margin-top: 16px;">
        <el-table-column prop="userName" label="用户昵称" min-width="100" />
        <el-table-column prop="serviceName" label="服务名称" min-width="160" />
        <el-table-column prop="orderNo" label="订单编号" min-width="160" />
        <el-table-column label="评分" min-width="210">
          <template #default="{ row }">
            <ReviewScore
              :score="row.score"
              :attitude-score="row.attitudeScore"
              :quality-score="row.qualityScore"
              :punctual-score="row.punctualScore"
            />
          </template>
        </el-table-column>
        <el-table-column prop="content" label="评价内容" min-width="260" show-overflow-tooltip />
        <el-table-column prop="createTime" label="评价时间" min-width="170" />
        <el-table-column label="商家回复" min-width="220" show-overflow-tooltip>
          <template #default="{ row }">
            {{ row.reply || '未回复' }}
          </template>
        </el-table-column>
        <el-table-column label="操作" fixed="right" min-width="170">
          <template #default="{ row }">
            <div class="merchant-table-actions">
              <el-button link type="primary" @click="openReplyDialog(row)">
                {{ row.reply ? '修改回复' : '回复评价' }}
              </el-button>
              <el-button link @click="viewOrder(row)">查看订单</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <EmptyState v-else title="暂无评价数据" description="当前筛选条件下没有对应评价记录。" />
    </div>

    <el-dialog v-model="dialogVisible" title="回复评价" width="640px">
      <div v-if="currentReview" class="merchant-panel" style="box-shadow: none; padding: 0; background: transparent;">
        <div class="merchant-detail-item">
          <span>用户评价</span>
          <strong>{{ currentReview.content }}</strong>
        </div>
        <div class="merchant-detail-item" style="margin-top: 16px;">
          <span>订单编号</span>
          <strong>{{ currentReview.orderNo }}</strong>
        </div>
      </div>
      <el-form label-width="0" style="margin-top: 20px;">
        <el-form-item>
          <el-input
            v-model="replyText"
            type="textarea"
            :rows="5"
            maxlength="300"
            show-word-limit
            placeholder="请输入商家回复内容"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="replying" @click="submitReply">提交回复</el-button>
      </template>
    </el-dialog>
  </div>
</template>
