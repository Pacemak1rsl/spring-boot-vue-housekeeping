<script setup>
import { onMounted, reactive, ref, watch } from 'vue'
import { ElMessage } from 'element-plus'
import UploadBox from '@/components/merchant/UploadBox.vue'
import { SERVICE_CATEGORIES } from '@/constants/merchant'
import { useMerchantShopStore } from '@/stores/merchantShop'
import { formatArrayText, formatShopStatus } from '@/utils/merchantFormat'

const shopStore = useMerchantShopStore()
const saving = ref(false)
const form = reactive({
  shopName: '',
  logo: '',
  cover: '',
  description: '',
  phone: '',
  address: '',
  serviceArea: '',
  businessHours: '',
  mainServices: [],
  score: 4.9,
  status: 'open',
})

watch(
  () => shopStore.shopInfo,
  (value) => {
    if (!value) return
    Object.assign(form, {
      ...value,
      mainServices: [...(value.mainServices || [])],
    })
  },
  { immediate: true },
)

async function saveShop() {
  saving.value = true
  try {
    await shopStore.saveShopInfo(form)
    ElMessage.success('店铺信息已保存')
  } finally {
    saving.value = false
  }
}

async function toggleStatus() {
  const nextStatus = form.status === 'open' ? 'paused' : 'open'
  form.status = nextStatus
  await shopStore.saveShopStatus(nextStatus)
  ElMessage.success(`店铺状态已切换为 ${formatShopStatus(nextStatus)}`)
}

onMounted(() => {
  if (!shopStore.shopInfo) {
    shopStore.fetchShopInfo()
  }
})
</script>

<template>
  <div class="merchant-page">
    <div class="merchant-page__header">
      <div>
        <h2>店铺管理</h2>
        <p>维护店铺基本信息、营业状态和展示素材，确保用户端看到完整可信的店铺形象。</p>
      </div>
      <div class="merchant-table-actions">
        <el-button @click="toggleStatus">{{ form.status === 'open' ? '暂停营业' : '恢复营业' }}</el-button>
        <el-button type="primary" :loading="saving" @click="saveShop">保存修改</el-button>
      </div>
    </div>

    <div class="merchant-grid-2">
      <div class="merchant-panel merchant-preview-card">
        <img :src="form.cover" class="merchant-preview-card__cover" alt="店铺封面" />
        <div class="merchant-preview-card__meta">
          <img :src="form.logo" class="merchant-preview-card__logo" alt="店铺 Logo" />
        </div>
        <div class="merchant-preview-card__body">
          <h3>{{ form.shopName }}</h3>
          <p>{{ form.description }}</p>
          <div class="merchant-preview-tags">
            <span>评分 {{ form.score }}</span>
            <span>{{ formatShopStatus(form.status) }}</span>
            <span>{{ formatArrayText(form.mainServices) }}</span>
          </div>
        </div>
      </div>

      <div class="merchant-panel">
        <div class="merchant-panel__title">店铺信息表单</div>
        <el-form label-position="top" style="margin-top: 16px;">
          <div class="merchant-grid-2" style="margin-bottom: 20px;">
            <UploadBox v-model="form.logo" title="上传店铺 Logo" />
            <UploadBox v-model="form.cover" title="上传店铺封面" />
          </div>
          <div class="merchant-form-grid">
            <el-form-item label="店铺名称"><el-input v-model="form.shopName" /></el-form-item>
            <el-form-item label="联系电话"><el-input v-model="form.phone" /></el-form-item>
            <el-form-item label="店铺地址"><el-input v-model="form.address" /></el-form-item>
            <el-form-item label="服务区域"><el-input v-model="form.serviceArea" /></el-form-item>
            <el-form-item label="营业时间"><el-input v-model="form.businessHours" /></el-form-item>
            <el-form-item label="主营服务">
              <el-select v-model="form.mainServices" multiple collapse-tags collapse-tags-tooltip>
                <el-option v-for="item in SERVICE_CATEGORIES" :key="item.value" :label="item.label" :value="item.label" />
              </el-select>
            </el-form-item>
            <el-form-item label="店铺简介" class="merchant-form-item--wide">
              <el-input v-model="form.description" type="textarea" :rows="5" />
            </el-form-item>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>
