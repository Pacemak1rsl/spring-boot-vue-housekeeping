import { request } from './request'

export function getMerchantCoupons(params) {
  return request({
    url: '/merchant/coupons',
    method: 'get',
    params,
  })
}

export function createCoupon(payload) {
  return request({
    url: '/merchant/coupons',
    method: 'post',
    data: payload,
  })
}

export function updateCoupon(id, payload) {
  return request({
    url: `/merchant/coupons/${id}`,
    method: 'put',
    data: payload,
  })
}

export function enableCoupon(id) {
  return request({
    url: `/merchant/coupons/${id}/enable`,
    method: 'put',
  })
}

export function disableCoupon(id) {
  return request({
    url: `/merchant/coupons/${id}/disable`,
    method: 'put',
  })
}

export function deleteCoupon(id) {
  return request({
    url: `/merchant/coupons/${id}`,
    method: 'delete',
  })
}
