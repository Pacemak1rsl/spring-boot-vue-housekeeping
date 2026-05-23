<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import * as icons from '@element-plus/icons-vue'
import { ADMIN_MENU_ITEMS } from '@/constants/admin'

const route = useRoute()
const router = useRouter()

const activePath = computed(() => {
  const match = ADMIN_MENU_ITEMS.find((item) => route.path.startsWith(item.path))
  return match?.path || '/admin/dashboard'
})
</script>

<template>
  <aside class="admin-sidebar">
    <div class="admin-sidebar__brand">
      <div class="admin-sidebar__logo">A</div>
      <div>
        <strong>小羊驼管理中心</strong>
        <p>Platform Control</p>
      </div>
    </div>

    <el-menu :default-active="activePath" class="admin-sidebar__menu" @select="(path) => router.push(path)">
      <el-menu-item v-for="item in ADMIN_MENU_ITEMS" :key="item.path" :index="item.path">
        <el-icon><component :is="icons[item.icon]" /></el-icon>
        <span>{{ item.label }}</span>
      </el-menu-item>
    </el-menu>
  </aside>
</template>
