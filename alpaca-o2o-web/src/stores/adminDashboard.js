import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getAdminDashboardCharts, getAdminDashboardOverview } from '@/api/adminDashboard'

export const useAdminDashboardStore = defineStore('adminDashboard', () => {
  const overview = ref(null)
  const charts = ref(null)
  const loading = ref(false)

  async function fetchDashboard() {
    loading.value = true
    try {
      const [overviewData, chartData] = await Promise.all([
        getAdminDashboardOverview(),
        getAdminDashboardCharts(),
      ])
      overview.value = overviewData
      charts.value = chartData
      return { overview: overviewData, charts: chartData }
    } finally {
      loading.value = false
    }
  }

  return {
    overview,
    charts,
    loading,
    fetchDashboard,
  }
})
