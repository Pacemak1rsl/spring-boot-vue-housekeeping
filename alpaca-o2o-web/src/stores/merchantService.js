import { ref } from 'vue'
import { defineStore } from 'pinia'
import {
  createService,
  deleteService,
  getMerchantOptions,
  getMerchantServiceDetail,
  getMerchantServices,
  offlineService,
  onlineService,
  submitServiceReview,
  updateService,
} from '@/api/merchantService'

export const useMerchantServiceStore = defineStore('merchantService', () => {
  const services = ref([])
  const serviceDetail = ref(null)
  const options = ref({
    serviceNames: [],
    serviceCategories: [],
  })
  const loading = ref(false)

  async function fetchServices(filters = {}) {
    loading.value = true
    try {
      services.value = await getMerchantServices(filters)
      return services.value
    } finally {
      loading.value = false
    }
  }

  async function fetchServiceDetail(id) {
    serviceDetail.value = await getMerchantServiceDetail(id)
    return serviceDetail.value
  }

  async function fetchOptions() {
    options.value = await getMerchantOptions()
    return options.value
  }

  async function create(payload) {
    return createService(payload)
  }

  async function update(id, payload) {
    return updateService(id, payload)
  }

  async function remove(id) {
    return deleteService(id)
  }

  async function goOnline(id) {
    return onlineService(id)
  }

  async function goOffline(id) {
    return offlineService(id)
  }

  async function submitReview(id) {
    return submitServiceReview(id)
  }

  return {
    services,
    serviceDetail,
    options,
    loading,
    fetchServices,
    fetchServiceDetail,
    fetchOptions,
    create,
    update,
    remove,
    goOnline,
    goOffline,
    submitReview,
  }
})
