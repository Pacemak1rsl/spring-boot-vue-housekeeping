<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import {
  CircleCheckFilled,
  Clock,
  GoldMedal,
  PriceTag,
  Search,
  Select,
  Timer,
  WalletFilled,
} from '@element-plus/icons-vue'
import SectionTitle from '@/components/SectionTitle.vue'
import CategoryCard from '@/components/CategoryCard.vue'
import ServiceCard from '@/components/ServiceCard.vue'
import ShopCard from '@/components/ShopCard.vue'
import CouponCard from '@/components/CouponCard.vue'
import { useServiceStore } from '@/stores/service'
import { useCouponStore } from '@/stores/coupon'

const router = useRouter()
const serviceStore = useServiceStore()
const couponStore = useCouponStore()
const keyword = ref('')

const heroKeywords = ['深度保洁', '空调清洗', '同城搬家', '老人陪护']
const heroSceneTags = [
  { label: '专业认证', icon: Select },
  { label: '准时上门', icon: Timer },
  { label: '透明报价', icon: WalletFilled },
]
const heroStats = computed(() => {
  const stats = serviceStore.homeData?.platformStats
  if (!stats) {
    return [
      { label: '今日服务', value: '0', suffix: '单' },
      { label: '好评率', value: '0', suffix: '' },
      { label: '认证商家', value: '0', suffix: '' },
    ]
  }
  return [
    { label: '今日服务', value: String(stats.todayOrders || 0), suffix: '单' },
    { label: '好评率', value: (stats.goodRate || '0%').replace('%', ''), suffix: '%' },
    { label: '认证商家', value: (stats.certifiedMerchants || '0+').replace('+', ''), suffix: '+' },
  ]
})
const heroTrustItems = [
  { label: '认证商家', icon: CircleCheckFilled },
  { label: '价格透明', icon: PriceTag },
  { label: '准时上门', icon: Clock },
  { label: '售后保障', icon: GoldMedal },
]

const heroImage = '/images/home-hero.png'

onMounted(async () => {
  await serviceStore.loadHome()
})

function handleSearch() {
  const nextKeyword = keyword.value.trim()
  router.push({
    path: '/services',
    query: nextKeyword ? { keyword: nextKeyword } : {},
  })
}

async function handleClaim(coupon) {
  try {
    await couponStore.receive(coupon.id)
    ElMessage.success('优惠券已领取到你的账户')
  } catch (error) {
    ElMessage.warning(error.message || '请先登录后领取优惠券')
  }
}
</script>

