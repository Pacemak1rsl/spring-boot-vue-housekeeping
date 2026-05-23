import { request } from './request'
import { ADMIN_TOKEN_KEY, ADMIN_INFO_KEY } from './mock'

function persistAdminSession(token, info) {
  if (typeof window !== 'undefined') {
    if (token) {
      window.localStorage.setItem(ADMIN_TOKEN_KEY, token)
    } else {
      window.localStorage.removeItem(ADMIN_TOKEN_KEY)
    }
    if (info) {
      window.localStorage.setItem(ADMIN_INFO_KEY, JSON.stringify(info))
    } else {
      window.localStorage.removeItem(ADMIN_INFO_KEY)
    }
  }
}

export async function adminLogin(payload) {
  const data = await request({
    url: '/admin/auth/login',
    method: 'post',
    data: payload,
  })
  persistAdminSession(data.token, data.adminInfo)
  return data
}

export async function adminLogout() {
  await request({
    url: '/admin/auth/logout',
    method: 'post',
  })
  persistAdminSession('', null)
}

export async function getAdminInfo() {
  const data = await request({
    url: '/admin/profile',
    method: 'get',
  })
  persistAdminSession(null, data)
  return data
}

export function getAdminStoredSession() {
  const token = typeof window !== 'undefined' ? window.localStorage.getItem(ADMIN_TOKEN_KEY) || '' : ''
  let adminInfo = null
  if (typeof window !== 'undefined') {
    try {
      adminInfo = JSON.parse(window.localStorage.getItem(ADMIN_INFO_KEY) || 'null')
    } catch (_) {
      adminInfo = null
    }
  }
  return { token, adminInfo }
}
