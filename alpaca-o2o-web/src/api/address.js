import { request } from './request'
import { normalizeAddress } from './userTransform'

function toAddressPayload(payload) {
  return {
    contactName: payload.contactName,
    contactPhone: payload.contactPhone,
    area: payload.fullAddress || payload.area || '',
    detail: payload.detailAddress || payload.fullAddress || payload.detail || '',
    doorNo: payload.doorNo || '',
    longitude: payload.lng ?? payload.longitude ?? 0,
    latitude: payload.lat ?? payload.latitude ?? 0,
    isDefault: Boolean(payload.isDefault),
  }
}

export async function getAddresses() {
  const data = await request({ url: '/user/address', method: 'get' })
  return (data || []).map(normalizeAddress)
}

export async function saveAddress(payload) {
  const config = payload.id
    ? {
        url: `/user/address/${payload.id}`,
        method: 'put',
        data: toAddressPayload(payload),
      }
    : {
        url: '/user/address',
        method: 'post',
        data: toAddressPayload(payload),
      }
  const data = await request(config)
  return (data || []).map(normalizeAddress)
}

export async function deleteAddress(addressId) {
  const data = await request({ url: `/user/address/${addressId}`, method: 'delete' })
  return (data || []).map(normalizeAddress)
}

export async function setDefaultAddress(addressId) {
  const data = await request({ url: `/user/address/${addressId}/default`, method: 'put' })
  return (data || []).map(normalizeAddress)
}
