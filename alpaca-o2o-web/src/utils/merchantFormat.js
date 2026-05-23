import {
  COUPON_STATUS_MAP,
  ORDER_STATUS_MAP,
  SERVICE_OPTION_LABEL_MAP,
  SERVICE_STATUS_MAP,
  SHOP_STATUS_MAP,
} from '@/constants/merchant'

export const formatCurrency = (value) =>
  `\u00a5${Number(value || 0).toLocaleString('zh-CN', {
    minimumFractionDigits: 0,
    maximumFractionDigits: 2,
  })}`

export const formatArrayText = (value) => {
  if (Array.isArray(value)) return value.join('\u3001')
  return value || '--'
}

export const formatShopStatus = (status) => SHOP_STATUS_MAP[status] || status || '--'
export const formatServiceStatus = (status) => SERVICE_STATUS_MAP[status] || status || '--'
export const formatOrderStatus = (status) => ORDER_STATUS_MAP[status] || status || '--'
export const formatCouponStatus = (status) => COUPON_STATUS_MAP[status] || status || '--'

export const formatOptionPairs = (options = {}) =>
  Object.entries(options).map(([key, value]) => ({
    label: SERVICE_OPTION_LABEL_MAP[key] || key,
    value,
  }))
