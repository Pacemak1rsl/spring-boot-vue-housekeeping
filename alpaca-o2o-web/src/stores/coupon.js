import { ref } from 'vue'
import { defineStore } from 'pinia'
import { claimCoupon, getAvailableCouponsForOrder, getCouponTemplates, getUserCoupons } from '@/api/coupon'

export const useCouponStore = defineStore('coupon', () => {
  const templates = ref([])
  const coupons = ref([])
  const availableCoupons = ref([])

  async function loadTemplates() {
    templates.value = await getCouponTemplates()
    return templates.value
  }

  async function loadCoupons(status = 'all') {
    coupons.value = await getUserCoupons(status)
    return coupons.value
  }

  async function receive(templateId) {
    const result = await claimCoupon(templateId)
    await loadCoupons('all')
    return result
  }

  async function loadAvailable(serviceId, amount) {
    availableCoupons.value = await getAvailableCouponsForOrder(serviceId, amount)
    return availableCoupons.value
  }

  return {
    templates,
    coupons,
    availableCoupons,
    loadTemplates,
    loadCoupons,
    receive,
    loadAvailable,
  }
})
