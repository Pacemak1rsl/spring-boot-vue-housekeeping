import { request } from './request'
import { normalizeCategory, normalizeServiceCard, normalizeServiceDetail, normalizeReview } from './userTransform'

const SORT_MAP = {
  recommend: 'default',
  score: 'score_desc',
  sales: 'sales_desc',
  priceAsc: 'price_asc',
  priceDesc: 'price_desc',
  distance: 'distance_asc',
}

function resolvePriceRange(price) {
  if (price === '0-200') return { minPrice: 0, maxPrice: 200 }
  if (price === '200-500') return { minPrice: 200, maxPrice: 500 }
  if (price === '500+') return { minPrice: 500, maxPrice: undefined }
  return {}
}

async function resolveCategoryId(categoryType) {
  if (!categoryType || categoryType === 'all') return undefined
  const categories = await request({ url: '/user/categories', method: 'get' })
  return categories.find((item) => item.code === categoryType)?.id
}

export async function getHomeData() {
  const data = await request({ url: '/user/home', method: 'get' })
  return {
    ...data,
    categories: (data.categories || []).map(normalizeCategory),
    hotServices: (data.hotServices || []).map(normalizeServiceCard),
    recommendServices: (data.recommendServices || []).map(normalizeServiceCard),
  }
}

export async function getCategories() {
  const data = await request({ url: '/user/categories', method: 'get' })
  return (data || []).map(normalizeCategory)
}

export async function getServices(filters = {}) {
  const { minPrice, maxPrice } = resolvePriceRange(filters.price)
  const categoryId = await resolveCategoryId(filters.categoryType)
  const data = await request({
    url: '/user/services',
    method: 'get',
    params: {
      keyword: filters.keyword || undefined,
      categoryId,
      minPrice,
      maxPrice,
      score: filters.score && filters.score !== 'all' ? filters.score : undefined,
      distance: filters.distance && filters.distance !== 'all' ? filters.distance : undefined,
      sort: SORT_MAP[filters.sort] || 'default',
      page: filters.page || 1,
      size: filters.size || 12,
    },
  })
  return {
    list: (data.records || []).map(normalizeServiceCard),
    total: data.total || 0,
    page: data.page || 1,
    size: data.size || 12,
  }
}

export async function getServiceDetail(serviceId) {
  const detail = await request({ url: `/user/services/${serviceId}`, method: 'get' })
  const shopId = detail?.shopInfo?.id
  let relatedServices = []
  if (shopId) {
    relatedServices = await request({ url: `/user/shops/${shopId}/services`, method: 'get' })
  }
  return normalizeServiceDetail(detail, relatedServices)
}

export async function getServiceReviews(serviceId) {
  const data = await request({ url: `/user/services/${serviceId}/reviews`, method: 'get' })
  return (data || []).map(normalizeReview)
}
