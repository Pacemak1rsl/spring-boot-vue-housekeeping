<script setup>
import { computed } from 'vue'

const props = defineProps({
  status: { type: String, default: '' },
  text: { type: String, default: '' },
})

const typeMap = {
  enabled: 'success',
  approved: 'success',
  active: 'success',
  online: 'success',
  paid: 'success',
  visible: 'success',
  pending: 'warning',
  pending_review: 'warning',
  pending_accept: 'warning',
  refunding: 'warning',
  unpaid: 'info',
  draft: 'info',
  offline: 'info',
  disabled: 'info',
  reviewed: 'primary',
  rejected: 'danger',
  canceled: 'danger',
  refunded: 'danger',
  abnormal: 'danger',
  hidden: 'danger',
}

const tagType = computed(() => typeMap[props.status] || '')
</script>

<template>
  <el-tag :type="tagType" effect="light" round>
    {{ text || status }}
  </el-tag>
</template>
