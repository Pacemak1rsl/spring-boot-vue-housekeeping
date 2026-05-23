import { request } from './request'

export async function getAdminBanners(params) {
  return request({ url: '/admin/banners', method: 'get', params })
}

export async function createAdminBanner(payload) {
  return request({ url: '/admin/banners', method: 'post', data: payload })
}

export async function updateAdminBanner(id, payload) {
  return request({ url: `/admin/banners/${id}`, method: 'put', data: payload })
}

export async function enableAdminBanner(id) {
  return request({ url: `/admin/banners/${id}/enable`, method: 'put' })
}

export async function disableAdminBanner(id) {
  return request({ url: `/admin/banners/${id}/disable`, method: 'put' })
}

export async function deleteAdminBanner(id) {
  return request({ url: `/admin/banners/${id}`, method: 'delete' })
}
