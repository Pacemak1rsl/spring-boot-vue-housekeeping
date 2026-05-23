import { computed, ref } from 'vue'
import { defineStore } from 'pinia'
import { adminLogin, adminLogout, getAdminInfo, getAdminStoredSession } from '@/api/adminAuth'

export const useAdminAuthStore = defineStore('adminAuth', () => {
  const token = ref('')
  const adminInfo = ref(null)
  const loading = ref(false)

  const isLoggedIn = computed(() => !!token.value)

  function bootstrap() {
    const session = getAdminStoredSession()
    token.value = session.token || ''
    adminInfo.value = session.adminInfo || null
  }

  async function login(payload) {
    loading.value = true
    try {
      const data = await adminLogin(payload)
      token.value = data.token
      adminInfo.value = data.adminInfo
      return data
    } finally {
      loading.value = false
    }
  }

  async function fetchInfo() {
    adminInfo.value = await getAdminInfo()
    return adminInfo.value
  }

  async function logout() {
    await adminLogout()
    token.value = ''
    adminInfo.value = null
  }

  return {
    token,
    adminInfo,
    loading,
    isLoggedIn,
    bootstrap,
    login,
    fetchInfo,
    logout,
  }
})
