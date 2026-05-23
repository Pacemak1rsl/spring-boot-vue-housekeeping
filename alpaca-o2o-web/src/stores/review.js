import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getMyReviews, getServiceReviews, getShopReviews, submitReview } from '@/api/review'

export const useReviewStore = defineStore('review', () => {
  const myReviews = ref([])
  const serviceReviews = ref([])
  const shopReviews = ref([])

  async function loadMyReviews() {
    myReviews.value = await getMyReviews()
    return myReviews.value
  }

  async function loadServiceReviews(serviceId) {
    serviceReviews.value = await getServiceReviews(serviceId)
    return serviceReviews.value
  }

  async function loadShopReviews(shopId) {
    shopReviews.value = await getShopReviews(shopId)
    return shopReviews.value
  }

  async function submit(orderId, payload) {
    return submitReview(orderId, payload)
  }

  return {
    myReviews,
    serviceReviews,
    shopReviews,
    loadMyReviews,
    loadServiceReviews,
    loadShopReviews,
    submit,
  }
})
