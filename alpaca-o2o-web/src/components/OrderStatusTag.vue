<script setup>
import { computed } from 'vue'

const props = defineProps({
  status: {
    type: String,
    required: true,
  },
})

const mapping = {
  pending_payment: { label: '待支付', type: 'warning' },
  pending_accept: { label: '待接单', type: 'primary' },
  in_service: { label: '服务中', type: 'success' },
  pending_review: { label: '待评价', type: 'warning' },
  reviewed: { label: '已评价', type: 'info' },
  canceled: { label: '已取消', type: 'danger' },
  refunding: { label: '退款中', type: 'warning' },
  refunded: { label: '已退款', type: 'info' },
}

const config = computed(() => mapping[props.status] || { label: props.status, type: 'info' })
</script>

<template>
  <el-tag :type="config.type" round effect="light">{{ config.label }}</el-tag>
</template>
