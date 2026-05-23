import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getMerchantDashboard, getMerchantStatistics } from '@/api/merchantStatistics'

export const useMerchantStatisticsStore = defineStore('merchantStatistics', () => {
  const dashboard = ref(null)
  const statistics = ref(null)
  const loading = ref(false)

  async function fetchDashboard() {
    dashboard.value = await getMerchantDashboard()
    return dashboard.value
  }

  async function fetchStatistics() {
    loading.value = true
    try {
      statistics.value = await getMerchantStatistics()
      return statistics.value
    } finally {
      loading.value = false
    }
  }

  return {
    dashboard,
    statistics,
    loading,
    fetchDashboard,
    fetchStatistics,
  }
})
