import { AUTH_TOKEN_KEY } from './mock'
import { request } from './request'
import { normalizeProfile } from './userTransform'

function persistToken(token) {
  if (typeof window !== 'undefined') {
    if (token) {
      window.localStorage.setItem(AUTH_TOKEN_KEY, token)
    } else {
      window.localStorage.removeItem(AUTH_TOKEN_KEY)
    }
  }
}

export async function loginByPassword(payload) {
  const data = await request({
    url: '/user/auth/login',
    method: 'post',
    data: {
      loginType: 'password',
      phone: payload.account,
      password: payload.password,
    },
  })
  persistToken(data.token)
  return {
    token: data.token,
    user: normalizeProfile(data.userInfo),
  }
}

export async function loginBySms(payload) {
  const data = await request({
    url: '/user/auth/login',
    method: 'post',
    data: {
      loginType: 'sms',
      phone: payload.phone,
      smsCode: payload.code,
    },
  })
  persistToken(data.token)
  return {
    token: data.token,
    user: normalizeProfile(data.userInfo),
  }
}

export async function registerUser(payload) {
  await request({
    url: '/user/auth/register',
    method: 'post',
    data: {
      username: payload.username,
      phone: payload.phone,
      password: payload.password,
      smsCode: payload.code,
    },
  })
  return true
}

export async function getUserProfile() {
  const data = await request({ url: '/user/profile', method: 'get' })
  return normalizeProfile(data)
}

export async function getUserDashboard() {
  const data = await request({ url: '/user/dashboard', method: 'get' })
  return {
    ...data,
    profile: normalizeProfile(data.profile),
  }
}

export async function logoutUser() {
  await request({ url: '/user/auth/logout', method: 'post' })
  persistToken('')
  return true
}

export async function getSession() {
  const localToken = typeof window !== 'undefined' ? window.localStorage.getItem(AUTH_TOKEN_KEY) || '' : ''
  if (!localToken) {
    return { token: '', user: null }
  }
  try {
    const data = await request({ url: '/user/auth/session', method: 'get' })
    return {
      token: localToken,
      user: normalizeProfile(data.user),
    }
  } catch (_e) {
    persistToken('')
    return { token: '', user: null }
  }
}
