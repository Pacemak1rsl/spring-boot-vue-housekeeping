export const formatCurrency = (value) => `¥${Number(value || 0).toLocaleString('zh-CN', { minimumFractionDigits: 0, maximumFractionDigits: 2 })}`

export const formatArrayText = (value) => {
  if (Array.isArray(value)) return value.join('、')
  return value || '--'
}

export const formatOptionPairs = (options = {}) =>
  Object.entries(options).map(([key, value]) => ({
    label: key,
    value,
  }))
