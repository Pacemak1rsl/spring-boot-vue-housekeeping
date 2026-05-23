<script setup>
import { onMounted, reactive, ref } from 'vue'
import FinanceCard from '@/components/admin/FinanceCard.vue'
import { getFinanceRecords, getFinanceSummary } from '@/api/adminFinance'
import { formatCurrency } from '@/utils/adminFormat'

const summary = ref(null)
const records = ref({ records: [], total: 0, page: 1, size: 10 })
const pagination = reactive({ page: 1, size: 10 })

onMounted(async () => {
  summary.value = await getFinanceSummary()
  records.value = await getFinanceRecords(pagination)
})

async function fetchRecords() {
  records.value = await getFinanceRecords(pagination)
}
</script>

<template>
  <div class="admin-page">
    <div class="admin-grid-4">
      <FinanceCard title="总交易额" :value="formatCurrency(summary?.totalTransaction)" description="订单总金额" />
      <FinanceCard title="今日交易额" :value="formatCurrency(summary?.todayRevenue)" description="今日支付成功订单" />
      <FinanceCard title="退款金额" :value="formatCurrency(summary?.refundAmount)" description="退款中与已退款汇总" />
      <FinanceCard title="平台服务费" :value="formatCurrency(summary?.platformFee)" description="按平台抽佣汇总" />
    </div>

    <div class="admin-panel">
      <div class="admin-panel__title">财务流水</div>
      <el-table :data="records.records" style="margin-top: 16px;">
        <el-table-column prop="orderNo" label="订单编号" min-width="170" />
        <el-table-column prop="userName" label="用户" min-width="100" />
        <el-table-column prop="merchantName" label="商家" min-width="140" />
        <el-table-column prop="payAmount" label="实付金额" min-width="100" />
        <el-table-column prop="payType" label="支付方式" min-width="100" />
        <el-table-column prop="payTime" label="支付时间" min-width="180" />
        <el-table-column prop="refundStatus" label="退款状态" min-width="110" />
      </el-table>
      <div class="admin-pagination">
        <el-pagination v-model:current-page="pagination.page" v-model:page-size="pagination.size" layout="total, prev, pager, next" :total="records.total" @current-change="fetchRecords" />
      </div>
    </div>
  </div>
</template>
