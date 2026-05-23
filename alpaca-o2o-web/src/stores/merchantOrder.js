import { ref } from 'vue'
import { defineStore } from 'pinia'
import {
  acceptOrder,
  cancelOrder,
  finishOrder,
  getMerchantOrderDetail,
  getMerchantOrders,
} from '@/api/merchantOrder'

export const useMerchantOrderStore = defineStore('merchantOrder', () => {
  const orders = ref([])
  const orderDetail = ref(null)
  const loading = ref(false)

  async function fetchOrders(filters = {}) {
    loading.value = true
    try {
      orders.value = await getMerchantOrders(filters)
      return orders.value
    } finally {
      loading.value = false
    }
  }

  async function fetchOrderDetail(id) {
    orderDetail.value = await getMerchantOrderDetail(id)
    return orderDetail.value
  }

  async function accept(id) {
    return acceptOrder(id)
  }

  async function finish(id) {
    return finishOrder(id)
  }

  async function cancel(id) {
    return cancelOrder(id)
  }

  return {
    orders,
    orderDetail,
    loading,
    fetchOrders,
    fetchOrderDetail,
    accept,
    finish,
    cancel,
  }
})
