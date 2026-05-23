import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getCategories, getHomeData, getServiceDetail, getServices } from '@/api/service'

export const useServiceStore = defineStore('service', () => {
  const homeData = ref(null)
  const categories = ref([])
  const services = ref([])
  const total = ref(0)
  const currentService = ref(null)

  async function loadHome() {
    homeData.value = await getHomeData()
    return homeData.value
  }

  async function loadCategories() {
    categories.value = await getCategories()
    return categories.value
  }

  async function loadServices(filters) {
    const data = await getServices(filters)
    services.value = data.list
    total.value = data.total
    return data
  }

  async function loadServiceDetail(serviceId) {
    currentService.value = await getServiceDetail(serviceId)
    return currentService.value
  }

  return {
    homeData,
    categories,
    services,
    total,
    currentService,
    loadHome,
    loadCategories,
    loadServices,
    loadServiceDetail,
  }
})
