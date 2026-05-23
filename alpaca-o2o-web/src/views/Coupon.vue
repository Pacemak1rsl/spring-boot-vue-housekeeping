<script setup>
import { onMounted, ref } from 'vue'
import UserSidebar from '@/components/UserSidebar.vue'
import CouponCard from '@/components/CouponCard.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import { useCouponStore } from '@/stores/coupon'

const couponStore = useCouponStore()
const activeTab = ref('all')

async function loadData() {
  await couponStore.loadCoupons(activeTab.value)
}

onMounted(loadData)
</script>

<template>
  <div class="page-container account-layout">
    <UserSidebar />
    <section class="panel-card">
      <SectionTitle title="优惠券" subtitle="支持可用、已使用、已过期三种状态查看" />
      <el-tabs v-model="activeTab" @tab-change="loadData">
        <el-tab-pane label="全部" name="all" />
        <el-tab-pane label="可用优惠券" name="unused" />
        <el-tab-pane label="已使用" name="used" />
        <el-tab-pane label="已过期" name="expired" />
      </el-tabs>
      <div class="page-stack">
        <CouponCard v-for="item in couponStore.coupons" :key="item.id" :coupon="item" action-text="去使用" :clickable="false" />
      </div>
    </section>
  </div>
</template>
