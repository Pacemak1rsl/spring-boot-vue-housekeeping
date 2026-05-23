import { request } from './request'

export async function getAdminNotices(params) {
  return request({ url: '/admin/notices', method: 'get', params })
}

export async function createAdminNotice(payload) {
  return request({ url: '/admin/notices', method: 'post', data: payload })
}

export async function updateAdminNotice(id, payload) {
  return request({ url: `/admin/notices/${id}`, method: 'put', data: payload })
}

export async function enableAdminNotice(id) {
  return request({ url: `/admin/notices/${id}/enable`, method: 'put' })
}

export async function disableAdminNotice(id) {
  return request({ url: `/admin/notices/${id}/disable`, method: 'put' })
}

export async function deleteAdminNotice(id) {
  return request({ url: `/admin/notices/${id}`, method: 'delete' })
}
