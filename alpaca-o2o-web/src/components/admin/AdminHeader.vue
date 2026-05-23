<script setup>
import { Bell, SwitchButton } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
import { useAdminAppStore } from '@/stores/adminApp'
import { useAdminAuthStore } from '@/stores/adminAuth'

const router = useRouter()
const appStore = useAdminAppStore()
const authStore = useAdminAuthStore()

async function handleLogout() {
  await authStore.logout()
  router.push('/admin/login')
}
</script>

<template>
  <header class="admin-header">
    <div>
      <h1>{{ appStore.pageTitle }}</h1>
      <p>统一管理用户、商家、服务、订单与平台配置</p>
    </div>
    <div class="admin-header__actions">
      <el-badge :value="3" class="admin-header__badge">
        <el-button circle>
          <el-icon><Bell /></el-icon>
        </el-button>
      </el-badge>
      <div class="admin-header__profile">
        <el-avatar :src="authStore.adminInfo?.avatar" />
        <div>
          <strong>{{ authStore.adminInfo?.name || '管理员' }}</strong>
          <p>{{ authStore.adminInfo?.role || 'ADMIN' }}</p>
        </div>
      </div>
      <el-button @click="handleLogout">
        <el-icon><SwitchButton /></el-icon>
        退出登录
      </el-button>
    </div>
  </header>
</template>
