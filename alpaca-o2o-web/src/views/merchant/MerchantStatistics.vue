<script setup>
import { nextTick, onMounted, ref, watch } from 'vue'
import { Collection, DataAnalysis, Goods, Money, Star, UserFilled } from '@element-plus/icons-vue'
import StatCard from '@/components/merchant/StatCard.vue'
import ChartCard from '@/components/merchant/ChartCard.vue'
import { useMerchantStatisticsStore } from '@/stores/merchantStatistics'
import { loadEcharts } from '@/utils/loadEcharts'
import { formatCurrency } from '@/utils/merchantFormat'

const statisticsStore = useMerchantStatisticsStore()
const orderTrendRef = ref(null)
const revenueTrendRef = ref(null)
const salesRankRef = ref(null)
const orderStatusRef = ref(null)
const categoryRevenueRef = ref(null)
const chartInstances = []

function buildLineOption(data, color, valueLabel) {
  return {
    tooltip: { trigger: 'axis' },
    grid: { left: 20, right: 20, top: 24, bottom: 20, containLabel: true },
    xAxis: { type: 'category', data: data.map((item) => item.date) },
    yAxis: { type: 'value' },
    series: [{
      type: 'line',
      smooth: true,
      data: data.map((item) => item.value),
      lineStyle: { color, width: 3 },
      areaStyle: { color: `${color}22` },
      name: valueLabel,
    }],
  }
}

function buildPieOption(data) {
  return {
    tooltip: { trigger: 'item' },
    legend: { bottom: 0 },
    series: [{
      type: 'pie',
      radius: ['42%', '70%'],
      center: ['50%', '45%'],
      itemStyle: { borderRadius: 10, borderColor: '#fff', borderWidth: 2 },
      data,
    }],
  }
}

async function renderCharts() {
  if (!statisticsStore.statistics) return
  const echarts = await loadEcharts()
  if (!echarts) return
  chartInstances.splice(0).forEach((item) => item.dispose())

  const stats = statisticsStore.statistics
  const orderChart = echarts.init(orderTrendRef.value)
  orderChart.setOption(buildLineOption(stats.orderTrend, '#2f6bff', '订单量'))
  chartInstances.push(orderChart)

  const revenueChart = echarts.init(revenueTrendRef.value)
  revenueChart.setOption(buildLineOption(stats.revenueTrend, '#18b566', '营业额'))
  chartInstances.push(revenueChart)

  const salesChart = echarts.init(salesRankRef.value)
  salesChart.setOption({
    tooltip: { trigger: 'axis' },
    grid: { left: 20, right: 20, top: 24, bottom: 20, containLabel: true },
    xAxis: { type: 'value' },
    yAxis: { type: 'category', data: stats.serviceSalesRank.map((item) => item.name) },
    series: [{
      type: 'bar',
      data: stats.serviceSalesRank.map((item) => item.value),
      itemStyle: { color: '#ff8a00', borderRadius: 8 },
    }],
  })
  chartInstances.push(salesChart)

  const orderStatusChart = echarts.init(orderStatusRef.value)
  orderStatusChart.setOption(buildPieOption(stats.orderStatusPercent))
  chartInstances.push(orderStatusChart)

  const categoryRevenueChart = echarts.init(categoryRevenueRef.value)
  categoryRevenueChart.setOption(buildPieOption(stats.categoryRevenuePercent))
  chartInstances.push(categoryRevenueChart)
}

onMounted(async () => {
  await statisticsStore.fetchStatistics()
  await nextTick()
  renderCharts()
})

watch(() => statisticsStore.statistics, async () => {
  await nextTick()
  renderCharts()
})
</script>

<template>
  <div class="merchant-page" v-if="statisticsStore.statistics">
    <div class="merchant-page__header">
      <div>
        <h2>数据统计</h2>
        <p>用可视化看板展示订单、营收、服务结构和复购表现。</p>
      </div>
    </div>

    <div class="merchant-grid-6">
      <StatCard title="总订单数" :value="statisticsStore.statistics.totalOrders" tip="累计订单规模">
        <template #icon><el-icon><Collection /></el-icon></template>
      </StatCard>
      <StatCard title="总营业额" :value="formatCurrency(statisticsStore.statistics.totalRevenue)" tip="累计实付金额" accent="green">
        <template #icon><el-icon><Money /></el-icon></template>
      </StatCard>
      <StatCard title="平均客单价" :value="formatCurrency(statisticsStore.statistics.averageTicket)" tip="营业额 / 订单数" accent="orange">
        <template #icon><el-icon><DataAnalysis /></el-icon></template>
      </StatCard>
      <StatCard title="上架服务数" :value="statisticsStore.statistics.onlineServices" tip="审核通过且上架中的服务">
        <template #icon><el-icon><Goods /></el-icon></template>
      </StatCard>
      <StatCard title="店铺评分" :value="statisticsStore.statistics.shopScore" tip="综合平均评分" accent="green">
        <template #icon><el-icon><Star /></el-icon></template>
      </StatCard>
      <StatCard title="复购率" :value="`${statisticsStore.statistics.repurchaseRate}%`" tip="历史复购用户占比" accent="orange">
        <template #icon><el-icon><UserFilled /></el-icon></template>
      </StatCard>
    </div>

    <div class="merchant-grid-2">
      <ChartCard title="近 7 日订单趋势" subtitle="观察近期接单波动">
        <div ref="orderTrendRef" class="merchant-chart" />
      </ChartCard>
      <ChartCard title="近 7 日营业额趋势" subtitle="跟踪营收增长节奏">
        <div ref="revenueTrendRef" class="merchant-chart" />
      </ChartCard>
    </div>

    <div class="merchant-grid-3">
      <ChartCard title="服务销量排行" subtitle="热门服务一目了然">
        <div ref="salesRankRef" class="merchant-chart" />
      </ChartCard>
      <ChartCard title="订单状态占比" subtitle="重点关注退款与待处理订单">
        <div ref="orderStatusRef" class="merchant-chart" />
      </ChartCard>
      <ChartCard title="服务分类收入占比" subtitle="识别主要收入来源">
        <div ref="categoryRevenueRef" class="merchant-chart" />
      </ChartCard>
    </div>
  </div>
</template>
