<script setup>
import { computed, onMounted, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import UploadBox from '@/components/merchant/UploadBox.vue'
import { useMerchantAuthStore } from '@/stores/merchantAuth'

const router = useRouter()
const authStore = useMerchantAuthStore()

const profileForm = reactive({
  account: '',
  name: '',
  contactName: '',
  phone: '',
  avatar: '',
})

const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: '',
})

const merchantInfo = computed(() => authStore.merchantInfo || {})

function syncProfile() {
  profileForm.account = merchantInfo.value.account || ''
  profileForm.name = merchantInfo.value.name || ''
  profileForm.contactName = merchantInfo.value.contactName || ''
  profileForm.phone = merchantInfo.value.phone || ''
  profileForm.avatar = merchantInfo.value.avatar || ''
}

async function fetchInfo() {
  await authStore.fetchInfo()
  syncProfile()
}

async function saveProfile() {
  await authStore.saveAccount({ ...profileForm })
  ElMessage.success('账号信息已保存')
  syncProfile()
}

async function savePassword() {
  if (!passwordForm.oldPassword || !passwordForm.newPassword || !passwordForm.confirmPassword) {
    ElMessage.warning('请完整填写密码信息')
    return
  }
  if (passwordForm.newPassword !== passwordForm.confirmPassword) {
    ElMessage.warning('两次输入的新密码不一致')
    return
  }
  await authStore.updatePassword({
    oldPassword: passwordForm.oldPassword,
    newPassword: passwordForm.newPassword,
  })
  passwordForm.oldPassword = ''
  passwordForm.newPassword = ''
  passwordForm.confirmPassword = ''
  ElMessage.success('密码修改成功')
}

async function handleLogout() {
  await authStore.logout()
  router.push('/merchant/login')
}

onMounted(async () => {
  if (!authStore.merchantInfo) {
    await fetchInfo()
  } else {
    syncProfile()
  }
})
</script>

<template>
  <div class="merchant-page">
    <div class="merchant-page__header">
      <div>
        <h2>账号设置</h2>
        <p>维护商家账号资料、绑定手机并完成密码更新。</p>
      </div>
      <el-button type="danger" plain @click="handleLogout">退出登录</el-button>
    </div>

    <div class="merchant-grid-2">
      <div class="merchant-panel">
        <div class="merchant-panel__title">账号资料</div>
        <el-form label-width="96px" style="margin-top: 18px;">
          <UploadBox v-model="profileForm.avatar" title="商家头像" tip="用于顶部栏头像与品牌展示" />
          <div class="merchant-form-grid" style="margin-top: 18px;">
            <el-form-item label="商家账号">
              <el-input v-model="profileForm.account" placeholder="登录账号" />
            </el-form-item>
            <el-form-item label="店铺名称">
              <el-input v-model="profileForm.name" placeholder="店铺名称" />
            </el-form-item>
            <el-form-item label="联系人">
              <el-input v-model="profileForm.contactName" placeholder="联系人姓名" />
            </el-form-item>
            <el-form-item label="手机号">
              <el-input v-model="profileForm.phone" placeholder="绑定手机号" />
            </el-form-item>
          </div>
          <div class="merchant-page__actions" style="margin-top: 8px;">
            <el-button type="primary" @click="saveProfile">保存资料</el-button>
          </div>
        </el-form>
      </div>

      <div class="merchant-panel">
        <div class="merchant-panel__title">密码与安全</div>
        <el-form label-width="110px" style="margin-top: 18px;">
          <div class="merchant-form-grid">
            <el-form-item label="原密码">
              <el-input v-model="passwordForm.oldPassword" type="password" show-password placeholder="请输入原密码" />
            </el-form-item>
            <el-form-item label="新密码">
              <el-input v-model="passwordForm.newPassword" type="password" show-password placeholder="请输入新密码" />
            </el-form-item>
            <el-form-item label="确认新密码" class="merchant-form-item--wide">
              <el-input v-model="passwordForm.confirmPassword" type="password" show-password placeholder="请再次输入新密码" />
            </el-form-item>
          </div>
          <div class="merchant-page__actions" style="margin-top: 8px;">
            <el-button type="primary" @click="savePassword">修改密码</el-button>
            <el-button @click="profileForm.phone = merchantInfo.phone || ''">重新绑定手机号</el-button>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>
