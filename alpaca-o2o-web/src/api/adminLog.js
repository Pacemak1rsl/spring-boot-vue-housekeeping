import { request } from './request'

export async function getAdminAccounts() {
  return request({ url: '/admin/accounts', method: 'get' })
}

export async function createAdminAccount(payload) {
  return request({ url: '/admin/accounts', method: 'post', data: payload })
}

export async function updateAdminAccount(id, payload) {
  return request({ url: `/admin/accounts/${id}`, method: 'put', data: payload })
}

export async function enableAdminAccount(id) {
  return request({ url: `/admin/accounts/${id}/enable`, method: 'put' })
}

export async function disableAdminAccount(id) {
  return request({ url: `/admin/accounts/${id}/disable`, method: 'put' })
}
