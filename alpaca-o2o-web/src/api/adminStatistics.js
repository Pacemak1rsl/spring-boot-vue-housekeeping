import { request } from './request'

export async function getAdminStatisticsOverview() {
  return request({ url: '/admin/statistics/overview', method: 'get' })
}

export async function getAdminStatisticsCharts() {
  return request({ url: '/admin/statistics/charts', method: 'get' })
}
