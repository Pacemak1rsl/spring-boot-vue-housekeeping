import { ref } from 'vue'
import { defineStore } from 'pinia'
import { getShopChat, sendChatMessage } from '@/api/chat'

export const useChatStore = defineStore('chat', () => {
  const currentShop = ref(null)
  const messages = ref([])
  const quickQuestions = ref([])

  async function loadChat(shopId) {
    const data = await getShopChat(shopId)
    currentShop.value = data.shop
    messages.value = data.messages
    quickQuestions.value = data.quickQuestions
    return data
  }

  async function send(shopId, content) {
    const data = await sendChatMessage(shopId, content)
    currentShop.value = data.shop
    messages.value = data.messages
    quickQuestions.value = data.quickQuestions
    return data
  }

  return {
    currentShop,
    messages,
    quickQuestions,
    loadChat,
    send,
  }
})
