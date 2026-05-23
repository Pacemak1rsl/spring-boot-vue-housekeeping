<script setup>
import { computed } from 'vue'
import { ORDER_STATUS_MAP } from '@/constants/merchant'

const props = defineProps({
  status: { type: String, default: '' },
})

const tagType = computed(() => ({
  pending_accept: 'warning',
  in_service: 'primary',
  pending_review: 'success',
  reviewed: 'success',
  canceled: 'danger',
  refunding: 'warning',
  refunded: 'info',
})[props.status] || '')
</script>

<template>
  <el-tag :type="tagType" effect="light" round>{{ ORDER_STATUS_MAP[status] || status }}</el-tag>
</template>
