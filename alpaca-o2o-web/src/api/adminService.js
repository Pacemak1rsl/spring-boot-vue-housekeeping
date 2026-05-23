import { request } from './request'

export async function getServiceAudits(params) {
  return request({ url: '/admin/service-audits', method: 'get', params })
}

export async function approveService(id) {
  return request({ url: `/admin/service-audits/${id}/approve`, method: 'put' })
}

export async function rejectService(id, payload) {
  return request({ url: `/admin/service-audits/${id}/reject`, method: 'put', data: payload })
}

export async function getAdminServices(params) {
  return request({ url: '/admin/services', method: 'get', params })
}

export async function getAdminServiceDetail(id) {
  return request({ url: `/admin/services/${id}`, method: 'get' })
}

export async function offlineService(id, payload) {
  return request({ url: `/admin/services/${id}/offline`, method: 'put', data: payload })
}
