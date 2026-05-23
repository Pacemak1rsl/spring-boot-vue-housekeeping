<script setup>
import { watchEffect } from 'vue'
import { useRoute } from 'vue-router'
import AdminSidebar from './AdminSidebar.vue'
import AdminHeader from './AdminHeader.vue'
import { useAdminAppStore } from '@/stores/adminApp'

const route = useRoute()
const appStore = useAdminAppStore()

watchEffect(() => {
  appStore.setPageTitle(route.meta.title || '管理员后台')
})
</script>

<template>
  <div class="admin-layout">
    <AdminSidebar />
    <div class="admin-layout__main">
      <AdminHeader />
      <section class="admin-layout__content">
        <router-view />
      </section>
    </div>
  </div>
</template>
