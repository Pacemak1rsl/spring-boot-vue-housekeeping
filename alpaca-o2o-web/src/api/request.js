import axios from 'axios'
import { normalizeAssetFields } from '@/utils/assetUrl'
import { ADMIN_INFO_KEY, ADMIN_TOKEN_KEY, AUTH_TOKEN_KEY, MERCHANT_INFO_KEY, MERCHANT_TOKEN_KEY } from './mock'

export const http = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || 'http://127.0.0.1:8080/api',
  timeout: 15000,
})

http.interceptors.request.use((config) => {
  if (typeof window !== 'undefined') {
    config.headers = config.headers || {}
    const url = String(config.url || '')
    const isAdminRequest = url.startsWith('/admin') || config.headers['X-Admin-Request'] === '1'
    const isMerchantRequest = url.startsWith('/merchant') || config.headers['X-Merchant-Request'] === '1'
    const tokenKey = isAdminRequest ? ADMIN_TOKEN_KEY : isMerchantRequest ? MERCHANT_TOKEN_KEY : AUTH_TOKEN_KEY
    const token = window.localStorage.getItem(tokenKey)
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
  }
  return config
})

http.interceptors.response.use(
  (response) => {
    const payload = response.data
    if (payload && typeof payload === 'object' && 'code' in payload) {
      if (payload.code !== 200) {
        if (payload.code === 401 && typeof window !== 'undefined') {
          const url = String(response.config?.url || '')
          if (url.startsWith('/admin')) {
            window.localStorage.removeItem(ADMIN_TOKEN_KEY)
            window.localStorage.removeItem(ADMIN_INFO_KEY)
            if (!window.location.pathname.startsWith('/admin/login')) {
              window.location.href = '/admin/login'
            }
          } else if (url.startsWith('/merchant')) {
            window.localStorage.removeItem(MERCHANT_TOKEN_KEY)
            window.localStorage.removeItem(MERCHANT_INFO_KEY)
            if (!window.location.pathname.startsWith('/merchant/login')) {
              window.location.href = '/merchant/login'
            }
          } else {
            window.localStorage.removeItem(AUTH_TOKEN_KEY)
          }
        }
        const error = new Error(payload.message || '请求失败')
        error.response = response
        throw error
      }
      return {
        ...payload,
        data: normalizeAssetFields(payload.data),
      }
    }
    return { code: 200, message: 'success', data: normalizeAssetFields(payload) }
  },
  (error) => {
    const status = error?.response?.status
    const message = error?.response?.data?.message
    const url = String(error?.config?.url || '')

    if (message) {
      error.message = message
    }

    if (typeof window !== 'undefined' && status === 401) {
      if (url.startsWith('/admin')) {
        window.localStorage.removeItem(ADMIN_TOKEN_KEY)
        window.localStorage.removeItem(ADMIN_INFO_KEY)
        if (!window.location.pathname.startsWith('/admin/login')) {
          window.location.href = '/admin/login'
        }
      } else if (url.startsWith('/merchant')) {
        window.localStorage.removeItem(MERCHANT_TOKEN_KEY)
        window.localStorage.removeItem(MERCHANT_INFO_KEY)
        if (!window.location.pathname.startsWith('/merchant/login')) {
          window.location.href = '/merchant/login'
        }
      } else {
        window.localStorage.removeItem(AUTH_TOKEN_KEY)
      }
    }
    return Promise.reject(error)
  },
)

export function request(config) {
  return http(config).then((response) => response.data)
}

export function requestRaw(config) {
  return http(config)
}

export function mockRequest(factory, delay = 220) {
  return new Promise((resolve, reject) => {
    window.setTimeout(() => {
      try {
        resolve(factory())
      } catch (error) {
        reject(error)
      }
    }, delay)
  })
}
