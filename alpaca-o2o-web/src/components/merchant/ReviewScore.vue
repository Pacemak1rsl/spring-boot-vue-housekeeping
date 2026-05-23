<script setup>
defineProps({
  score: { type: Number, default: 5 },
  detail: { type: Boolean, default: false },
  attitudeScore: { type: Number, default: 5 },
  qualityScore: { type: Number, default: 5 },
  punctualScore: { type: Number, default: 5 },
})
</script>

<template>
  <div class="review-score">
    <div class="review-score__main">
      <el-rate :model-value="score" disabled />
      <strong>{{ score.toFixed(1) }}</strong>
    </div>
    <div v-if="detail" class="review-score__detail">
      <span>服务态度 {{ attitudeScore.toFixed(1) }}</span>
      <span>服务质量 {{ qualityScore.toFixed(1) }}</span>
      <span>上门准时 {{ punctualScore.toFixed(1) }}</span>
    </div>
  </div>
</template>
