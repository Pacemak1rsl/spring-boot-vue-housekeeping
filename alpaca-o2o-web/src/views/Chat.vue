<script setup>
import { onMounted } from 'vue'
import { useRoute } from 'vue-router'
import ChatBox from '@/components/ChatBox.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import { useChatStore } from '@/stores/chat'

const route = useRoute()
const chatStore = useChatStore()

onMounted(async () => {
  await chatStore.loadChat(route.params.shopId)
})

async function handleSend(content) {
  await chatStore.send(route.params.shopId, content)
}
</script>

<template>
  <div class="page-container page-stack" v-if="chatStore.currentShop">
    <section class="page-banner">
      <h1>在线咨询</h1>
      <p class="text-muted">{{ chatStore.currentShop.shopName }} · {{ chatStore.currentShop.serviceArea }}</p>
    </section>

    <section class="panel-card">
      <SectionTitle title="咨询会话" subtitle="支持快捷问题和消息发送" />
      <ChatBox :messages="chatStore.messages" :quick-questions="chatStore.quickQuestions" @send="handleSend" />
    </section>
  </div>
</template>
