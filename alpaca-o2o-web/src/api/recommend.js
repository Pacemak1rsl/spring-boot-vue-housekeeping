import { request } from './request'
import { normalizeServiceCard } from './userTransform'

async function fetchRecommend(type) {
  const data = await request({
    url: '/user/recommend/services',
    method: 'get',
    params: { type },
  })
  return (data || []).map(normalizeServiceCard)
}

export async function getRecommendSections() {
  const [hotSales, highScore, nearby, newest] = await Promise.all([
    fetchRecommend('hot'),
    fetchRecommend('score'),
    fetchRecommend('nearby'),
    fetchRecommend('new'),
  ])

  return {
    newest,
    highScore,
    hotSales,
    nearby,
  }
}
