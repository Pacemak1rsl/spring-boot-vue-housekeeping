<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import MerchantServiceForm from '@/components/merchant/MerchantServiceForm.vue'
import { SERVICE_CATEGORY_MAP } from '@/constants/merchant'
import { useMerchantServiceStore } from '@/stores/merchantService'

const route = useRoute()
const router = useRouter()
const serviceStore = useMerchantServiceStore()
const saving = ref(false)
const isEdit = ref(false)

const form = reactive({
  name: '',
  categoryType: '',
  categoryName: '',
  coverImage: '',
  price: 0,
  originalPrice: 0,
  duration: '',
  serviceArea: '',
  tags: [],
  description: '',
  details: '',
  process: [],
  guarantee: [],
  precautions: [],
  optionConfig: {},
})

function fillForm(data) {
  Object.assign(form, {
    ...data,
    tags: [...(data.tags || [])],
    process: [...(data.process || [])],
    guarantee: [...(data.guarantee || [])],
    precautions: [...(data.precautions || [])],
    optionConfig: { ...(data.optionConfig || {}) },
  })
}

function validateForm() {
  if (!form.name || !form.categoryType) {
    ElMessage.warning('请先填写服务名称和服务分类')
    return false
  }
  if (!Number(form.price)) {
    ElMessage.warning('请设置有效的服务价格')
    return false
  }
  return true
}

async function saveDraft() {
  if (!validateForm()) return
  saving.value = true
  try {
    const payload = {
      ...form,
      categoryName: SERVICE_CATEGORY_MAP[form.categoryType] || '',
      submitForReview: false,
    }
    if (isEdit.value) {
      await serviceStore.update(route.params.id, payload)
    } else {
      await serviceStore.create(payload)
    }
    ElMessage.success('草稿已保存')
    router.push('/merchant/services')
  } finally {
    saving.value = false
  }
}

async function submitReview() {
  if (!validateForm()) return
  saving.value = true
  try {
    const payload = {
      ...form,
      categoryName: SERVICE_CATEGORY_MAP[form.categoryType] || '',
      submitForReview: true,
    }
    if (isEdit.value) {
      await serviceStore.update(route.params.id, payload)
    } else {
      await serviceStore.create(payload)
    }
    ElMessage.success('服务已提交审核')
    router.push('/merchant/services')
  } finally {
    saving.value = false
  }
}

onMounted(async () => {
  if (route.params.id) {
    isEdit.value = true
    const data = await serviceStore.fetchServiceDetail(route.params.id)
    fillForm(data)
  }
})
</script>

<template>
  <div class="merchant-page">
    <div class="merchant-page__header">
      <div>
        <h2>{{ isEdit ? '编辑服务' : '发布服务' }}</h2>
        <p>按任务书要求分块填写服务信息、动态选项配置和服务说明。</p>
      </div>
    </div>

    <div class="merchant-panel">
      <MerchantServiceForm
        v-model="form"
        :loading="saving"
        :is-edit="isEdit"
        @save-draft="saveDraft"
        @submit-review="submitReview"
        @cancel="router.push('/merchant/services')"
      />
    </div>
  </div>
</template>
