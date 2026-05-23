<script setup>
import { reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import SmsCodeButton from '@/components/SmsCodeButton.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const activeTab = ref('password')

const passwordForm = reactive({ account: '13800000001', password: '123456' })
const smsForm = reactive({ phone: '13800000001', code: '123456' })

async function submitPassword() {
  if (!passwordForm.account.trim() || !passwordForm.password.trim()) {
    ElMessage.warning('请填写账号和密码')
    return
  }
  try {
    await userStore.loginWithPassword(passwordForm)
    ElMessage.success('登录成功')
    router.push(route.query.redirect || '/')
  } catch (error) {
    ElMessage.error(error.message || '登录失败，请检查账号信息')
  }
}

async function submitSms() {
  if (!/^1\d{10}$/.test(smsForm.phone)) {
    ElMessage.warning('请输入正确的手机号')
    return
  }
  if (!smsForm.code.trim()) {
    ElMessage.warning('请输入短信验证码')
    return
  }
  try {
    await userStore.loginWithSms(smsForm)
    ElMessage.success('登录成功')
    router.push(route.query.redirect || '/')
  } catch (error) {
    ElMessage.error(error.message || '登录失败，请检查验证码')
  }
}
</script>

<template>
  <div class="page-container login-page">
    <div class="login-page__banner">
      <h1>让家务与照护安排更轻松</h1>
      <p>一个账号即可浏览服务、预约下单、在线支付、跟踪订单与查看评价。</p>
      <div class="tag-list">
        <span class="tag-chip">验证码固定 123456</span>
        <span class="tag-chip">演示账号 alpaca / 123456</span>
      </div>
    </div>

    <div class="panel-card login-page__card">
      <SectionTitle title="欢迎登录" subtitle="登录后即可查看订单、地址和优惠券" />
      <el-tabs v-model="activeTab">
        <el-tab-pane label="账号密码登录" name="password">
          <el-form label-position="top">
            <el-form-item label="账号或手机号">
              <el-input v-model="passwordForm.account" placeholder="请输入账号或手机号" />
            </el-form-item>
            <el-form-item label="密码">
              <el-input v-model="passwordForm.password" type="password" show-password placeholder="请输入密码" />
            </el-form-item>
            <el-button type="primary" size="large" class="login-page__submit" @click="submitPassword">登录</el-button>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="短信验证码登录" name="sms">
          <el-form label-position="top">
            <el-form-item label="手机号">
              <el-input v-model="smsForm.phone" placeholder="请输入手机号" />
            </el-form-item>
            <el-form-item label="验证码">
              <div class="login-page__code">
                <el-input v-model="smsForm.code" placeholder="请输入短信验证码" />
                <SmsCodeButton :phone="smsForm.phone" />
              </div>
            </el-form-item>
            <el-button type="primary" size="large" class="login-page__submit" @click="submitSms">登录</el-button>
          </el-form>
        </el-tab-pane>
      </el-tabs>
      <div class="text-muted">
        还没有账号？
        <RouterLink to="/register" class="login-page__link">立即注册</RouterLink>
      </div>
    </div>
  </div>
</template>

<style scoped>
.login-page {
  display: grid;
  grid-template-columns: minmax(0, 0.95fr) minmax(380px, 0.9fr);
  gap: 28px;
  align-items: center;
}

.login-page__banner {
  min-height: 520px;
  padding: 40px;
  border-radius: 30px;
  background: linear-gradient(135deg, rgba(47, 107, 255, 0.95), rgba(117, 172, 255, 0.92));
  color: #fff;
  display: flex;
  flex-direction: column;
  justify-content: center;
  gap: 20px;
}

.login-page__banner h1 {
  margin: 0;
  font-size: 44px;
  line-height: 1.18;
}

.login-page__banner p {
  margin: 0;
  font-size: 18px;
  color: rgba(255, 255, 255, 0.84);
}

.login-page__card {
  padding: 28px;
}

.login-page__code {
  display: grid;
  grid-template-columns: 1fr auto;
  gap: 12px;
}

.login-page__submit {
  width: 100%;
}

.login-page__link {
  color: var(--color-primary);
  font-weight: 700;
}
</style>
