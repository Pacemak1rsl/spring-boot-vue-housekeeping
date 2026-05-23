<script setup>
import { onMounted } from 'vue'
import SectionTitle from '@/components/SectionTitle.vue'
import UserSidebar from '@/components/UserSidebar.vue'
import { useReviewStore } from '@/stores/review'

const reviewStore = useReviewStore()

onMounted(async () => {
  await reviewStore.loadMyReviews()
})
</script>

<template>
  <div class="page-container account-layout">
    <UserSidebar />
    <section class="panel-card my-reviews__panel">
      <SectionTitle title="我的评价" subtitle="评价提交后会同步显示到服务详情页和商家详情页" />
      <div class="my-reviews__list">
        <div v-for="item in reviewStore.myReviews" :key="item.id" class="surface-card my-reviews__item">
          <div class="my-reviews__head">
            <div>
              <strong>{{ item.serviceName }}</strong>
              <div class="text-light">{{ item.shopName }} · {{ item.createTime }}</div>
            </div>
            <span class="tag-chip">评分 {{ item.score }}</span>
          </div>
          <div class="inline-meta">
            <span>态度 {{ item.attitudeScore }}</span>
            <span>质量 {{ item.qualityScore }}</span>
            <span>准时 {{ item.punctualScore }}</span>
          </div>
          <p class="text-muted">{{ item.content }}</p>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
.my-reviews__panel {
  min-width: 0;
}

.my-reviews__list {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 20px;
}

.my-reviews__item {
  padding: 18px;
  min-width: 0;
}

.my-reviews__head {
  display: flex;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 10px;
  align-items: flex-start;
}

@media (max-width: 1260px) {
  .my-reviews__list {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .my-reviews__head {
    flex-direction: column;
    align-items: flex-start;
  }
}
</style>
