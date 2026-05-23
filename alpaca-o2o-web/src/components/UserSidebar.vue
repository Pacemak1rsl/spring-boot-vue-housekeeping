<template>
  <aside class="user-sidebar surface-card">
    <RouterLink to="/user" class="user-sidebar__item">个人中心</RouterLink>
    <RouterLink to="/orders" class="user-sidebar__item">我的订单</RouterLink>
    <RouterLink to="/address" class="user-sidebar__item">地址管理</RouterLink>
    <RouterLink to="/coupon" class="user-sidebar__item">优惠券</RouterLink>
    <RouterLink to="/reviews" class="user-sidebar__item">我的评价</RouterLink>
    <RouterLink to="/recommend" class="user-sidebar__item">智能推荐</RouterLink>
  </aside>
</template>

<style scoped>
.user-sidebar {
  padding: 18px;
  display: flex;
  flex-direction: column;
  gap: 8px;
  position: sticky;
  top: 108px;
}

.user-sidebar__item {
  min-height: 44px;
  padding: 0 14px;
  border-radius: 14px;
  display: flex;
  align-items: center;
  font-weight: 600;
  color: var(--color-text-secondary);
}

.user-sidebar__item.router-link-active {
  background: var(--color-primary-soft);
  color: var(--color-primary);
}

@media (max-width: 980px) {
  .user-sidebar {
    position: static;
  }
}
</style>
