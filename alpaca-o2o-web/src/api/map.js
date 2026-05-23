import { request } from './request'
import { normalizeMapLocation } from './userTransform'

export async function getCurrentLocation() {
  const list = await searchAddress('')
  return list[0] || null
}

export async function searchAddress(keyword) {
  const data = await request({
    url: '/common/map/search',
    method: 'get',
    params: { keyword: keyword || '' },
  })
  return (data || []).map(normalizeMapLocation)
}

export async function reverseGeocode(lng, lat) {
  const data = await request({
    url: '/common/map/reverse',
    method: 'get',
    params: { lng, lat },
  })
  return normalizeMapLocation(data)
}

export async function calculateDistance(from, to) {
  const data = await request({
    url: '/common/map/distance',
    method: 'get',
    params: {
      fromLng: from.lng,
      fromLat: from.lat,
      toLng: to.lng,
      toLat: to.lat,
    },
  })
  return data.distanceKm
}
