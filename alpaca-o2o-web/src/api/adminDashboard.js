import { request } from './request'

export async function getAdminDashboardOverview() {
  return request({ url: '/admin/dashboard/overview', method: 'get' })
}

export async function getAdminDashboardCharts() {
  return request({ url: '/admin/dashboard/charts', method: 'get' })
}

export async function getAdminDashboardOptions() {
  return request({ url: '/admin/dashboard/options', method: 'get' })
}
