import { request } from './request'
import { normalizeReview } from './userTransform'

export async function submitReview(orderId, payload) {
  await request({
    url: '/user/reviews',
    method: 'post',
    data: {
      orderId,
      score: payload.score,
      attitudeScore: payload.attitudeScore,
      qualityScore: payload.qualityScore,
      punctualScore: payload.punctualScore,
      content: payload.content,
      anonymous: payload.anonymous,
    },
  })
  return true
}

export async function getMyReviews() {
  const data = await request({ url: '/user/reviews', method: 'get' })
  return (data || []).map(normalizeReview)
}

export async function getServiceReviews(serviceId) {
  const data = await request({ url: `/user/services/${serviceId}/reviews`, method: 'get' })
  return (data || []).map(normalizeReview)
}

export async function getShopReviews(shopId) {
  const data = await request({ url: `/user/shops/${shopId}/reviews`, method: 'get' })
  return (data || []).map(normalizeReview)
}
