<script setup>
import { computed } from 'vue'
import { SERVICE_OPTION_SCHEMAS } from '@/constants/merchant'

const form = defineModel({ type: Object, required: true })

const props = defineProps({
  categoryType: { type: String, default: '' },
})

const schema = computed(() => SERVICE_OPTION_SCHEMAS[props.categoryType] || [])
</script>

<template>
  <div class="merchant-form-section">
    <div class="merchant-section-title">服务选项配置</div>
    <div v-if="schema.length" class="merchant-form-grid">
      <template v-for="item in schema" :key="item.key">
        <el-form-item :label="item.label" :class="{ 'merchant-form-item--wide': item.type === 'textarea' }">
          <el-select v-if="item.type === 'select'" v-model="form[item.key]" placeholder="请选择">
            <el-option v-for="option in item.options" :key="option" :label="option" :value="option" />
          </el-select>
          <el-radio-group v-else-if="item.type === 'radio'" v-model="form[item.key]">
            <el-radio-button v-for="option in item.options" :key="option" :label="option">{{ option }}</el-radio-button>
          </el-radio-group>
          <el-input
            v-else-if="item.type === 'textarea'"
            v-model="form[item.key]"
            type="textarea"
            :rows="3"
            :placeholder="item.placeholder || '请输入内容'"
          />
          <el-input v-else v-model="form[item.key]" :placeholder="item.placeholder || '请输入内容'" />
        </el-form-item>
      </template>
    </div>
    <div v-else class="merchant-empty-state" style="min-height: 120px;">
      <div>
        <strong>请先选择服务分类</strong>
        <p style="margin-top: 8px;">系统会根据不同家政服务类型自动展示对应配置项。</p>
      </div>
    </div>
  </div>
</template>
