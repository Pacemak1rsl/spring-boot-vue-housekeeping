import { request } from './request'

export async function getMerchantApplications(params) {
  return request({ url: '/admin/merchant-applications', method: 'get', params })
}

export async function getMerchantApplicationDetail(id) {
  return request({ url: `/admin/merchant-applications/${id}`, method: 'get' })
}

export async function approveMerchantApplication(id) {
  return request({ url: `/admin/merchant-applications/${id}/approve`, method: 'put' })
}

export async function rejectMerchantApplication(id, payload) {
  return request({ url: `/admin/merchant-applications/${id}/reject`, method: 'put', data: payload })
}

export async function getAdminMerchants(params) {
  return request({ url: '/admin/merchants', method: 'get', params })
}

export async function getAdminMerchantDetail(id) {
  return request({ url: `/admin/merchants/${id}`, method: 'get' })
}

export async function enableMerchant(id) {
  return request({ url: `/admin/merchants/${id}/enable`, method: 'put' })
}

export async function disableMerchant(id) {
  return request({ url: `/admin/merchants/${id}/disable`, method: 'put' })
}
