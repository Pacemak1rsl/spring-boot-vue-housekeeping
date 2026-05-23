<script setup>
import { Bell, SwitchButton } from '@element-plus/icons-vue'
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useMerchantAuthStore } from '@/stores/merchantAuth'
import { useMerchantShopStore } from '@/stores/merchantShop'
import { formatShopStatus } from '@/utils/merchantFormat'

const route = useRoute()
const router = useRouter()
const authStore = useMerchantAuthStore()
const shopStore = useMerchantShopStore()

const pageTitle = computed(() => route.meta.title || '商家中心')

async function handleLogout() {
  await authStore.logout()
  router.push('/merchant/login')
}
</script>

<template>
  <header class="merchant-header">
    <div>
      <h1>{{ pageTitle }}</h1>
      <p>管理店铺服务、订单处理与营销增长</p>
    </div>
    <div class="merchant-header__actions">
      <div class="merchant-metric">{{ shopStore.shopInfo?.shopName || authStore.merchantInfo?.name || '商家店铺' }}</div>
      <div class="merchant-metric merchant-metric--soft">{{ formatShopStatus(shopStore.shopInfo?.status) }}</div>
      <el-badge :value="2">
        <el-button circle>
          <el-icon><Bell /></el-icon>
        </el-button>
      </el-badge>
      <div class="merchant-header__profile">
        <el-avatar :src="authStore.merchantInfo?.avatar" />
        <div>
          <strong>{{ authStore.merchantInfo?.contactName || '商家账号' }}</strong>
          <p>{{ authStore.merchantInfo?.account || '--' }}</p>
        </div>
      </div>
      <el-button @click="handleLogout">
        <el-icon><SwitchButton /></el-icon>
        退出登录
      </el-button>
    </div>
  </header>
</template>
