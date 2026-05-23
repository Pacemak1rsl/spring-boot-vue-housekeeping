import { request } from './request'

export async function getAdminCategories(params) {
  return request({ url: '/admin/categories', method: 'get', params })
}

export async function createCategory(payload) {
  return request({ url: '/admin/categories', method: 'post', data: payload })
}

export async function updateCategory(id, payload) {
  return request({ url: `/admin/categories/${id}`, method: 'put', data: payload })
}

export async function enableCategory(id) {
  return request({ url: `/admin/categories/${id}/enable`, method: 'put' })
}

export async function disableCategory(id) {
  return request({ url: `/admin/categories/${id}/disable`, method: 'put' })
}

export async function deleteCategory(id) {
  return request({ url: `/admin/categories/${id}`, method: 'delete' })
}
