import { request } from './request'

function normalizeMerchantInfo(data = {}) {
  return {
    ...data,
    name: data.name || data.merchantName || '',
  }
}

export async function merchantLogin(payload) {
  const data = await request({
    url: '/merchant/auth/login',
    method: 'post',
    data: payload,
  })

  return {
    ...data,
    merchantInfo: normalizeMerchantInfo(data?.merchantInfo || {}),
  }
}

export function merchantLogout() {
  return request({
    url: '/merchant/auth/logout',
    method: 'post',
  })
}

export function submitMerchantApply(payload = {}) {
  return request({
    url: '/merchant/apply',
    method: 'post',
    data: {
      account: payload.account,
      password: payload.password,
      shopName: payload.shopName,
      contactName: payload.contactName,
      phone: payload.phone,
      mainServices: payload.mainServices || payload.mainServiceType || '',
      shopAddress: payload.shopAddress || payload.address || '',
      serviceArea: payload.serviceArea || '',
      businessHours: payload.businessHours || '',
      description: payload.description || '',
      licenseImage: payload.licenseImage || payload.businessLicense || '',
      idCardImage: payload.idCardImage || payload.identityProof || '',
      coverImage: payload.coverImage || payload.shopCover || '',
    },
  })
}

export async function getMerchantInfo() {
  const data = await request({
    url: '/merchant/profile',
    method: 'get',
  })
  return normalizeMerchantInfo(data)
}

export async function updateMerchantAccount(payload = {}) {
  const data = await request({
    url: '/merchant/profile',
    method: 'put',
    data: {
      account: payload.account,
      merchantName: payload.merchantName || payload.name || '',
      name: payload.name || payload.merchantName || '',
      contactName: payload.contactName,
      phone: payload.phone,
      avatar: payload.avatar,
    },
  })
  return normalizeMerchantInfo(data)
}

export function changeMerchantPassword(payload) {
  return request({
    url: '/merchant/profile/password',
    method: 'put',
    data: payload,
  })
}
