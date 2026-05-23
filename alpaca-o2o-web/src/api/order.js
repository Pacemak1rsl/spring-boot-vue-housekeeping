import { request } from './request'
import { buildOrderCreatePayload, normalizeOrderDetail, normalizeOrderSummary } from './userTransform'

function buildCustomLocationAddressPayload(payload) {
  const fullAddress = String(payload.customLocation?.fullAddress || '').trim()
  const poiName = String(payload.customLocation?.name || '').trim()
  const fallbackAddress = String(payload.serviceAddress || '').trim()
  const area = fullAddress || fallbackAddress
  const detail = poiName && poiName !== area && !area.includes(poiName) ? poiName : area

  return {
    contactName: payload.contactName,
    contactPhone: payload.contactPhone,
    area,
    detail,
    doorNo: '',
    longitude: payload.customLocation?.lng || 0,
    latitude: payload.customLocation?.lat || 0,
    isDefault: false,
  }
}

export async function getOrders(status) {
  const data = await request({
    url: '/user/orders',
    method: 'get',
    params: { status: status || 'all', page: 1, size: 100 },
  })
  return (data.records || []).map(normalizeOrderSummary)
}

export async function getOrderDetail(orderId) {
  const data = await request({ url: `/user/orders/${orderId}`, method: 'get' })
  return normalizeOrderDetail(data)
}

export async function createOrder(payload) {
  let addressId = payload.address?.id || payload.addressId || null
  if (!addressId && payload.customLocation) {
    const addressList = await request({
      url: '/user/address',
      method: 'post',
      data: buildCustomLocationAddressPayload(payload),
    })
    const latestAddress = [...(addressList || [])].sort((a, b) => (b.id || 0) - (a.id || 0))[0]
    addressId = latestAddress?.id || null
  }
  return request({
    url: '/user/orders',
    method: 'post',
    data: buildOrderCreatePayload({
      ...payload,
      addressId,
    }),
  })
}

export async function cancelOrder(orderId) {
  const data = await request({ url: `/user/orders/${orderId}/cancel`, method: 'put' })
  return normalizeOrderDetail(data)
}

export async function simulateMerchantAccept(orderId) {
  const data = await request({ url: `/user/orders/${orderId}/demo-accept`, method: 'put' })
  return normalizeOrderDetail(data)
}

export async function simulateServiceComplete(orderId) {
  const data = await request({ url: `/user/orders/${orderId}/demo-finish`, method: 'put' })
  return normalizeOrderDetail(data)
}

export async function requestRefund(orderId) {
  const data = await request({ url: `/user/orders/${orderId}/refund`, method: 'put' })
  return normalizeOrderDetail(data)
}
