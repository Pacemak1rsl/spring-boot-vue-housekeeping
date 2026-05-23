import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getMerchantConversations, getMerchantChatMessages, sendMerchantChatMessage } from '@/api/merchantChat'

export const useMerchantChatStore = defineStore('merchantChat', () => {
  const conversations = ref([])
  const messages = ref([])
  const activeUserId = ref(null)
  const activeShopId = ref(null)
  const loading = ref(false)

  async function fetchConversations() {
    conversations.value = await getMerchantConversations()
    return conversations.value
  }

  async function selectUser(userId, shopId) {
    activeUserId.value = userId
    activeShopId.value = shopId
    loading.value = true
    try {
      messages.value = await getMerchantChatMessages(userId, shopId)
    } finally {
      loading.value = false
    }
  }

  async function send(content) {
    if (!activeUserId.value) return
    const data = await sendMerchantChatMessage(activeUserId.value, content, activeShopId.value)
    messages.value.push({
      ...data,
      time: data.createTime ? String(data.createTime).replace('T', ' ') : '',
    })
    return data
  }

  async function refreshMessages() {
    if (!activeUserId.value) return
    messages.value = await getMerchantChatMessages(activeUserId.value, activeShopId.value)
  }

  return {
    conversations,
    messages,
    activeUserId,
    activeShopId,
    loading,
    fetchConversations,
    selectUser,
    send,
    refreshMessages,
  }
})
