<script setup>
import { ref } from 'vue'

const props = defineProps({
  messages: {
    type: Array,
    default: () => [],
  },
  quickQuestions: {
    type: Array,
    default: () => [],
  },
})

const emit = defineEmits(['send'])
const inputValue = ref('')

function handleSend(value = inputValue.value) {
  if (!value) return
  emit('send', value)
  inputValue.value = ''
}
</script>

<template>
  <div class="chat-box surface-card">
    <div class="chat-box__messages">
      <div v-for="item in messages" :key="`${item.sender}-${item.id}`" class="chat-box__message" :class="`is-${item.sender}`">
        <div class="chat-box__bubble">{{ item.content }}</div>
        <div class="text-light">{{ item.time }}</div>
      </div>
    </div>

    <div class="chat-box__quick">
      <el-button v-for="item in quickQuestions" :key="item" round @click="handleSend(item)">{{ item }}</el-button>
    </div>

    <div class="chat-box__editor">
      <el-input v-model="inputValue" type="textarea" :rows="3" placeholder="输入咨询内容" />
      <el-button type="primary" @click="handleSend()">发送消息</el-button>
    </div>
  </div>
</template>

<style scoped>
.chat-box {
  padding: 18px;
  display: flex;
  flex-direction: column;
  gap: 18px;
}

.chat-box__messages {
  min-height: 320px;
  max-height: 460px;
  overflow: auto;
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.chat-box__message {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.chat-box__message.is-user {
  align-items: flex-end;
}

.chat-box__bubble {
  max-width: 72%;
  padding: 12px 14px;
  border-radius: 18px;
  background: #f3f5f9;
}

.chat-box__message.is-user .chat-box__bubble {
  background: var(--color-primary);
  color: #fff;
}

.chat-box__quick {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.chat-box__editor {
  display: flex;
  flex-direction: column;
  gap: 12px;
}
</style>
