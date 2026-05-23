<script setup>
import { onMounted } from 'vue'
import SectionTitle from '@/components/SectionTitle.vue'
import UserSidebar from '@/components/UserSidebar.vue'
import OrderStatusTag from '@/components/OrderStatusTag.vue'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()

onMounted(async () => {
  await userStore.loadDashboard()
})
</script>

<template>
  <div class="page-container account-layout" v-if="userStore.dashboard">
    <UserSidebar />
    <section class="page-stack user-center__content">
      <div class="panel-card user-center__profile-card">
        <SectionTitle title="个人中心" subtitle="查看用户画像、订单概览和快捷入口" />
        <div class="user-center__hero">
          <img :src="userStore.dashboard.profile.avatar" :alt="userStore.dashboard.profile.nickname">
          <div>
            <h1>{{ userStore.dashboard.profile.nickname }}</h1>
            <div class="inline-meta">
              <span>账号 {{ userStore.dashboard.profile.username }}</span>
              <span>手机号 {{ userStore.dashboard.profile.phone }}</span>
            </div>
          </div>
        </div>
      </div>

      <div class="section-grid-4">
        <div class="panel-card user-center__stat">
          <strong>{{ userStore.dashboard.stats.pendingPayment }}</strong>
          <span>待支付</span>
        </div>
        <div class="panel-card user-center__stat">
          <strong>{{ userStore.dashboard.stats.pendingAccept }}</strong>
          <span>待接单</span>
        </div>
        <div class="panel-card user-center__stat">
          <strong>{{ userStore.dashboard.stats.pendingReview }}</strong>
          <span>待评价</span>
        </div>
        <div class="panel-card user-center__stat">
          <strong>{{ userStore.dashboard.stats.couponCount }}</strong>
          <span>可用优惠券</span>
        </div>
      </div>

      <div class="panel-card">
        <SectionTitle title="最近订单" subtitle="支持从个人中心快速跳转到订单详情" />
        <div class="page-stack">
          <RouterLink v-for="item in userStore.dashboard.recentOrders" :key="item.id" :to="`/order/${item.id}`" class="user-center__order">
            <div>
              <div class="user-center__order-title">{{ item.serviceName }}</div>
              <div class="text-light">{{ item.orderNo }}</div>
            </div>
            <OrderStatusTag :status="item.status" />
          </RouterLink>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
.user-center__hero {
  display: flex;
  gap: 18px;
  align-items: center;
}

.user-center__content {
  min-width: 0;
}

.user-center__profile-card {
  overflow: hidden;
}

.user-center__hero img {
  width: 86px;
  height: 86px;
  border-radius: 24px;
  object-fit: cover;
}

.user-center__hero h1 {
  margin: 0 0 12px;
}

.user-center__stat {
  text-align: center;
  min-width: 0;
}

.user-center__stat strong {
  display: block;
  font-size: 32px;
  color: var(--color-primary);
  margin-bottom: 10px;
}

.user-center__order {
  display: flex;
  justify-content: space-between;
  gap: 16px;
  align-items: center;
  padding: 16px 18px;
  border-radius: 16px;
  background: #f8faff;
  transition: var(--transition-base);
}

.user-center__order:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-soft);
}

.user-center__order-title {
  font-weight: 700;
  margin-bottom: 8px;
}

@media (max-width: 1260px) {
  .user-center__content .section-grid-4 {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 768px) {
  .user-center__hero {
    flex-direction: column;
    align-items: flex-start;
  }

  .user-center__content .section-grid-4 {
    grid-template-columns: 1fr;
  }

  .user-center__order {
    flex-direction: column;
    align-items: flex-start;
  }
}
</style>
