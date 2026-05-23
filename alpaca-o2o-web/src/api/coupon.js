import { request } from './request'
import { normalizeCoupon } from './userTransform'

export async function getCouponTemplates() {
  const data = await request({ url: '/user/coupons/available', method: 'get' })
  return (data || []).map(normalizeCoupon)
}

export async function claimCoupon(templateId) {
  await request({ url: `/user/coupons/${templateId}/receive`, method: 'post' })
  return true
}

export async function getUserCoupons(status) {
  const data = await request({
    url: '/user/coupons',
    method: 'get',
    params: { status: status || 'all' },
  })
  return (data || []).map(normalizeCoupon)
}

export async function getAvailableCouponsForOrder(serviceId, amount) {
  const data = await request({
    url: '/user/coupons/order-available',
    method: 'get',
    params: { serviceId, amount },
  })
  return (data || []).map(normalizeCoupon)
}
