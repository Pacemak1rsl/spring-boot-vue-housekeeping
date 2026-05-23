import { createRouter, createWebHistory } from 'vue-router'
import { ADMIN_TOKEN_KEY, AUTH_TOKEN_KEY, MERCHANT_TOKEN_KEY } from '@/api/mock'

const routes = [
  { path: '/', name: 'home', component: () => import('@/views/Home.vue') },
  { path: '/login', name: 'login', component: () => import('@/views/Login.vue'), meta: { narrow: true } },
  { path: '/register', name: 'register', component: () => import('@/views/Register.vue'), meta: { narrow: true } },
  { path: '/category', name: 'category', component: () => import('@/views/Category.vue') },
  { path: '/services', name: 'services', component: () => import('@/views/ServiceList.vue') },
  { path: '/service/:id', name: 'service-detail', component: () => import('@/views/ServiceDetail.vue') },
  { path: '/shop/:id', name: 'shop-detail', component: () => import('@/views/ShopDetail.vue') },
  { path: '/order/submit/:serviceId', name: 'order-submit', component: () => import('@/views/OrderSubmit.vue'), meta: { requiresAuth: true } },
  { path: '/pay/:orderId', name: 'pay', component: () => import('@/views/Pay.vue'), meta: { requiresAuth: true, narrow: true } },
  { path: '/orders', name: 'orders', component: () => import('@/views/UserOrders.vue'), meta: { requiresAuth: true } },
  { path: '/order/:orderId', name: 'order-detail', component: () => import('@/views/OrderDetail.vue'), meta: { requiresAuth: true } },
  { path: '/order/track/:orderId', name: 'order-track', component: () => import('@/views/OrderTrack.vue'), meta: { requiresAuth: true } },
  { path: '/review/:orderId', name: 'review', component: () => import('@/views/Review.vue'), meta: { requiresAuth: true } },
  { path: '/user', name: 'user-center', component: () => import('@/views/UserCenter.vue'), meta: { requiresAuth: true } },
  { path: '/address', name: 'address', component: () => import('@/views/Address.vue'), meta: { requiresAuth: true } },
  { path: '/coupon', name: 'coupon', component: () => import('@/views/Coupon.vue'), meta: { requiresAuth: true } },
  { path: '/reviews', name: 'my-reviews', component: () => import('@/views/MyReviews.vue'), meta: { requiresAuth: true } },
  { path: '/recommend', name: 'recommend', component: () => import('@/views/Recommend.vue') },
  { path: '/chat/:shopId', name: 'chat', component: () => import('@/views/Chat.vue'), meta: { requiresAuth: true, showFooter: false } },

  {
    path: '/merchant/login',
    name: 'merchant-login',
    component: () => import('@/views/merchant/MerchantLogin.vue'),
    meta: { merchantPublic: true, hideSiteChrome: true },
  },
  {
    path: '/merchant/apply',
    name: 'merchant-apply',
    component: () => import('@/views/merchant/MerchantApply.vue'),
    meta: { merchantPublic: true, hideSiteChrome: true },
  },
  {
    path: '/merchant',
    component: () => import('@/components/merchant/MerchantLayout.vue'),
    meta: { requiresMerchant: true, hideSiteChrome: true },
    children: [
      { path: '', redirect: '/merchant/dashboard' },
      { path: 'dashboard', name: 'merchant-dashboard', component: () => import('@/views/merchant/MerchantDashboard.vue'), meta: { title: '\u6570\u636e\u6982\u89c8' } },
      { path: 'shop', name: 'merchant-shop', component: () => import('@/views/merchant/MerchantShop.vue'), meta: { title: '\u5e97\u94fa\u7ba1\u7406' } },
      { path: 'services', name: 'merchant-services', component: () => import('@/views/merchant/MerchantServices.vue'), meta: { title: '\u670d\u52a1\u7ba1\u7406' } },
      { path: 'service/create', name: 'merchant-service-create', component: () => import('@/views/merchant/MerchantServiceEdit.vue'), meta: { title: '\u53d1\u5e03\u670d\u52a1' } },
      { path: 'service/edit/:id', name: 'merchant-service-edit', component: () => import('@/views/merchant/MerchantServiceEdit.vue'), meta: { title: '\u7f16\u8f91\u670d\u52a1' } },
      { path: 'orders', name: 'merchant-orders', component: () => import('@/views/merchant/MerchantOrders.vue'), meta: { title: '\u8ba2\u5355\u5904\u7406' } },
      { path: 'order/:id', name: 'merchant-order-detail', component: () => import('@/views/merchant/MerchantOrderDetail.vue'), meta: { title: '\u8ba2\u5355\u8be6\u60c5' } },
      { path: 'coupons', name: 'merchant-coupons', component: () => import('@/views/merchant/MerchantCoupons.vue'), meta: { title: '\u4f18\u60e0\u5238\u7ba1\u7406' } },
      { path: 'reviews', name: 'merchant-reviews', component: () => import('@/views/merchant/MerchantReviews.vue'), meta: { title: '\u8bc4\u4ef7\u7ba1\u7406' } },
      { path: 'chat', name: 'merchant-chat', component: () => import('@/views/merchant/MerchantChat.vue'), meta: { title: '\u5728\u7ebf\u54a8\u8be2' } },
      { path: 'statistics', name: 'merchant-statistics', component: () => import('@/views/merchant/MerchantStatistics.vue'), meta: { title: '\u6570\u636e\u7edf\u8ba1' } },
      { path: 'account', name: 'merchant-account', component: () => import('@/views/merchant/MerchantAccount.vue'), meta: { title: '\u8d26\u53f7\u8bbe\u7f6e' } },
    ],
  },

  { path: '/admin/login', name: 'admin-login', component: () => import('@/views/admin/AdminLogin.vue'), meta: { adminPublic: true, hideSiteChrome: true } },
  {
    path: '/admin',
    component: () => import('@/components/admin/AdminLayout.vue'),
    meta: { requiresAdmin: true, hideSiteChrome: true },
    children: [
      { path: '', redirect: '/admin/dashboard' },
      { path: 'dashboard', name: 'admin-dashboard', component: () => import('@/views/admin/AdminDashboard.vue'), meta: { title: '\u6570\u636e\u6982\u89c8' } },
      { path: 'users', name: 'admin-users', component: () => import('@/views/admin/AdminUsers.vue'), meta: { title: '\u7528\u6237\u7ba1\u7406' } },
      { path: 'merchant-audit', name: 'admin-merchant-audit', component: () => import('@/views/admin/AdminMerchantAudit.vue'), meta: { title: '\u5546\u5bb6\u5165\u9a7b\u5ba1\u6838' } },
      { path: 'merchants', name: 'admin-merchants', component: () => import('@/views/admin/AdminMerchants.vue'), meta: { title: '\u5546\u5bb6\u7ba1\u7406' } },
      { path: 'categories', name: 'admin-categories', component: () => import('@/views/admin/AdminCategories.vue'), meta: { title: '\u670d\u52a1\u5206\u7c7b\u7ba1\u7406' } },
      { path: 'service-audit', name: 'admin-service-audit', component: () => import('@/views/admin/AdminServiceAudit.vue'), meta: { title: '\u670d\u52a1\u5ba1\u6838' } },
      { path: 'services', name: 'admin-services', component: () => import('@/views/admin/AdminServices.vue'), meta: { title: '\u670d\u52a1\u7ba1\u7406' } },
      { path: 'orders', name: 'admin-orders', component: () => import('@/views/admin/AdminOrders.vue'), meta: { title: '\u8ba2\u5355\u7ba1\u7406' } },
      { path: 'order/:id', name: 'admin-order-detail', component: () => import('@/views/admin/AdminOrderDetail.vue'), meta: { title: '\u8ba2\u5355\u8be6\u60c5' } },
      { path: 'reviews', name: 'admin-reviews', component: () => import('@/views/admin/AdminReviews.vue'), meta: { title: '\u8bc4\u4ef7\u53cd\u9988\u7ba1\u7406' } },
      { path: 'coupons', name: 'admin-coupons', component: () => import('@/views/admin/AdminCoupons.vue'), meta: { title: '\u4f18\u60e0\u5238\u7ba1\u7406' } },
      { path: 'finance', name: 'admin-finance', component: () => import('@/views/admin/AdminFinance.vue'), meta: { title: '\u8d22\u52a1\u62a5\u8868' } },
      { path: 'notices', name: 'admin-notices', component: () => import('@/views/admin/AdminNotices.vue'), meta: { title: '\u5e73\u53f0\u516c\u544a\u7ba1\u7406' } },
      { path: 'banners', redirect: '/admin/dashboard' },
      { path: 'accounts', name: 'admin-accounts', component: () => import('@/views/admin/AdminAccounts.vue'), meta: { title: '\u7ba1\u7406\u5458\u8d26\u53f7\u7ba1\u7406' } },
    ],
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  },
})

