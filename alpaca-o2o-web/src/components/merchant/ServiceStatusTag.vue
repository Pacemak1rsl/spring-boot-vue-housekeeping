<script setup>
import { computed } from 'vue'
import { SERVICE_STATUS_MAP } from '@/constants/merchant'

const props = defineProps({
  status: { type: String, default: '' },
})

const tagType = computed(() => ({
  draft: 'info',
  pending_review: 'warning',
  online: 'success',
  offline: 'info',
  rejected: 'danger',
})[props.status] || '')
</script>

<template>
  <el-tag :type="tagType" effect="light" round>{{ SERVICE_STATUS_MAP[status] || status }}</el-tag>
</template>
