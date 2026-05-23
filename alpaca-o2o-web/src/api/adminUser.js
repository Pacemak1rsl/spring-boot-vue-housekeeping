import { request } from './request'

export async function getAdminUsers(params) {
  return request({ url: '/admin/users', method: 'get', params })
}

export async function getAdminUserDetail(id) {
  return request({ url: `/admin/users/${id}`, method: 'get' })
}

export async function enableUser(id) {
  return request({ url: `/admin/users/${id}/enable`, method: 'put' })
}

export async function disableUser(id) {
  return request({ url: `/admin/users/${id}/disable`, method: 'put' })
}
