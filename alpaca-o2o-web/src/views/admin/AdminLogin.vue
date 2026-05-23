<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Lock, User } from '@element-plus/icons-vue'
import { useAdminAuthStore } from '@/stores/adminAuth'

const router = useRouter()
const authStore = useAdminAuthStore()

const form = reactive({
  username: 'admin',
  password: '123456',
})

async function handleLogin() {
  try {
    await authStore.login(form)
    ElMessage.success('登录成功，欢迎进入管理员后台')
    router.push('/admin/dashboard')
  } catch (error) {
    ElMessage.error(error.message || '登录失败')
  }
}
</script>

<template>
  <div class="admin-login">
    <div class="admin-login__brand">
      <div class="admin-login__badge">Admin Console</div>
      <h1>小羊驼平台管理中心</h1>
      <p>围绕用户、商家、服务、订单与配置的一体化运营后台。</p>
      <div class="admin-login__panel">
        <div>
          <strong>待处理重点</strong>
          <span>商家审核、服务审核、退款订单、低分评价</span>
        </div>
        <div>
          <strong>任务书关键模块</strong>
          <span>数据监控、财务报表、系统配置、公告轮播图</span>
        </div>
      </div>
    </div>

    <div class="admin-login__card">
      <div class="admin-login__card-header">
        <h2>管理员登录</h2>
        <p>默认演示账号：`admin` / `123456`</p>
      </div>
      <el-form :model="form" label-position="top" @submit.prevent="handleLogin">
        <el-form-item label="管理员账号">
          <el-input v-model="form.username" placeholder="请输入管理员账号" :prefix-icon="User" />
        </el-form-item>
        <el-form-item label="登录密码">
          <el-input v-model="form.password" type="password" show-password placeholder="请输入登录密码" :prefix-icon="Lock" />
        </el-form-item>
        <el-button type="primary" :loading="authStore.loading" class="admin-login__submit" @click="handleLogin">
          登录后台
        </el-button>
      </el-form>
    </div>
  </div>
</template>
