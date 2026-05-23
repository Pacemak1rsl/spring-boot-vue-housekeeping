const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://127.0.0.1:8080/api'

const ASSET_FIELD_KEYS = new Set([
  'avatar',
  'logo',
  'cover',
  'coverImage',
  'image',
  'serviceImage',
  'licenseImage',
  'idCardImage',
  'businessLicense',
  'identityProof',
  'shopCover',
])

function getApiOrigin() {
  try {
    return new URL(
      API_BASE_URL,
      typeof window !== 'undefined' ? window.location.origin : 'http://127.0.0.1:5173',
    ).origin
  } catch (_error) {
    return 'http://127.0.0.1:8080'
  }
}

export function resolveAssetUrl(value) {
  const text = String(value || '').trim()
  if (!text) return ''
  if (/^(data:|blob:|https?:\/\/|\/\/)/i.test(text)) {
    return text
  }
  if (text.startsWith('/uploads/')) {
    return `${getApiOrigin()}${text}`
  }
  if (text.startsWith('uploads/')) {
    return `${getApiOrigin()}/${text}`
  }
  return text
}

export function normalizeAssetFields(value, currentKey = '') {
  if (Array.isArray(value)) {
    return value.map((item) => normalizeAssetFields(item))
  }

  if (value && typeof value === 'object') {
    return Object.fromEntries(
      Object.entries(value).map(([key, item]) => [key, normalizeAssetFields(item, key)]),
    )
  }

  if (typeof value === 'string' && ASSET_FIELD_KEYS.has(currentKey)) {
    return resolveAssetUrl(value)
  }

  return value
}
