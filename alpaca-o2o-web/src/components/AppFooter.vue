<template>
  <footer class="app-footer">
    <div class="page-container app-footer__inner">
      <div>
        <div class="app-footer__brand">小羊驼本地生活服务平台</div>
        <p>覆盖浏览、下单、支付、订单、评价与咨询主流程的一站式本地生活服务平台。</p>
      </div>
      <div class="app-footer__meta">
        <span>平台保障</span>
        <span>隐私协议</span>
        <span>服务帮助</span>
      </div>
    </div>
  </footer>
</template>

<style scoped>
.app-footer {
  margin-top: 40px;
  background: #111827;
  color: rgba(255, 255, 255, 0.72);
}

.app-footer__inner {
  min-height: 132px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 24px;
}

.app-footer__brand {
  color: #fff;
  font-size: 18px;
  font-weight: 700;
  margin-bottom: 10px;
}

.app-footer__meta {
  display: flex;
  gap: 18px;
  flex-wrap: wrap;
}
</style>
