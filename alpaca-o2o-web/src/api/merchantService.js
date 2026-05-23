import { request } from './request'

export function getMerchantServices(params) {
  return request({
    url: '/merchant/services',
    method: 'get',
    params,
  })
}

export function getMerchantServiceDetail(id) {
  return request({
    url: `/merchant/services/${id}`,
    method: 'get',
  })
}

export function createService(payload) {
  return request({
    url: '/merchant/services',
    method: 'post',
    data: payload,
  })
}

export function updateService(id, payload) {
  return request({
    url: `/merchant/services/${id}`,
    method: 'put',
    data: payload,
  })
}

export function deleteService(id) {
  return request({
    url: `/merchant/services/${id}`,
    method: 'delete',
  })
}

export function onlineService(id) {
  return request({
    url: `/merchant/services/${id}/online`,
    method: 'put',
  })
}

export function offlineService(id) {
  return request({
    url: `/merchant/services/${id}/offline`,
    method: 'put',
  })
}

export function submitServiceReview(id) {
  return request({
    url: `/merchant/services/${id}/submit-review`,
    method: 'put',
  })
}

export function getMerchantOptions() {
  return request({
    url: '/merchant/services/options',
    method: 'get',
  })
}
