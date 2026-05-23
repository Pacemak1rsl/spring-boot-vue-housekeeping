<script setup>
import { reactive } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import SectionTitle from '@/components/SectionTitle.vue'
import { useReviewStore } from '@/stores/review'

const route = useRoute()
const router = useRouter()
const reviewStore = useReviewStore()

const form = reactive({
  score: 5,
  attitudeScore: 5,
  qualityScore: 5,
  punctualScore: 5,
  content: '',
  anonymous: false,
})

async function submitReview() {
  if (!form.content.trim()) {
    ElMessage.warning('请填写文字评价后再提交')
    return
  }
  try {
    await reviewStore.submit(route.params.orderId, form)
    ElMessage.success('评价提交成功')
    router.push('/reviews')
  } catch (error) {
    ElMessage.error(error.message || '评价提交失败，请稍后再试')
  }
}
</script>

<template>
  <div class="page-container">
    <div class="panel-card">
      <SectionTitle title="服务评价" subtitle="提交后订单状态将由待评价变为已评价" />
      <el-form label-position="top">
        <el-form-item label="总体评分">
          <el-rate v-model="form.score" />
        </el-form-item>
        <el-form-item label="服务态度评分">
          <el-rate v-model="form.attitudeScore" />
        </el-form-item>
        <el-form-item label="服务质量评分">
          <el-rate v-model="form.qualityScore" />
        </el-form-item>
        <el-form-item label="上门准时评分">
          <el-rate v-model="form.punctualScore" />
        </el-form-item>
        <el-form-item label="文字评价">
          <el-input v-model="form.content" type="textarea" :rows="5" placeholder="请输入你的真实体验，评价将同步展示到服务详情和商家详情中" />
        </el-form-item>
        <el-form-item>
          <el-checkbox v-model="form.anonymous">匿名评价</el-checkbox>
        </el-form-item>
        <el-button type="primary" size="large" @click="submitReview">提交评价</el-button>
      </el-form>
    </div>
  </div>
</template>
