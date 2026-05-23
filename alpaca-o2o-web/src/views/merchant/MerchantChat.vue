<script setup>
import { computed, onMounted, onUnmounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import EmptyState from '@/components/merchant/EmptyState.vue'
import { useMerchantChatStore } from '@/stores/merchantChat'

const chatStore = useMerchantChatStore()
const inputMessage = ref('')
const sending = ref(false)
const chatBodyRef = ref(null)
let pollTimer = null

const conversations = computed(() => chatStore.conversations || [])
const messages = computed(() => (chatStore.messages || []).map((item) => ({
  ...item,
  time: item.createTime ? String(item.createTime).replace('T', ' ').slice(0, 16) : '',
})))
const activeUserId = computed(() => chatStore.activeUserId)

async function fetchConversations() {
  await chatStore.fetchConversations()
}

async function handleSelectUser(conversation) {
  await chatStore.selectUser(conversation.userId, conversation.shopId)
  scrollToBottom()
}

function scrollToBottom() {
  setTimeout(() => {
    if (chatBodyRef.value) {
      chatBodyRef.value.scrollTop = chatBodyRef.value.scrollHeight
    }
  }, 50)
}

async function handleSend() {
  const content = inputMessage.value.trim()
  if (!content) return
  if (!activeUserId.value) {
    ElMessage.warning('请先选择一个会话')
    return
  }
  sending.value = true
  try {
    await chatStore.send(content)
    inputMessage.value = ''
    scrollToBottom()
  } catch {
    ElMessage.error('发送失败，请重试')
  } finally {
    sending.value = false
  }
}

function handleKeydown(e) {
  if (e.key === 'Enter' && !e.shiftKey) {
    e.preventDefault()
    handleSend()
  }
}

async function pollRefresh() {
  if (!activeUserId.value) return
  await chatStore.refreshMessages()
  scrollToBottom()
}

onMounted(async () => {
  await fetchConversations()
  pollTimer = setInterval(pollRefresh, 5000)
})

onUnmounted(() => {
  if (pollTimer) {
    clearInterval(pollTimer)
    pollTimer = null
  }
})
</script>

<template>
  <div class="merchant-chat">
    <div class="merchant-chat__sidebar">
      <div class="merchant-chat__sidebar-header">
        <h3>咨询会话</h3>
      </div>
      <div class="merchant-chat__list">
        <div
          v-for="item in conversations"
          :key="item.userId"
          class="merchant-chat__item"
          :class="{ 'is-active': activeUserId === item.userId }"
          @click="handleSelectUser(item)"
        >
          <div class="merchant-chat__item-avatar">
            <el-avatar :size="40" :src="item.userAvatar">{{ (item.userName || '').slice(0, 1) }}</el-avatar>
          </div>
          <div class="merchant-chat__item-info">
            <div class="merchant-chat__item-top">
              <span class="merchant-chat__item-name">{{ item.userName }}</span>
              <span class="merchant-chat__item-time">{{ item.lastMessageTime ? String(item.lastMessageTime).replace('T', ' ').slice(5, 16) : '' }}</span>
            </div>
            <div class="merchant-chat__item-bottom">
              <span class="merchant-chat__item-msg">{{ item.lastMessage }}</span>
              <el-badge v-if="item.unreadCount > 0" :value="item.unreadCount" :max="99" />
            </div>
          </div>
        </div>
        <EmptyState v-if="conversations.length === 0" description="暂无咨询会话" />
      </div>
    </div>

    <div class="merchant-chat__main">
      <template v-if="activeUserId">
        <div class="merchant-chat__header">
          <h3>聊天记录</h3>
        </div>
        <div ref="chatBodyRef" class="merchant-chat__body">
          <div
            v-for="item in messages"
            :key="item.id"
            class="merchant-chat__msg"
            :class="item.fromRole === 'merchant' ? 'is-mine' : 'is-other'"
          >
            <div class="merchant-chat__bubble">{{ item.content }}</div>
            <div class="merchant-chat__msg-time">{{ item.time }}</div>
          </div>
          <EmptyState v-if="messages.length === 0" description="暂无消息，发送第一条消息吧" />
        </div>
        <div class="merchant-chat__editor">
          <el-input
            v-model="inputMessage"
            type="textarea"
            :rows="3"
            placeholder="输入回复内容，按 Enter 发送"
            @keydown="handleKeydown"
          />
          <div class="merchant-chat__editor-actions">
            <el-button type="primary" :loading="sending" @click="handleSend">发送</el-button>
          </div>
        </div>
      </template>
      <template v-else>
        <div class="merchant-chat__empty">
          <EmptyState description="请选择左侧会话开始聊天" />
        </div>
      </template>
    </div>
  </div>
</template>

<style scoped>
.merchant-chat {
  display: flex;
  height: calc(100vh - 120px);
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
  border: 1px solid #ebeef5;
}

.merchant-chat__sidebar {
  width: 300px;
  border-right: 1px solid #ebeef5;
  display: flex;
  flex-direction: column;
  background: #fafbfc;
}

.merchant-chat__sidebar-header {
  padding: 16px 18px;
  border-bottom: 1px solid #ebeef5;
}

.merchant-chat__sidebar-header h3 {
  margin: 0;
  font-size: 15px;
  color: #303133;
}

.merchant-chat__list {
  flex: 1;
  overflow-y: auto;
}

.merchant-chat__item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 14px 18px;
  cursor: pointer;
  transition: background 0.2s;
  border-bottom: 1px solid #f0f2f5;
}

