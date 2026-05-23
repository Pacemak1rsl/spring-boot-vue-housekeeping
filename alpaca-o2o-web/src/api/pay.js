import { request } from './request'
import { normalizeOrderDetail } from './userTransform'

export function createWechatPayOrder(orderId) {
  return request({
    url: '/user/pay/wechat/create',
    method: 'post',
    params: { orderId },
  })
}

export function queryPayStatus(orderId) {
  return request({
    url: `/user/pay/wechat/status/${orderId}`,
    method: 'get',
  })
}

export async function confirmPay(orderId, payType) {
  const data = await request({
    url: `/user/pay/orders/${orderId}`,
    method: 'post',
    data: { payType },
  })
  return normalizeOrderDetail(data)
}
