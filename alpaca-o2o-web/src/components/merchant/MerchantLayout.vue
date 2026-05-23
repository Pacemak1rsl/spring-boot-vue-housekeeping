<script setup>
import { onMounted } from 'vue'
import MerchantSidebar from './MerchantSidebar.vue'
import MerchantHeader from './MerchantHeader.vue'
import { useMerchantAuthStore } from '@/stores/merchantAuth'
import { useMerchantShopStore } from '@/stores/merchantShop'

const authStore = useMerchantAuthStore()
const shopStore = useMerchantShopStore()

onMounted(async () => {
  if (!authStore.merchantInfo) {
    await authStore.fetchInfo().catch(() => null)
  }
  if (!shopStore.shopInfo) {
    await shopStore.fetchShopInfo().catch(() => null)
  }
})
</script>

<template>
  <div class="merchant-layout">
    <MerchantSidebar />
    <div class="merchant-layout__main">
      <MerchantHeader />
      <section class="merchant-layout__content">
        <router-view />
      </section>
    </div>
  </div>
</template>