router.beforeEach((to) => {
  const userToken = typeof window !== 'undefined' ? window.localStorage.getItem(AUTH_TOKEN_KEY) : ''
  const adminToken = typeof window !== 'undefined' ? window.localStorage.getItem(ADMIN_TOKEN_KEY) : ''
  const merchantToken = typeof window !== 'undefined' ? window.localStorage.getItem(MERCHANT_TOKEN_KEY) : ''

  if (to.path.startsWith('/admin')) {
    if (adminToken && to.path === '/admin/login') {
      return { path: '/admin/dashboard' }
    }
    if (to.meta.requiresAdmin && !adminToken) {
      return {
        path: '/admin/login',
        query: { redirect: to.fullPath },
      }
    }
    return true
  }

  if (to.path.startsWith('/merchant')) {
    if (merchantToken && to.path === '/merchant/login') {
      return { path: '/merchant/dashboard' }
    }
    if (to.meta.requiresMerchant && !merchantToken) {
      return {
        path: '/merchant/login',
        query: { redirect: to.fullPath },
      }
    }
    return true
  }

  if (userToken && ['/login', '/register'].includes(to.path)) {
    return { path: '/' }
  }

  if (to.meta.requiresAuth && !userToken) {
    return {
      path: '/login',
      query: { redirect: to.fullPath },
    }
  }

  return true
})

export default router
