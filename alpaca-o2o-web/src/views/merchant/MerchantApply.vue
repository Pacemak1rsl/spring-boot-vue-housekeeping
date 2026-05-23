<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import UploadBox from '@/components/merchant/UploadBox.vue'
import { SERVICE_CATEGORIES } from '@/constants/merchant'
import { useMerchantAuthStore } from '@/stores/merchantAuth'

const router = useRouter()
const authStore = useMerchantAuthStore()
const successInfo = ref(null)

const form = reactive({
  account: '',
  password: '',
  confirmPassword: '',
  shopName: '',
  mainServiceType: '',
  address: '',
  serviceArea: '',
  businessHours: '',
  description: '',
  contactName: '',
  phone: '',
  businessLicense: '',
  identityProof: '',
  shopCover: '',
  agreeProtocol: false,
})

async function submitApply() {
  if (!form.account || !form.password || !form.shopName || !form.contactName || !form.phone) {
    ElMessage.warning('请完整填写账号、店铺和联系人信息')
    return
  }
  if (form.password !== form.confirmPassword) {
    ElMessage.error('两次输入的密码不一致')
    return
  }
  if (!form.agreeProtocol) {
    ElMessage.error('请先同意平台入驻协议')
    return
  }

  try {
    successInfo.value = await authStore.apply(form)
    ElMessage.success('入驻申请提交成功')
  } catch (error) {
    ElMessage.error(error.message || '提交失败')
  }
}
</script>

<template>
  <div class="merchant-apply-shell">
    <div class="merchant-apply-card">
      <div class="merchant-apply-card__header">
        <h1>商家入驻申请</h1>
        <p>填写账号、店铺、联系人与资质材料信息，提交后进入待审核状态，审核通过即可登录商家后台。</p>
      </div>

      <div v-if="successInfo" class="merchant-panel" style="margin-top: 24px;">
        <div class="merchant-page__header">
          <div>
            <h2>申请已提交</h2>
            <p>当前状态：待审核，请等待管理员审核通过后再登录商家后台。</p>
          </div>
          <el-button type="primary" @click="router.push('/merchant/login')">前往商家登录</el-button>
        </div>
      </div>

      <el-form v-else label-position="top" style="margin-top: 24px; display: flex; flex-direction: column; gap: 20px;">
        <div class="merchant-form-section">
          <div class="merchant-section-title">账号信息</div>
          <div class="merchant-form-grid">
            <el-form-item label="登录账号"><el-input v-model="form.account" placeholder="请输入登录账号" /></el-form-item>
            <el-form-item label="登录密码"><el-input v-model="form.password" type="password" show-password placeholder="请输入登录密码" /></el-form-item>
            <el-form-item label="确认密码" class="merchant-form-item--wide"><el-input v-model="form.confirmPassword" type="password" show-password placeholder="请再次输入密码" /></el-form-item>
          </div>
        </div>

        <div class="merchant-form-section">
          <div class="merchant-section-title">店铺信息</div>
          <div class="merchant-form-grid">
            <el-form-item label="店铺名称"><el-input v-model="form.shopName" placeholder="请输入店铺名称" /></el-form-item>
            <el-form-item label="主营服务类型">
              <el-select v-model="form.mainServiceType" placeholder="请选择主营服务类型">
                <el-option v-for="item in SERVICE_CATEGORIES" :key="item.value" :label="item.label" :value="item.label" />
              </el-select>
            </el-form-item>
            <el-form-item label="店铺地址"><el-input v-model="form.address" placeholder="请输入店铺地址" /></el-form-item>
            <el-form-item label="服务区域"><el-input v-model="form.serviceArea" placeholder="例如 天河区、海珠区" /></el-form-item>
            <el-form-item label="营业时间"><el-input v-model="form.businessHours" placeholder="例如 08:00 - 21:30" /></el-form-item>
            <el-form-item label="店铺简介" class="merchant-form-item--wide"><el-input v-model="form.description" type="textarea" :rows="4" placeholder="请输入店铺简介" /></el-form-item>
          </div>
        </div>

        <div class="merchant-form-section">
          <div class="merchant-section-title">联系人信息</div>
          <div class="merchant-form-grid">
            <el-form-item label="联系人"><el-input v-model="form.contactName" placeholder="请输入联系人" /></el-form-item>
            <el-form-item label="联系电话"><el-input v-model="form.phone" placeholder="请输入联系电话" /></el-form-item>
          </div>
        </div>

        <div class="merchant-form-section">
          <div class="merchant-section-title">资质材料</div>
          <div class="merchant-grid-3">
            <UploadBox v-model="form.businessLicense" title="上传营业执照/资质证明" />
            <UploadBox v-model="form.identityProof" title="上传身份证明" />
            <UploadBox v-model="form.shopCover" title="上传店铺封面" />
          </div>
        </div>

        <div class="merchant-form-section">
          <div class="merchant-section-title">平台协议</div>
          <el-checkbox v-model="form.agreeProtocol">我已阅读并同意《小羊驼平台商家入驻协议》</el-checkbox>
        </div>

        <div class="merchant-service-form__footer">
          <el-button @click="router.push('/merchant/login')">返回登录</el-button>
          <el-button type="primary" @click="submitApply">提交入驻申请</el-button>
        </div>
      </el-form>
    </div>
  </div>
</template>
