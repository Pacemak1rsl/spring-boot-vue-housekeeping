import { request } from './request'

export function getMerchantOrders(params) {
  return request({
    url: '/merchant/orders',
    method: 'get',
    params,
  })
}

export function getMerchantOrderDetail(id) {
  return request({
    url: `/merchant/orders/${id}`,
    method: 'get',
  })
}

export function acceptOrder(id) {
  return request({
    url: `/merchant/orders/${id}/accept`,
    method: 'put',
  })
}

export function finishOrder(id) {
  return request({
    url: `/merchant/orders/${id}/finish`,
    method: 'put',
  })
}

export function cancelOrder(id, payload = {}) {
  return request({
    url: `/merchant/orders/${id}/cancel`,
    method: 'put',
    data: payload,
  })
}
