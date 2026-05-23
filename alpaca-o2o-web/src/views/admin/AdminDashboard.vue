<script setup>
import { nextTick, onMounted, ref, watch } from 'vue'
import { CollectionTag, DocumentChecked, Money, User } from '@element-plus/icons-vue'
import StatCard from '@/components/admin/StatCard.vue'
import ChartCard from '@/components/admin/ChartCard.vue'
import { useAdminDashboardStore } from '@/stores/adminDashboard'
import { loadEcharts } from '@/utils/loadEcharts'
import { formatCurrency } from '@/utils/adminFormat'

const dashboardStore = useAdminDashboardStore()
const userChartRef = ref(null)
const orderChartRef = ref(null)
const revenueChartRef = ref(null)
const merchantChartRef = ref(null)

async function renderCharts() {
  if (!dashboardStore.charts) return
  const echarts = await loadEcharts()
  if (!echarts) return
  const { userGrowth, merchantGrowth, orderTrend, revenueTrend } = dashboardStore.charts

  const buildLine = (data, color, dom, name) => {
    const chart = echarts.init(dom)
    chart.setOption({
      tooltip: { trigger: 'axis' },
      grid: { left: 20, right: 20, top: 30, bottom: 20, containLabel: true },
      xAxis: { type: 'category', data: data.map((item) => item.date), axisLine: { lineStyle: { color: '#d8dee9' } } },
      yAxis: { type: 'value', splitLine: { lineStyle: { color: '#edf2f7' } } },
      series: [{
        name,
        type: 'line',
        data: data.map((item) => item.value),
        smooth: true,
        lineStyle: { color, width: 3 },
        areaStyle: { color: `${color}22` },
        itemStyle: { color },
      }],
    })
  }

  buildLine(userGrowth, '#2f6bff', userChartRef.value, '用户增长')
  buildLine(orderTrend, '#ff8a00', orderChartRef.value, '订单趋势')
  buildLine(revenueTrend, '#18b566', revenueChartRef.value, '交易额')
  buildLine(merchantGrowth, '#7c3aed', merchantChartRef.value, '商家增长')
}

async function init() {
  await dashboardStore.fetchDashboard()
  await nextTick()
  renderCharts()
}

onMounted(init)
watch(() => dashboardStore.charts, renderCharts)
</script>

<template>
  <div class="admin-page">
    <div class="admin-grid-6">
      <StatCard title="用户总数" :value="dashboardStore.overview?.totalUsers || 0" tip="平台注册用户规模" accent="blue">
        <template #icon><el-icon><User /></el-icon></template>
      </StatCard>
      <StatCard title="商家总数" :value="dashboardStore.overview?.totalMerchants || 0" tip="已入驻商家数量" accent="green">
        <template #icon><el-icon><CollectionTag /></el-icon></template>
      </StatCard>
      <StatCard title="服务总数" :value="dashboardStore.overview?.totalServices || 0" tip="全平台服务数量" accent="orange">
        <template #icon><el-icon><DocumentChecked /></el-icon></template>
      </StatCard>
      <StatCard title="今日订单" :value="dashboardStore.overview?.todayOrders || 0" tip="今日新增订单数" accent="blue" />
      <StatCard title="今日交易额" :value="formatCurrency(dashboardStore.overview?.todayRevenue)" tip="支付成功订单汇总" accent="green">
        <template #icon><el-icon><Money /></el-icon></template>
      </StatCard>
      <StatCard title="待审核商家" :value="dashboardStore.overview?.pendingMerchantCount || 0" tip="需要及时处理" accent="orange" />
    </div>

    <div class="admin-grid-2">
      <ChartCard title="用户增长趋势" subtitle="近半年新增用户走势">
        <div ref="userChartRef" class="admin-chart" />
      </ChartCard>
      <ChartCard title="订单趋势" subtitle="近半年订单波动">
        <div ref="orderChartRef" class="admin-chart" />
      </ChartCard>
      <ChartCard title="交易额趋势" subtitle="近半年支付金额">
        <div ref="revenueChartRef" class="admin-chart" />
      </ChartCard>
      <ChartCard title="商家增长趋势" subtitle="近半年商家增长走势">
        <div ref="merchantChartRef" class="admin-chart" />
      </ChartCard>
    </div>
  </div>
</template>
