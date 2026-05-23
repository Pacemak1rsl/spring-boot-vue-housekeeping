import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getAdminOptions } from '@/api/adminSettings'

export const useAdminAppStore = defineStore('adminApp', () => {
  const pageTitle = ref('数据概览')
  const options = ref({
    merchants: [],
    users: [],
    categories: [],
  })

  function setPageTitle(title) {
    pageTitle.value = title || '管理员后台'
  }

  async function fetchOptions() {
    options.value = await getAdminOptions()
    return options.value
  }

  return {
    pageTitle,
    options,
    setPageTitle,
    fetchOptions,
  }
})
