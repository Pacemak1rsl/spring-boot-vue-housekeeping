import { ref } from 'vue'
import { defineStore } from 'pinia'
import { cancelOrder, createOrder, getOrderDetail, getOrders, requestRefund, simulateMerchantAccept, simulateServiceComplete } from '@/api/order'
import { confirmPay } from '@/api/pay'

export const useOrderStore = defineStore('order', () => {
  const orders = ref([])
  const currentOrder = ref(null)

  async function loadOrders(status = 'all') {
    orders.value = await getOrders(status)
    return orders.value
  }

  async function loadOrderDetail(orderId) {
    currentOrder.value = await getOrderDetail(orderId)
    return currentOrder.value
  }

  async function submitOrder(payload) {
    currentOrder.value = await createOrder(payload)
    return currentOrder.value
  }

  async function pay(orderId, payType) {
    currentOrder.value = await confirmPay(orderId, payType)
    return currentOrder.value
  }

  async function cancel(orderId) {
    currentOrder.value = await cancelOrder(orderId)
    return currentOrder.value
  }

  async function mockAccept(orderId) {
    currentOrder.value = await simulateMerchantAccept(orderId)
    return currentOrder.value
  }

  async function mockComplete(orderId) {
    currentOrder.value = await simulateServiceComplete(orderId)
    return currentOrder.value
  }

  async function refund(orderId) {
    currentOrder.value = await requestRefund(orderId)
    return currentOrder.value
  }

  return {
    orders,
    currentOrder,
    loadOrders,
    loadOrderDetail,
    submitOrder,
    pay,
    cancel,
    mockAccept,
    mockComplete,
    refund,
  }
})
