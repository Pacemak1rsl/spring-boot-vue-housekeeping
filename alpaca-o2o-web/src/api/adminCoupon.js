import { request } from './request'

export async function getAdminCoupons(params) {
  return request({ url: '/admin/coupons', method: 'get', params })
}

export async function createAdminCoupon(payload) {
  return request({ url: '/admin/coupons', method: 'post', data: payload })
}

export async function updateAdminCoupon(id, payload) {
  return request({ url: `/admin/coupons/${id}`, method: 'put', data: payload })
}

export async function enableAdminCoupon(id) {
  return request({ url: `/admin/coupons/${id}/enable`, method: 'put' })
}

export async function disableAdminCoupon(id) {
  return request({ url: `/admin/coupons/${id}/disable`, method: 'put' })
}

export async function deleteAdminCoupon(id) {
  return request({ url: `/admin/coupons/${id}`, method: 'delete' })
}
