<script setup>
import { computed, onMounted } from 'vue'
import { RouterView, useRoute } from 'vue-router'
import AppHeader from '@/components/AppHeader.vue'
import AppFooter from '@/components/AppFooter.vue'
import { useUserStore } from '@/stores/user'
import { useAdminAuthStore } from '@/stores/adminAuth'
import { useMerchantAuthStore } from '@/stores/merchantAuth'

const route = useRoute()
const userStore = useUserStore()
const adminAuthStore = useAdminAuthStore()
const merchantAuthStore = useMerchantAuthStore()

const isConsoleRoute = computed(() => route.path.startsWith('/admin') || route.path.startsWith('/merchant'))

const pageClass = computed(() => [
  'app-page-shell',
  route.meta.narrow ? 'app-page-shell--narrow' : '',
  route.meta.flush ? 'app-page-shell--flush' : '',
])

const showFooter = computed(() => !isConsoleRoute.value && route.meta.showFooter !== false)

onMounted(() => {
  userStore.bootstrap()
  adminAuthStore.bootstrap()
  merchantAuthStore.bootstrap()
})
</script>

<template>
  <RouterView v-if="isConsoleRoute" />
  <div v-else class="app-root">
    <AppHeader />
    <main :class="pageClass">
      <RouterView />
    </main>
    <AppFooter v-if="showFooter" />
  </div>
</template>
