<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Lock, User } from '@element-plus/icons-vue'
import { useMerchantAuthStore } from '@/stores/merchantAuth'

const router = useRouter()
const authStore = useMerchantAuthStore()

const form = reactive({
  account: 'merchant01',
  password: 'merchant123',
})

async function handleLogin() {
  if (!form.account || !form.password) {
    ElMessage.warning('请输入账号和密码')
    return
  }
  try {
    await authStore.login(form)
    ElMessage.success('登录成功，欢迎进入商家中心')
    router.push('/merchant/dashboard')
  } catch (error) {
    ElMessage.error(error.message || '登录失败')
  }
}
</script>

<template>
  <div class="merchant-login">
    <div class="merchant-login__brand">
      <div class="merchant-login__badge">Merchant Workspace</div>
      <h1>小羊驼商家中心</h1>
      <p>管理店铺服务与订单，一站式商家经营管理后台。</p>
      <div class="merchant-login__highlights">
        <div>
          <strong>店铺经营全链路</strong>
          <span>统一处理店铺资料、营业状态、服务发布、订单跟进和评价回复。</span>
        </div>
        <div>
          <strong>优惠券与数据闭环</strong>
          <span>优惠券、评价和统计看板全部集中在同一个后台中，高效管理店铺运营。</span>
        </div>
      </div>
    </div>

    <div class="merchant-login__card">
      <div class="merchant-login__form">
        <h2>商家登录</h2>
        <p>默认演示账号：`merchant01` / `merchant123`</p>
        <el-form label-position="top" @submit.prevent="handleLogin">
          <el-form-item label="登录账号">
            <el-input v-model="form.account" placeholder="请输入商家账号" :prefix-icon="User" />
          </el-form-item>
          <el-form-item label="登录密码">
            <el-input v-model="form.password" type="password" show-password placeholder="请输入密码" :prefix-icon="Lock" />
          </el-form-item>
          <el-button type="primary" class="merchant-login__submit" :loading="authStore.loading" style="width: 100%; height: 48px;" @click="handleLogin">
            登录商家中心
          </el-button>
          <div class="merchant-login__actions">
            <el-button plain style="flex: 1;" @click="router.push('/merchant/apply')">商家入驻申请</el-button>
            <el-button style="flex: 1;" @click="router.push('/')">返回用户端首页</el-button>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>
