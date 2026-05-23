<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import PriceText from '@/components/PriceText.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import ServiceOptionForm from '@/components/ServiceOptionForm.vue'
import { useAddressStore } from '@/stores/address'
import { useCouponStore } from '@/stores/coupon'
import { useOrderStore } from '@/stores/order'
import { useServiceStore } from '@/stores/service'

const route = useRoute()
const router = useRouter()
const serviceStore = useServiceStore()
const addressStore = useAddressStore()
const couponStore = useCouponStore()
const orderStore = useOrderStore()

const customLocation = ref(null)
const serviceAddressInput = ref('')
const form = reactive({
  addressId: null,
  contactName: '',
  contactPhone: '',
  appointmentDate: '',
  appointmentTimeRange: '',
  remark: '',
  userCouponId: null,
  serviceOptions: {},
})

const currentService = computed(() => serviceStore.currentService)
const selectedCoupon = computed(() => couponStore.availableCoupons.find((item) => item.id === form.userCouponId) || null)
const summary = computed(() => {
  const amount = Number(currentService.value?.price || 0)
  const discount = Number(selectedCoupon.value?.amount || 0)
  return { amount, discount, payAmount: amount - discount }
})

onMounted(async () => {
  await serviceStore.loadServiceDetail(route.params.serviceId)
  await addressStore.loadAddresses()
  const defaultAddress = addressStore.addresses.find((item) => item.isDefault) || addressStore.addresses[0]
  if (defaultAddress) {
    serviceAddressInput.value = defaultAddress.fullAddress || ''
    form.contactName = defaultAddress.contactName
    form.contactPhone = defaultAddress.contactPhone
    customLocation.value = {
      fullAddress: defaultAddress.fullAddress,
      lng: defaultAddress.lng,
      lat: defaultAddress.lat,
    }
  }
  if (currentService.value) {
    await couponStore.loadAvailable(currentService.value.id, currentService.value.price)
  }
})

async function submitOrder() {
  if (!currentService.value) return
  const serviceAddress = serviceAddressInput.value?.trim() || customLocation.value?.fullAddress
  if (!serviceAddress) {
    ElMessage.warning('请输入服务地址')
    return
  }
  if (!form.contactName.trim()) {
    ElMessage.warning('请输入联系人')
    return
  }
  if (!/^1\d{10}$/.test(form.contactPhone)) {
    ElMessage.warning('请输入正确的联系电话')
    return
  }
  if (!form.appointmentDate) {
    ElMessage.warning('请选择预约日期')
    return
  }
  if (!form.appointmentTimeRange) {
    ElMessage.warning('请选择预约时间段')
    return
  }
  try {
    const order = await orderStore.submitOrder({
      serviceId: currentService.value.id,
      customLocation: customLocation.value,
      serviceAddress,
      contactName: form.contactName,
      contactPhone: form.contactPhone,
      appointmentDate: form.appointmentDate,
      appointmentTimeRange: form.appointmentTimeRange,
      remark: form.remark,
      userCouponId: form.userCouponId,
      serviceOptions: form.serviceOptions,
    })
    ElMessage.success('订单已创建，请完成支付')
    router.push(`/pay/${order.id}`)
  } catch (error) {
    ElMessage.error(error.message || '订单提交失败，请稍后再试')
  }
}
</script>

<template>
  <div class="page-container split-layout-wide" v-if="currentService">
    <section class="page-stack">
      <div class="panel-card">
        <SectionTitle title="确认服务信息" subtitle="统一下单页，根据服务类型动态渲染预约字段" />
        <div class="order-submit__service">
          <img :src="currentService.coverImage" :alt="currentService.serviceName">
          <div>
            <div class="order-submit__service-name">{{ currentService.serviceName }}</div>
            <div class="text-muted">{{ currentService.description }}</div>
            <div class="inline-meta">
              <span>{{ currentService.shop.shopName }}</span>
              <span>服务时长 {{ currentService.duration }}</span>
            </div>
          </div>
        </div>
      </div>

      <div class="panel-card">
        <SectionTitle title="预约信息" subtitle="基础字段所有服务通用，动态字段由服务类型决定" />
        <el-form label-position="top">
          <el-form-item label="服务地址">
            <el-input
              v-model="serviceAddressInput"
              placeholder="请输入服务地址"
              clearable
            />
          </el-form-item>
          <el-form-item label="联系人">
            <el-input v-model="form.contactName" />
          </el-form-item>
          <el-form-item label="联系电话">
            <el-input v-model="form.contactPhone" />
          </el-form-item>
          <el-form-item label="预约日期">
            <el-date-picker v-model="form.appointmentDate" type="date" value-format="YYYY-MM-DD" placeholder="请选择日期" />
          </el-form-item>
          <el-form-item label="预约时间段">
            <el-select v-model="form.appointmentTimeRange" placeholder="请选择时段">
              <el-option label="09:00 - 11:00" value="09:00 - 11:00" />
              <el-option label="11:00 - 13:00" value="11:00 - 13:00" />
              <el-option label="14:00 - 16:00" value="14:00 - 16:00" />
              <el-option label="16:00 - 18:00" value="16:00 - 18:00" />
              <el-option label="18:00 - 20:00" value="18:00 - 20:00" />
            </el-select>
          </el-form-item>

          <ServiceOptionForm v-model="form.serviceOptions" :category-type="currentService.categoryType" />

          <el-form-item label="备注说明">
            <el-input v-model="form.remark" type="textarea" :rows="4" placeholder="补充上门说明、注意事项或个性化需求" />
          </el-form-item>
          <el-form-item label="优惠券">
            <el-select v-model="form.userCouponId" clearable placeholder="请选择可用优惠券">
              <el-option v-for="item in couponStore.availableCoupons" :key="item.id" :label="item.displayLabel" :value="item.id" />
            </el-select>
          </el-form-item>
        </el-form>
      </div>
    </section>

    <aside class="panel-card sticky-card">
      <SectionTitle title="订单摘要" subtitle="统一展示服务金额、优惠金额与应付金额" />
      <div class="page-stack">
        <div class="inline-meta"><span>服务金额</span><strong>¥{{ summary.amount }}</strong></div>
        <div class="inline-meta"><span>优惠金额</span><strong>- ¥{{ summary.discount }}</strong></div>
        <div class="inline-meta"><span>应付金额</span><PriceText :price="summary.payAmount" size="lg" /></div>
        <el-button type="primary" size="large" @click="submitOrder">提交订单</el-button>
      </div>
    </aside>
  </div>
</template>

<style scoped>
.order-submit__service {
  display: grid;
  grid-template-columns: 170px minmax(0, 1fr);
  gap: 18px;
}

.order-submit__service img {
  width: 100%;
  aspect-ratio: 4 / 3;
  border-radius: 18px;
  object-fit: cover;
}

.order-submit__service-name {
  font-size: 22px;
  font-weight: 700;
  margin-bottom: 10px;
}

.order-submit__address {
  display: grid;
  grid-template-columns: minmax(0, 2.5fr) auto;
  gap: 12px;
  margin-bottom: 10px;
}

.order-submit__address :deep(.el-input__inner) {
  min-width: 420px;
}
</style>
