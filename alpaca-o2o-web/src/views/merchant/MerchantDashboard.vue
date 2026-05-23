<script setup>
import { nextTick, onMounted, ref, watch } from 'vue'
import { Collection, List, Money, Star, TrendCharts, UserFilled } from '@element-plus/icons-vue'
import StatCard from '@/components/merchant/StatCard.vue'
import ChartCard from '@/components/merchant/ChartCard.vue'
import OrderStatusTag from '@/components/merchant/OrderStatusTag.vue'
import ReviewScore from '@/components/merchant/ReviewScore.vue'
import { useMerchantStatisticsStore } from '@/stores/merchantStatistics'
import { loadEcharts } from '@/utils/loadEcharts'
import { formatCurrency } from '@/utils/merchantFormat'

const statisticsStore = useMerchantStatisticsStore()
const trendChartRef = ref(null)
const rankChartRef = ref(null)
const chartInstances = []

async function renderCharts() {
  if (!statisticsStore.dashboard) return
  const echarts = await loadEcharts()
  if (!echarts) return
  chartInstances.splice(0).forEach((item) => item.dispose())

  const { orderTrend, serviceSalesRank } = statisticsStore.dashboard

  const trendChart = echarts.init(trendChartRef.value)
  trendChart.setOption({
    tooltip: { trigger: 'axis' },
    grid: { left: 20, right: 20, top: 20, bottom: 20, containLabel: true },
    xAxis: { type: 'category', data: orderTrend.map((item) => item.date) },
    yAxis: { type: 'value' },
    series: [{
      type: 'line',
      smooth: true,
      data: orderTrend.map((item) => item.value),
      lineStyle: { color: '#2f6bff', width: 3 },
      areaStyle: { color: 'rgba(47, 107, 255, 0.14)' },
    }],
  })
  chartInstances.push(trendChart)

  const rankChart = echarts.init(rankChartRef.value)
  rankChart.setOption({
    tooltip: { trigger: 'axis' },
    grid: { left: 20, right: 20, top: 20, bottom: 20, containLabel: true },
    xAxis: { type: 'value' },
    yAxis: { type: 'category', data: serviceSalesRank.map((item) => item.name) },
    series: [{
      type: 'bar',
      data: serviceSalesRank.map((item) => item.value),
      itemStyle: { color: '#ff8a00', borderRadius: 8 },
    }],
  })
  chartInstances.push(rankChart)
}

onMounted(async () => {
  await statisticsStore.fetchDashboard()
  await nextTick()
  renderCharts()
})

watch(() => statisticsStore.dashboard, async () => {
  await nextTick()
  renderCharts()
})
</script>

<template>
  <div class="merchant-page" v-if="statisticsStore.dashboard">
    <div class="merchant-grid-6">
      <StatCard title="今日订单" :value="statisticsStore.dashboard.todayOrders" tip="今日新增订单量">
        <template #icon><el-icon><List /></el-icon></template>
      </StatCard>
      <StatCard title="待处理订单" :value="statisticsStore.dashboard.pendingOrders" tip="待接单与服务中订单" accent="orange">
        <template #icon><el-icon><Collection /></el-icon></template>
      </StatCard>
      <StatCard title="本月营业额" :value="formatCurrency(statisticsStore.dashboard.monthRevenue)" tip="本月实付金额汇总" accent="green">
        <template #icon><el-icon><Money /></el-icon></template>
      </StatCard>
      <StatCard title="上架服务数" :value="statisticsStore.dashboard.onlineServices" tip="审核通过且已上架的服务">
        <template #icon><el-icon><TrendCharts /></el-icon></template>
      </StatCard>
      <StatCard title="店铺评分" :value="statisticsStore.dashboard.shopScore" tip="用户综合评分" accent="green">
        <template #icon><el-icon><Star /></el-icon></template>
      </StatCard>
      <StatCard title="今日访客" :value="statisticsStore.dashboard.todayVisitors" tip="暂未接入访客统计" accent="orange">
        <template #icon><el-icon><UserFilled /></el-icon></template>
      </StatCard>
    </div>

    <div class="merchant-grid-2">
      <ChartCard title="近 7 日订单趋势" subtitle="观察近期接单变化">
        <div ref="trendChartRef" class="merchant-chart" />
      </ChartCard>
      <ChartCard title="服务销量排行" subtitle="热门服务一目了然">
        <div ref="rankChartRef" class="merchant-chart" />
      </ChartCard>
    </div>

    <div class="merchant-grid-2">
      <div class="merchant-panel">
        <div class="merchant-panel__title">最新订单</div>
        <el-table :data="statisticsStore.dashboard.latestOrders" style="margin-top: 16px;">
          <el-table-column prop="orderNo" label="订单编号" min-width="150" />
          <el-table-column prop="serviceName" label="服务名称" min-width="160" />
          <el-table-column prop="userName" label="用户" min-width="90" />
          <el-table-column label="状态" min-width="110">
            <template #default="{ row }">
              <OrderStatusTag :status="row.status" />
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="merchant-panel">
        <div class="merchant-panel__title">最新用户评价</div>
        <div style="display: flex; flex-direction: column; gap: 16px; margin-top: 16px;">
          <div v-for="item in statisticsStore.dashboard.latestReviews" :key="item.id" class="merchant-detail-item">
            <div class="merchant-page__header" style="align-items: center;">
              <div>
                <strong>{{ item.userName }}</strong>
                <div style="margin-top: 6px; color: var(--color-text-secondary); font-size: 13px;">{{ item.serviceName }}</div>
              </div>
              <ReviewScore :score="item.score" />
            </div>
            <p style="margin: 12px 0 0; color: var(--color-text-secondary); line-height: 1.7;">{{ item.content }}</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