<template>
  <div class="page-container page-stack">
    <section class="hero-card home-hero">
      <div class="home-hero__orb home-hero__orb--left" aria-hidden="true"></div>
      <div class="home-hero__orb home-hero__orb--right" aria-hidden="true"></div>
      <div class="home-hero__grid" aria-hidden="true"></div>

      <div class="home-hero__content">
        <div class="home-hero__copy">
          <div class="home-hero__eyebrow">本地生活 · 上门到家 · 在线预约</div>
          <h1>小羊驼本地生活服务平台</h1>
          <p>覆盖保洁、清洗、维修、搬家与陪护服务，在线预约更方便，订单进度清晰可追踪。</p>

          <form class="home-hero__search" @submit.prevent="handleSearch">
            <div class="home-hero__search-input">
              <el-icon><Search /></el-icon>
              <input
                v-model="keyword"
                type="text"
                placeholder="搜索你需要的家政服务"
                aria-label="搜索你需要的家政服务"
                @keyup.enter="handleSearch"
              >
            </div>
            <button class="home-hero__search-button" type="submit">立即搜索</button>
          </form>

          <div class="home-hero__hotline">
            <span class="home-hero__hotline-label">热门服务：</span>
            <div class="home-hero__chips">
              <RouterLink
                v-for="item in heroKeywords"
                :key="item"
                :to="{ path: '/services', query: { keyword: item } }"
                class="home-hero__chip"
              >
                {{ item }}
              </RouterLink>
            </div>
          </div>

          <div class="home-hero__trust-list">
            <div v-for="item in heroTrustItems" :key="item.label" class="home-hero__trust-item">
              <el-icon class="home-hero__trust-icon"><component :is="item.icon" /></el-icon>
              <span>{{ item.label }}</span>
            </div>
          </div>
        </div>

        <div class="home-hero__visual">
          <div class="home-hero__media-frame">
            <div class="home-hero__image-card">
              <img :src="heroImage" alt="家政人员上门服务场景">

              <div class="home-hero__image-tags home-hero__image-tags--top">
                <div v-for="item in heroSceneTags.slice(0, 2)" :key="item.label" class="home-hero__image-tag">
                  <el-icon><component :is="item.icon" /></el-icon>
                  <span>{{ item.label }}</span>
                </div>
              </div>

              <div class="home-hero__image-tags home-hero__image-tags--bottom">
                <div class="home-hero__image-tag">
                  <el-icon><component :is="heroSceneTags[2].icon" /></el-icon>
                  <span>{{ heroSceneTags[2].label }}</span>
                </div>
              </div>
            </div>

            <div class="home-hero__stats">
              <div
                v-for="(item, index) in heroStats"
                :key="item.label"
                class="home-hero__stat-card"
                :class="`home-hero__stat-card--${index + 1}`"
              >
                <span class="home-hero__stat-label">{{ item.label }}</span>
                <strong class="home-hero__stat-value">
                  {{ item.value }}
                  <small>{{ item.suffix }}</small>
                </strong>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <section class="page-section">
      <SectionTitle title="服务分类" subtitle="快速进入常用家政服务" />
      <div class="section-grid-4">
        <CategoryCard v-for="item in serviceStore.homeData?.categories || []" :key="item.id" :category="item" />
      </div>
    </section>

    <section class="page-section">
      <SectionTitle title="热门服务" subtitle="高销量服务优先展示，适合新用户快速下单" />
      <div class="section-grid-4">
        <ServiceCard v-for="item in serviceStore.homeData?.hotServices || []" :key="item.id" :service="item" />
      </div>
    </section>

    <section class="page-section">
      <SectionTitle title="为你推荐" subtitle="结合评分、销量和平台推荐热度精选服务" />
      <div class="section-grid-4">
        <ServiceCard v-for="item in serviceStore.homeData?.recommendServices || []" :key="item.id" :service="item" />
      </div>
    </section>

    <section class="page-section">
      <SectionTitle title="优质商家" subtitle="查看主营服务、服务区域和营业状态" />
      <div class="section-grid-3">
        <ShopCard v-for="item in serviceStore.homeData?.shops || []" :key="item.id" :shop="item" />
      </div>
    </section>

    <section class="page-section">
      <SectionTitle title="限时优惠" subtitle="先领券再下单，订单页也能查看和使用" />
      <div class="section-grid-3">
        <CouponCard
          v-for="item in serviceStore.homeData?.coupons || []"
          :key="item.id"
          :coupon="item"
          @action="handleClaim"
        />
      </div>
    </section>

    <section class="page-section panel-card home-guarantee">
      <SectionTitle title="平台保障" subtitle="让每一次到家服务更省心、更透明" />
      <div class="section-grid-4">
        <div v-for="item in serviceStore.homeData?.guarantees || []" :key="item.title" class="home-guarantee__item">
          <div class="home-guarantee__icon">{{ item.title.slice(0, 2) }}</div>
          <div>
            <div class="home-guarantee__title">{{ item.title }}</div>
            <div class="text-muted">{{ item.desc }}</div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
