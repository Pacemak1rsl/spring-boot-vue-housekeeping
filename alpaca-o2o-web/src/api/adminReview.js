import { request } from './request'

export async function getAdminReviews(params) {
  return request({ url: '/admin/reviews', method: 'get', params })
}

export async function hideReview(id) {
  return request({ url: `/admin/reviews/${id}/hide`, method: 'put' })
}

export async function restoreReview(id) {
  return request({ url: `/admin/reviews/${id}/restore`, method: 'put' })
}
