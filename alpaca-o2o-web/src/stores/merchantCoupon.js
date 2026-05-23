import { ref } from 'vue'
import { defineStore } from 'pinia'
import {
  createCoupon,
  deleteCoupon,
  disableCoupon,
  enableCoupon,
  getMerchantCoupons,
  updateCoupon,
} from '@/api/merchantCoupon'

export const useMerchantCouponStore = defineStore('merchantCoupon', () => {
  const coupons = ref([])
  const loading = ref(false)

  async function fetchCoupons() {
    loading.value = true
    try {
      coupons.value = await getMerchantCoupons()
      return coupons.value
    } finally {
      loading.value = false
    }
  }

  return {
    coupons,
    loading,
    fetchCoupons,
    createCoupon,
    updateCoupon,
    enableCoupon,
    disableCoupon,
    deleteCoupon,
  }
})
