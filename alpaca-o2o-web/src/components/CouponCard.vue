<script setup>
import { computed } from 'vue'

const props = defineProps({
  coupon: {
    type: Object,
    required: true,
  },
  actionText: {
    type: String,
    default: '立即领取',
  },
  clickable: {
    type: Boolean,
    default: true,
  },
})

const emit = defineEmits(['action'])

const displayAmount = computed(() => {
  const val = Number(props.coupon.amount) || 0
  return Number.isInteger(val) ? val : val
})

const displayThreshold = computed(() => {
  const val = Number(props.coupon.threshold) || 0
  if (val <= 0) return ''
  return Number.isInteger(val) ? `满${val}可用` : `满${val}可用`
})

function handleClick() {
  emit('action', props.coupon)
}
</script>

<template>
  <div class="coupon-card">
    <div class="coupon-card__ribbon" />
    <div class="coupon-card__left">
      <div class="coupon-card__price">
        <span class="coupon-card__symbol">¥</span>
        <span class="coupon-card__amount">{{ displayAmount }}</span>
      </div>
    </div>
    <div class="coupon-card__right">
      <div class="coupon-card__title">{{ coupon.title }}</div>
      <div class="coupon-card__meta">
        <span v-if="displayThreshold" class="coupon-card__tag">{{ displayThreshold }}</span>
      </div>
      <div class="coupon-card__date">{{ coupon.validStart }} ~ {{ coupon.validEnd }}</div>
    </div>
    <button v-if="clickable" class="coupon-card__btn" type="button" @click="handleClick">
      {{ actionText }}
    </button>
  </div>
</template>

<style scoped>
.coupon-card {
  position: relative;
  display: flex;
  align-items: center;
  min-height: 110px;
  border-radius: 18px;
  background: #fff;
  overflow: hidden;
  box-shadow: 0 2px 14px rgba(0, 0, 0, 0.05);
  transition: transform 0.2s, box-shadow 0.2s;
}

.coupon-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 22px rgba(0, 0, 0, 0.1);
}

.coupon-card__ribbon {
  position: absolute;
  top: 0;
  left: 0;
  bottom: 0;
  width: 5px;
  background: linear-gradient(180deg, #ff5e3a, #ff9a56);
}

.coupon-card__left {
  width: 116px;
  min-width: 116px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 16px 0 16px 24px;
}

.coupon-card__price {
  display: flex;
  align-items: flex-start;
  color: #ff5e3a;
}

.coupon-card__symbol {
  font-size: 18px;
  font-weight: 700;
  margin-top: 5px;
}

.coupon-card__amount {
  font-size: 40px;
  line-height: 1;
  font-weight: 800;
  letter-spacing: -0.02em;
}

.coupon-card__right {
  flex: 1;
  min-width: 0;
  padding: 16px 14px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  gap: 7px;
}

.coupon-card__title {
  font-size: 15px;
  font-weight: 700;
  color: #1a1a2e;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.coupon-card__meta {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
}

.coupon-card__tag {
  display: inline-flex;
  align-items: center;
  height: 24px;
  padding: 0 10px;
  border-radius: 6px;
  font-size: 12px;
  font-weight: 600;
  background: #fef0ed;
  color: #e05531;
}

.coupon-card__tag--scope {
  background: #eef1ff;
  color: #4a6cf7;
}

.coupon-card__date {
  font-size: 12px;
  color: #9ca3af;
  white-space: nowrap;
}

.coupon-card__btn {
  min-width: 68px;
  margin-right: 18px;
  padding: 9px 16px;
  border: 2px solid #ff5e3a;
  border-radius: 999px;
  background: #fff;
  color: #ff5e3a;
  font-size: 13px;
  font-weight: 700;
  cursor: pointer;
  white-space: nowrap;
  transition: all 0.2s;
}

.coupon-card__btn:hover {
  background: #ff5e3a;
  color: #fff;
}
</style>
