import { request } from './request'

export function getMerchantDashboard() {
  return request({
    url: '/merchant/statistics/overview',
    method: 'get',
  })
}

export function getMerchantStatistics() {
  return request({
    url: '/merchant/statistics/charts',
    method: 'get',
  })
}
