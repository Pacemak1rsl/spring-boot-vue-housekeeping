<script setup>
import { computed } from 'vue'
import { SERVICE_CATEGORIES } from '@/constants/merchant'
import ServiceOptionConfig from './ServiceOptionConfig.vue'
import UploadBox from './UploadBox.vue'

const form = defineModel({ type: Object, required: true })

defineProps({
  loading: { type: Boolean, default: false },
  isEdit: { type: Boolean, default: false },
})

const emit = defineEmits(['save-draft', 'submit-review', 'cancel'])

const tagsText = computed({
  get: () => (form.value.tags || []).join('、'),
  set: (value) => {
    form.value.tags = String(value || '')
      .split(/[、,，]/)
      .map((item) => item.trim())
      .filter(Boolean)
  },
})

const processText = computed({
  get: () => (form.value.process || []).join('\n'),
  set: (value) => {
    form.value.process = String(value || '')
      .split('\n')
      .map((item) => item.trim())
      .filter(Boolean)
  },
})

const guaranteeText = computed({
  get: () => (form.value.guarantee || []).join('\n'),
  set: (value) => {
    form.value.guarantee = String(value || '')
      .split('\n')
      .map((item) => item.trim())
      .filter(Boolean)
  },
})

const precautionsText = computed({
  get: () => (form.value.precautions || []).join('\n'),
  set: (value) => {
    form.value.precautions = String(value || '')
      .split('\n')
      .map((item) => item.trim())
      .filter(Boolean)
  },
})
</script>

<template>
  <div class="merchant-service-form">
    <div class="merchant-form-section">
      <div class="merchant-section-title">基础信息</div>
      <div class="merchant-form-grid">
        <el-form-item label="服务名称" class="merchant-form-item--wide">
          <el-input v-model="form.name" placeholder="请输入服务名称" />
        </el-form-item>
        <el-form-item label="服务分类">
          <el-select v-model="form.categoryType" placeholder="请选择服务分类">
            <el-option v-for="item in SERVICE_CATEGORIES" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="服务价格">
          <el-input-number v-model="form.price" :min="0" :step="10" />
        </el-form-item>
        <el-form-item label="原价">
          <el-input-number v-model="form.originalPrice" :min="0" :step="10" />
        </el-form-item>
        <el-form-item label="服务时长">
          <el-input v-model="form.duration" placeholder="例如 2 小时 / 半天" />
        </el-form-item>
        <el-form-item label="服务区域">
          <el-input v-model="form.serviceArea" placeholder="请输入服务区域" />
        </el-form-item>
        <el-form-item label="服务标签" class="merchant-form-item--wide">
          <el-input v-model="tagsText" placeholder="多个标签请用 、 或 ， 分隔" />
        </el-form-item>
      </div>
    </div>

    <div class="merchant-form-section">
      <div class="merchant-section-title">展示素材</div>
      <UploadBox v-model="form.coverImage" title="上传服务封面图" tip="建议尺寸 800x600，支持 JPG / PNG 格式" />
    </div>

    <ServiceOptionConfig v-model="form.optionConfig" :category-type="form.categoryType" />

    <div class="merchant-form-section">
      <div class="merchant-section-title">服务说明</div>
      <div class="merchant-form-grid">
        <el-form-item label="服务简介" class="merchant-form-item--wide">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="概述服务卖点和适用场景" />
        </el-form-item>
        <el-form-item label="服务详情" class="merchant-form-item--wide">
          <el-input v-model="form.details" type="textarea" :rows="4" placeholder="详细说明服务范围、人员安排和使用材料" />
        </el-form-item>
        <el-form-item label="服务流程" class="merchant-form-item--wide">
          <el-input v-model="processText" type="textarea" :rows="4" placeholder="每行一个流程步骤" />
        </el-form-item>
        <el-form-item label="服务保障" class="merchant-form-item--wide">
          <el-input v-model="guaranteeText" type="textarea" :rows="4" placeholder="每行一个服务保障点" />
        </el-form-item>
        <el-form-item label="注意事项" class="merchant-form-item--wide">
          <el-input v-model="precautionsText" type="textarea" :rows="4" placeholder="每行一个注意事项" />
        </el-form-item>
      </div>
    </div>

    <div class="merchant-service-form__footer">
      <el-button @click="emit('cancel')">返回列表</el-button>
      <el-button :loading="loading" @click="emit('save-draft')">保存草稿</el-button>
      <el-button type="primary" :loading="loading" @click="emit('submit-review')">
        {{ isEdit ? '保存并提交审核' : '提交审核' }}
      </el-button>
    </div>
  </div>
</template>
