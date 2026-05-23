<script setup>
import { reactive, watch } from 'vue'

const props = defineProps({
  modelValue: { type: Boolean, default: false },
  title: { type: String, default: '审核处理' },
  summary: { type: Array, default: () => [] },
})

const emit = defineEmits(['update:modelValue', 'approve', 'reject'])

const form = reactive({
  reason: '',
})

watch(
  () => props.modelValue,
  (value) => {
    if (value) form.reason = ''
  },
)
</script>

<template>
  <el-dialog :model-value="modelValue" :title="title" width="680px" @close="emit('update:modelValue', false)">
    <div class="audit-dialog">
      <div class="audit-dialog__summary">
        <div v-for="item in summary" :key="item.label" class="audit-dialog__item">
          <span>{{ item.label }}</span>
          <strong>{{ item.value || '--' }}</strong>
        </div>
      </div>
      <slot />
      <el-form label-position="top">
        <el-form-item label="驳回原因">
          <el-input v-model="form.reason" type="textarea" :rows="4" placeholder="驳回时请填写原因，便于后续整改。" />
        </el-form-item>
      </el-form>
    </div>
    <template #footer>
      <el-button @click="emit('update:modelValue', false)">取消</el-button>
      <el-button type="danger" plain @click="emit('reject', form.reason)">驳回</el-button>
      <el-button type="primary" @click="emit('approve')">审核通过</el-button>
    </template>
  </el-dialog>
</template>
