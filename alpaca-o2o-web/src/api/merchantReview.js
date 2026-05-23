import { request } from './request'

export function getMerchantReviews(params) {
  return request({
    url: '/merchant/reviews',
    method: 'get',
    params,
  })
}

export function replyReview(id, payload) {
  return request({
    url: `/merchant/reviews/${id}/reply`,
    method: 'put',
    data: payload,
  })
}
