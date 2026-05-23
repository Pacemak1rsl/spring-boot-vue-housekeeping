import { request } from './request'

function normalizeShop(data = {}) {
  return {
    ...data,
    status: data.status === 'closed' ? 'paused' : data.status,
  }
}

export async function getShopInfo() {
  const data = await request({
    url: '/merchant/shop',
    method: 'get',
  })
  return normalizeShop(data)
}

export async function updateShopInfo(payload = {}) {
  const data = await request({
    url: '/merchant/shop',
    method: 'put',
    data: {
      ...payload,
      status: payload.status === 'paused' ? 'closed' : payload.status,
    },
  })
  return normalizeShop(data)
}

export async function updateShopStatus(payload = {}) {
  const data = await request({
    url: '/merchant/shop/status',
    method: 'put',
    data: {
      status: payload.status === 'paused' ? 'closed' : payload.status,
    },
  })
  return normalizeShop(data)
}
