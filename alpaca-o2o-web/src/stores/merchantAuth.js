import { computed, ref } from 'vue'
import { defineStore } from 'pinia'
import {
  changeMerchantPassword,
  getMerchantInfo,
  merchantLogin,
  merchantLogout,
  submitMerchantApply,
  updateMerchantAccount,
} from '@/api/merchantAuth'
import { MERCHANT_INFO_KEY, MERCHANT_TOKEN_KEY, getMerchantStoredSession } from '@/api/mock'

function persistSession(token, merchantInfo) {
  if (typeof window === 'undefined') return
  if (token) {
    window.localStorage.setItem(MERCHANT_TOKEN_KEY, token)
    window.localStorage.setItem(MERCHANT_INFO_KEY, JSON.stringify(merchantInfo || null))
    return
  }
  window.localStorage.removeItem(MERCHANT_TOKEN_KEY)
  window.localStorage.removeItem(MERCHANT_INFO_KEY)
}

export const useMerchantAuthStore = defineStore('merchantAuth', () => {
  const token = ref('')
  const merchantInfo = ref(null)
  const loading = ref(false)

  const isLoggedIn = computed(() => !!token.value)

  function bootstrap() {
    const session = getMerchantStoredSession()
    token.value = session.token || ''
    merchantInfo.value = session.merchantInfo
      ? {
          ...session.merchantInfo,
          name: session.merchantInfo.name || session.merchantInfo.merchantName || '',
        }
      : null
    if (token.value) {
      fetchInfo().catch(() => {
        token.value = ''
        merchantInfo.value = null
        persistSession('', null)
      })
    }
  }

  async function login(payload) {
    loading.value = true
    try {
      const data = await merchantLogin(payload)
      token.value = data.token
      merchantInfo.value = data.merchantInfo
      persistSession(token.value, merchantInfo.value)
      return data
    } finally {
      loading.value = false
    }
  }

  async function fetchInfo() {
    merchantInfo.value = await getMerchantInfo()
    persistSession(token.value, merchantInfo.value)
    return merchantInfo.value
  }

  async function saveAccount(payload) {
    merchantInfo.value = await updateMerchantAccount(payload)
    persistSession(token.value, merchantInfo.value)
    return merchantInfo.value
  }

  async function updatePassword(payload) {
    return changeMerchantPassword(payload)
  }

  async function apply(payload) {
    return submitMerchantApply(payload)
  }

  async function logout() {
    await merchantLogout()
    token.value = ''
    merchantInfo.value = null
    persistSession('', null)
  }

  return {
    token,
    merchantInfo,
    loading,
    isLoggedIn,
    bootstrap,
    login,
    fetchInfo,
    saveAccount,
    updatePassword,
    apply,
    logout,
  }
})