.home-hero {
  position: relative;
  min-height: 524px;
  padding: 56px 64px;
  border-radius: 32px;
  background:
    linear-gradient(135deg, #2f6bff 0%, #4d8dff 55%, #74b4ff 100%);
  box-shadow: 0 18px 40px rgba(34, 84, 201, 0.14);
  isolation: isolate;
}

.home-hero__orb,
.home-hero__grid {
  position: absolute;
  pointer-events: none;
}

.home-hero__orb {
  width: 360px;
  height: 360px;
  border-radius: 999px;
  filter: blur(12px);
  opacity: 0.48;
}

.home-hero__orb--left {
  top: -120px;
  left: -110px;
  background: radial-gradient(circle, rgba(255, 255, 255, 0.28) 0%, rgba(255, 255, 255, 0) 72%);
}

.home-hero__orb--right {
  right: -140px;
  bottom: -150px;
  background: radial-gradient(circle, rgba(255, 210, 164, 0.3) 0%, rgba(255, 210, 164, 0) 72%);
}

.home-hero__grid {
  inset: 0;
  background:
    linear-gradient(rgba(255, 255, 255, 0.06) 1px, transparent 1px),
    linear-gradient(90deg, rgba(255, 255, 255, 0.06) 1px, transparent 1px);
  background-size: 112px 112px;
  mask-image: linear-gradient(180deg, rgba(0, 0, 0, 0.48), transparent 76%);
  opacity: 0.48;
}

.home-hero__content {
  position: relative;
  z-index: 1;
  display: grid;
  grid-template-columns: minmax(0, 52fr) minmax(0, 48fr);
  gap: 28px;
  align-items: center;
}

.home-hero__copy {
  display: flex;
  flex-direction: column;
  justify-content: center;
  gap: 22px;
  min-width: 0;
}

.home-hero__eyebrow {
  display: inline-flex;
  align-self: flex-start;
  min-height: 38px;
  padding: 0 18px;
  align-items: center;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.18);
  border: 1px solid rgba(255, 255, 255, 0.12);
  color: rgba(255, 255, 255, 0.96);
  font-size: 15px;
  font-weight: 600;
  letter-spacing: 0.01em;
}

.home-hero__copy h1 {
  margin: 0;
  max-width: 620px;
  font-size: 56px;
  font-weight: 800;
  line-height: 1.15;
  letter-spacing: -0.02em;
}

.home-hero__copy p {
  margin: 0;
  max-width: 620px;
  font-size: 18px;
  line-height: 1.8;
  color: rgba(255, 255, 255, 0.9);
  text-wrap: pretty;
}

.home-hero__search {
  display: flex;
  align-items: center;
  gap: 12px;
  width: min(100%, 620px);
}

.home-hero__search-input {
  flex: 1;
  height: 60px;
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 0 20px;
  border-radius: 18px;
  background: #fff;
  box-shadow: 0 16px 28px rgba(28, 52, 115, 0.14);
}

.home-hero__search-input .el-icon {
  font-size: 20px;
  color: #8da2d8;
}

.home-hero__search-input input {
  flex: 1;
  min-width: 0;
  height: 100%;
  padding: 0;
  border: none;
  outline: none;
  background: transparent;
  color: var(--color-text);
  font-size: 17px;
}

.home-hero__search-input input::placeholder {
  color: #9aa8cb;
}

.home-hero__search-button {
  height: 60px;
  padding: 0 28px;
  border: none;
  border-radius: 14px;
  background: linear-gradient(135deg, #ff8a00 0%, #ffb347 100%);
  color: #fff;
  font-size: 17px;
  font-weight: 700;
  cursor: pointer;
  box-shadow: 0 16px 26px rgba(255, 138, 0, 0.3);
  transition: transform 0.22s ease, box-shadow 0.22s ease, filter 0.22s ease;
}

.home-hero__search-button:hover {
  transform: translateY(-2px);
  box-shadow: 0 20px 30px rgba(255, 138, 0, 0.34);
  filter: saturate(1.05);
}

.home-hero__hotline {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px;
  width: min(100%, 620px);
}

.home-hero__hotline-label {
  color: rgba(255, 255, 255, 0.82);
  font-size: 15px;
  font-weight: 600;
}

.home-hero__chips {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.home-hero__chip {
  display: inline-flex;
  align-items: center;
  min-height: 34px;
  padding: 0 14px;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.18);
  border: 1px solid rgba(255, 255, 255, 0.1);
  color: #fff;
  font-size: 14px;
  font-weight: 600;
  transition: background-color 0.22s ease, color 0.22s ease, transform 0.22s ease;
}

.home-hero__chip:hover {
  background: rgba(255, 255, 255, 0.94);
  color: var(--color-primary);
  transform: translateY(-1px);
}

.home-hero__trust-list {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  max-width: 640px;
}

.home-hero__trust-item {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  min-height: 42px;
  padding: 0 14px;
  border-radius: 16px;
  background: rgba(255, 255, 255, 0.16);
  border: 1px solid rgba(255, 255, 255, 0.12);
  color: rgba(255, 255, 255, 0.95);
  font-size: 14px;
  font-weight: 600;
}

.home-hero__trust-icon {
  font-size: 16px;
}

.home-hero__visual {
  display: flex;
  justify-content: center;
  align-items: center;
}

.home-hero__media-frame {
  position: relative;
  width: 100%;
  max-width: 520px;
  padding-top: 16px;
  padding-bottom: 108px;
}

.home-hero__image-card {
  position: relative;
  aspect-ratio: 4 / 3;
  overflow: hidden;
  border-radius: 28px;
  box-shadow: 0 18px 38px rgba(28, 47, 97, 0.18);
}

.home-hero__image-card::after {
  content: "";
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, rgba(12, 22, 54, 0.05), rgba(12, 22, 54, 0.2));
}

