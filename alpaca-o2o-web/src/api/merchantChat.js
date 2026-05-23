import { request } from './request'

export async function getMerchantConversations() {
  return request({ url: '/merchant/chat/conversations', method: 'get' })
}

export async function getMerchantChatMessages(userId, shopId) {
  const params = shopId ? { shopId } : {}
  return request({ url: `/merchant/chat/${userId}`, method: 'get', params })
}

export async function sendMerchantChatMessage(userId, content, shopId) {
  return request({
    url: `/merchant/chat/${userId}/send`,
    method: 'post',
    data: { content, shopId },
  })
}
