import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getShopInfo, updateShopInfo, updateShopStatus } from '@/api/merchantShop'

export const useMerchantShopStore = defineStore('merchantShop', () => {
  const shopInfo = ref(null)
  const loading = ref(false)

  async function fetchShopInfo() {
    loading.value = true
    try {
      shopInfo.value = await getShopInfo()
      return shopInfo.value
    } finally {
      loading.value = false
    }
  }

  async function saveShopInfo(payload) {
    shopInfo.value = await updateShopInfo(payload)
    return shopInfo.value
  }

  async function saveShopStatus(status) {
    shopInfo.value = await updateShopStatus({ status })
    return shopInfo.value
  }

  return {
    shopInfo,
    loading,
    fetchShopInfo,
    saveShopInfo,
    saveShopStatus,
  }
})
