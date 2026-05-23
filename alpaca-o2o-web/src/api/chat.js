import { request } from './request'
import { normalizeChatPayload } from './userTransform'

export async function getShopChat(shopId) {
  const data = await request({ url: `/user/chat/${shopId}`, method: 'get' })
  return normalizeChatPayload(data)
}

export async function sendChatMessage(shopId, content) {
  const data = await request({
    url: `/user/chat/${shopId}/send`,
    method: 'post',
    data: { content },
  })
  return normalizeChatPayload(data)
}
