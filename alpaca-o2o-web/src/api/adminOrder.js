import { request } from './request'

export async function getAdminOrders(params) {
  return request({ url: '/admin/orders', method: 'get', params })
}

export async function getAdminOrderDetail(id) {
  return request({ url: `/admin/orders/${id}`, method: 'get' })
}

export async function markOrderAbnormal(id, payload) {
  return request({ url: `/admin/orders/${id}/mark-abnormal`, method: 'put', data: payload })
}

export async function refundOrder(id, payload) {
  return request({ url: `/admin/orders/${id}/refund`, method: 'put', data: payload })
}
