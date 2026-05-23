import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getMerchantReviews, replyReview } from '@/api/merchantReview'

export const useMerchantReviewStore = defineStore('merchantReview', () => {
  const reviews = ref([])
  const loading = ref(false)

  async function fetchReviews(filters = {}) {
    loading.value = true
    try {
      reviews.value = await getMerchantReviews(filters)
      return reviews.value
    } finally {
      loading.value = false
    }
  }

  return {
    reviews,
    loading,
    fetchReviews,
    replyReview,
  }
})
