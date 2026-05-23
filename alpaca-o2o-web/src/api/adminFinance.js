import { request } from './request'

export async function getFinanceSummary() {
  return request({ url: '/admin/finance/summary', method: 'get' })
}

export async function getFinanceRecords(params) {
  return request({ url: '/admin/finance/records', method: 'get', params })
}

export async function getFinanceCharts() {
  return request({ url: '/admin/finance/charts', method: 'get' })
}