.merchant-chat__item:hover {
  background: #ecf5ff;
}

.merchant-chat__item.is-active {
  background: #ecf5ff;
}

.merchant-chat__item-info {
  flex: 1;
  min-width: 0;
}

.merchant-chat__item-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
}

.merchant-chat__item-name {
  font-size: 14px;
  color: #303133;
  font-weight: 500;
}

.merchant-chat__item-time {
  font-size: 12px;
  color: #909399;
  flex-shrink: 0;
}

.merchant-chat__item-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.merchant-chat__item-msg {
  font-size: 13px;
  color: #909399;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  flex: 1;
  margin-right: 8px;
}

.merchant-chat__main {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-width: 0;
}

.merchant-chat__header {
  padding: 16px 20px;
  border-bottom: 1px solid #ebeef5;
}

.merchant-chat__header h3 {
  margin: 0;
  font-size: 15px;
  color: #303133;
}

.merchant-chat__body {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
  display: flex;
  flex-direction: column;
  gap: 16px;
  background: #f5f7fa;
}

.merchant-chat__msg {
  display: flex;
  flex-direction: column;
  gap: 4px;
  max-width: 70%;
}

.merchant-chat__msg.is-mine {
  align-self: flex-end;
}

.merchant-chat__msg.is-other {
  align-self: flex-start;
}

.merchant-chat__bubble {
  padding: 10px 14px;
  border-radius: 12px;
  font-size: 14px;
  line-height: 1.5;
  word-break: break-word;
}

.merchant-chat__msg.is-mine .merchant-chat__bubble {
  background: #409eff;
  color: #fff;
  border-bottom-right-radius: 4px;
}

.merchant-chat__msg.is-other .merchant-chat__bubble {
  background: #fff;
  color: #303133;
  border-bottom-left-radius: 4px;
  border: 1px solid #ebeef5;
}

.merchant-chat__msg-time {
  font-size: 12px;
  color: #909399;
}

.merchant-chat__msg.is-mine .merchant-chat__msg-time {
  text-align: right;
}

.merchant-chat__editor {
  padding: 16px 20px;
  border-top: 1px solid #ebeef5;
  background: #fff;
}

.merchant-chat__editor-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 10px;
}

.merchant-chat__empty {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f5f7fa;
}
</style>
