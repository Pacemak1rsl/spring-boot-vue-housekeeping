<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const menus = [
  { label: '首页', path: '/' },
  { label: '服务分类', path: '/category' },
  { label: '推荐服务', path: '/recommend' },
  { label: '我的订单', path: '/orders', auth: true },
  { label: '个人中心', path: '/user', auth: true },
]

const activePath = computed(() => route.path)

async function handleCommand(command) {
  if (command === 'logout') {
    await userStore.logout()
    ElMessage.success('已退出登录')
    router.push('/')
    return
  }
  router.push(command)
}
</script>

<template>
  <header class="app-header">
    <div class="page-container app-header__inner">
      <RouterLink to="/" class="app-header__brand">
        <span class="app-header__logo">羊</span>
        <span>小羊驼本地生活服务平台</span>
      </RouterLink>

      <nav class="app-header__nav">
        <RouterLink
          v-for="item in menus"
          :key="item.path"
          :to="item.path"
          class="app-header__link"
          :class="{ 'is-active': activePath === item.path }"
        >
          {{ item.label }}
        </RouterLink>
      </nav>

      <div class="app-header__actions">
        <template v-if="userStore.isAuthenticated">
          <el-dropdown @command="handleCommand">
            <button class="app-header__user" type="button">
              <img :src="userStore.profile?.avatar" alt="avatar">
              <span>{{ userStore.profile?.nickname || userStore.profile?.username }}</span>
            </button>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="/user">个人中心</el-dropdown-item>
                <el-dropdown-item command="/orders">我的订单</el-dropdown-item>
                <el-dropdown-item command="/coupon">优惠券</el-dropdown-item>
                <el-dropdown-item command="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
        <template v-else>
          <RouterLink to="/login" class="app-header__ghost">登录</RouterLink>
          <RouterLink to="/register" class="app-header__primary">注册</RouterLink>
        </template>
      </div>
    </div>
  </header>
</template>

<style scoped>
.app-header {
  position: sticky;
  top: 0;
  z-index: 30;
  backdrop-filter: blur(16px);
  background: rgba(246, 248, 251, 0.88);
  border-bottom: 1px solid rgba(234, 236, 239, 0.9);
}

.app-header__inner {
  min-height: 78px;
  display: grid;
  grid-template-columns: auto 1fr auto;
  align-items: center;
  gap: 24px;
}

.app-header__brand {
  display: inline-flex;
  align-items: center;
  gap: 12px;
  font-size: 20px;
  font-weight: 700;
}

.app-header__logo {
  width: 42px;
  height: 42px;
  border-radius: 14px;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #2f6bff, #69a3ff);
  color: #fff;
  box-shadow: 0 10px 20px rgba(47, 107, 255, 0.22);
}

.app-header__nav {
  display: flex;
  justify-content: center;
  gap: 24px;
}

.app-header__link {
  color: var(--color-text-secondary);
  font-weight: 600;
  transition: var(--transition-base);
}

.app-header__link:hover,
.app-header__link.is-active {
  color: var(--color-primary);
}

.app-header__actions {
  display: flex;
  align-items: center;
  gap: 12px;
}

.app-header__ghost,
.app-header__primary,
.app-header__user {
  min-height: 42px;
  padding: 0 18px;
  border-radius: 999px;
  display: inline-flex;
  align-items: center;
  gap: 10px;
  font-weight: 600;
}

.app-header__ghost {
  background: #fff;
  border: 1px solid var(--color-border);
}

.app-header__primary {
  background: var(--color-primary);
  color: #fff;
  box-shadow: 0 12px 24px rgba(47, 107, 255, 0.22);
}

.app-header__user {
  background: #fff;
  border: 1px solid var(--color-border);
}

.app-header__user img {
  width: 28px;
  height: 28px;
  border-radius: 999px;
  object-fit: cover;
}
</style>
