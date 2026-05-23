// 用户端
export const STORAGE_KEY = 'alpaca_o2o_user_web_state'
export const AUTH_TOKEN_KEY = 'alpaca_o2o_token'
export const SMS_FIXED_CODE = '123456'
export const mockDb = {}

// 管理员端
export const ADMIN_STORAGE_KEY = 'alpaca_o2o_admin_console_state'
export const ADMIN_TOKEN_KEY = 'alpaca_o2o_admin_token'
export const ADMIN_INFO_KEY = 'alpaca_o2o_admin_info'

// 商家端
export const MERCHANT_STORAGE_KEY = 'alpaca_o2o_merchant_console_state'
export const MERCHANT_TOKEN_KEY = 'alpaca_o2o_merchant_token'
export const MERCHANT_INFO_KEY = 'alpaca_o2o_merchant_info'

export function getMerchantStoredSession() {
  if (typeof window === 'undefined' || !window.localStorage) return { token: '', merchantInfo: null }
  const token = window.localStorage.getItem(MERCHANT_TOKEN_KEY) || ''
  const merchantInfoRaw = window.localStorage.getItem(MERCHANT_INFO_KEY)
  return {
    token,
    merchantInfo: merchantInfoRaw ? JSON.parse(merchantInfoRaw) : null,
  }
}
