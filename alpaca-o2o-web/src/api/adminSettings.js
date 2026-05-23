import { request } from './request'

export async function getAdminOptions() {
  return request({ url: '/admin/dashboard/options', method: 'get' })
}