.home-hero__image-card img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.home-hero__image-tags {
  position: absolute;
  z-index: 1;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.home-hero__image-tags--top {
  top: 18px;
  left: 18px;
}

.home-hero__image-tags--bottom {
  right: 18px;
  bottom: 18px;
}

.home-hero__image-tag {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  min-height: 36px;
  padding: 0 14px;
  border-radius: 999px;
  background: rgba(14, 30, 73, 0.34);
  border: 1px solid rgba(255, 255, 255, 0.18);
  color: #fff;
  backdrop-filter: blur(10px);
  font-size: 13px;
  font-weight: 600;
}

.home-hero__stats {
  position: absolute;
  left: 18px;
  right: 18px;
  bottom: 0;
  z-index: 2;
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 14px;
}

.home-hero__stat-card {
  min-width: 0;
  padding: 16px 18px;
  border-radius: 20px;
  background: rgba(255, 255, 255, 0.22);
  backdrop-filter: blur(14px);
  border: 1px solid rgba(255, 255, 255, 0.35);
  box-shadow: 0 18px 32px rgba(20, 38, 88, 0.14);
  color: #fff;
}

.home-hero__stat-label {
  display: block;
  margin-bottom: 8px;
  color: rgba(255, 255, 255, 0.82);
  font-size: 13px;
  font-weight: 600;
}

.home-hero__stat-value {
  display: flex;
  align-items: baseline;
  gap: 4px;
  font-size: 28px;
  font-weight: 800;
  line-height: 1;
}

.home-hero__stat-value small {
  font-size: 16px;
  font-weight: 700;
}

.home-guarantee__item {
  display: flex;
  gap: 14px;
  align-items: flex-start;
}

.home-guarantee__icon {
  width: 48px;
  height: 48px;
  border-radius: 16px;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  background: var(--color-primary-soft);
  color: var(--color-primary);
  font-weight: 800;
}

.home-guarantee__title {
  font-weight: 700;
  margin-bottom: 6px;
}

@media (max-width: 1180px) {
  .home-hero {
    padding: 48px 40px;
  }

  .home-hero__content {
    grid-template-columns: 1fr;
    gap: 32px;
  }

  .home-hero__copy h1 {
    font-size: 48px;
  }

  .home-hero__visual {
    justify-content: flex-start;
  }
}

@media (max-width: 820px) {
  .home-hero {
    min-height: auto;
    padding: 32px 24px;
  }

  .home-hero__copy {
    gap: 18px;
  }

  .home-hero__copy h1 {
    font-size: 38px;
  }

  .home-hero__copy p {
    font-size: 16px;
    line-height: 1.7;
  }

  .home-hero__search {
    flex-direction: column;
    align-items: stretch;
  }

  .home-hero__search-button {
    width: 100%;
  }

  .home-hero__media-frame {
    max-width: none;
    padding-top: 0;
    padding-bottom: 0;
  }

  .home-hero__stats {
    position: static;
    margin-top: 14px;
  }

  .home-hero__stat-card,
  .home-hero__stat-card--1,
  .home-hero__stat-card--2,
  .home-hero__stat-card--3 {
    transform: none;
  }
}

@media (max-width: 640px) {
  .home-hero {
    padding: 28px 18px;
  }

  .home-hero__copy h1 {
    font-size: 34px;
  }

  .home-hero__eyebrow {
    font-size: 14px;
  }

  .home-hero__search-input {
    height: 56px;
    padding: 0 16px;
  }

  .home-hero__search-button {
    height: 56px;
  }

  .home-hero__stats {
    grid-template-columns: 1fr;
  }

  .home-hero__image-tags {
    gap: 8px;
  }

  .home-hero__image-tag {
    min-height: 32px;
    padding: 0 12px;
    font-size: 12px;
  }
}
</style>
