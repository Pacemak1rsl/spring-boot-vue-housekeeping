import { request } from './request'
import { normalizeReview, normalizeServiceCard, normalizeShop } from './userTransform'

export async function getShopDetail(shopId) {
  const data = await request({ url: `/user/shops/${shopId}`, method: 'get' })
  return normalizeShop(data)
}

export async function getShopServices(shopId) {
  const data = await request({ url: `/user/shops/${shopId}/services`, method: 'get' })
  return (data || []).map(normalizeServiceCard)
}

export async function getShopReviews(shopId) {
  const data = await request({ url: `/user/shops/${shopId}/reviews`, method: 'get' })
  return (data || []).map(normalizeReview)
}
