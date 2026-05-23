<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import * as icons from '@element-plus/icons-vue'
import { MERCHANT_MENU_ITEMS } from '@/constants/merchant'

const route = useRoute()
const router = useRouter()

const activePath = computed(() => {
  const match = MERCHANT_MENU_ITEMS.find((item) => route.path.startsWith(item.path))
  return match?.path || '/merchant/dashboard'
})
</script>

<template>
  <aside class="merchant-sidebar">
    <div class="merchant-sidebar__brand">
      <div class="merchant-sidebar__logo">YT</div>
      <div>
        <strong>小羊驼商家中心</strong>
        <p>Merchant Console</p>
      </div>
    </div>
    <el-menu :default-active="activePath" class="merchant-sidebar__menu" @select="(path) => router.push(path)">
      <el-menu-item v-for="item in MERCHANT_MENU_ITEMS" :key="item.path" :index="item.path">
        <el-icon><component :is="icons[item.icon]" /></el-icon>
        <span>{{ item.label }}</span>
      </el-menu-item>
    </el-menu>
  </aside>
</template>
