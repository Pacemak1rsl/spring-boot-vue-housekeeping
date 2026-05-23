import { computed, ref } from 'vue'
import { defineStore } from 'pinia'
import { getSession, getUserDashboard, getUserProfile, loginByPassword, loginBySms, logoutUser, registerUser } from '@/api/user'

export const useUserStore = defineStore('user', () => {
  const token = ref('')
  const profile = ref(null)
  const dashboard = ref(null)

  const isAuthenticated = computed(() => Boolean(token.value && profile.value))

  async function bootstrap() {
    const session = await getSession()
    token.value = session.token || ''
    profile.value = session.user || null
  }

  async function loginWithPassword(payload) {
    const result = await loginByPassword(payload)
    token.value = result.token
    profile.value = result.user
    return result
  }

  async function loginWithSms(payload) {
    const result = await loginBySms(payload)
    token.value = result.token
    profile.value = result.user
    return result
  }

  async function register(payload) {
    return registerUser(payload)
  }

  async function refreshProfile() {
    profile.value = await getUserProfile()
    return profile.value
  }

  async function loadDashboard() {
    dashboard.value = await getUserDashboard()
    profile.value = dashboard.value.profile
    return dashboard.value
  }

  async function logout() {
    await logoutUser()
    token.value = ''
    profile.value = null
    dashboard.value = null
  }

  return {
    token,
    profile,
    dashboard,
    isAuthenticated,
    bootstrap,
    loginWithPassword,
    loginWithSms,
    register,
    refreshProfile,
    loadDashboard,
    logout,
  }
})
