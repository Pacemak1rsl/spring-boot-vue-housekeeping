<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import SectionTitle from '@/components/SectionTitle.vue'
import UserSidebar from '@/components/UserSidebar.vue'
import { useAddressStore } from '@/stores/address'

const addressStore = useAddressStore()
const dialogVisible = ref(false)
const form = reactive({
  id: null,
  tag: '家',
  contactName: '',
  contactPhone: '',
  province: '广东省',
  city: '广州市',
  district: '',
  detailAddress: '',
  fullAddress: '',
  lng: 0,
  lat: 0,
  isDefault: false,
})

onMounted(async () => {
  await addressStore.loadAddresses()
})

function openDialog(address = null) {
  Object.assign(form, address || {
    id: null,
    tag: '家',
    contactName: '',
    contactPhone: '',
    province: '广东省',
    city: '广州市',
    district: '',
    detailAddress: '',
    fullAddress: '',
    lng: 0,
    lat: 0,
    isDefault: false,
  })
  dialogVisible.value = true
}

async function submitAddress() {
  if (!form.contactName.trim()) {
    ElMessage.warning('请输入联系人')
    return
  }
  if (!/^1\d{10}$/.test(form.contactPhone)) {
    ElMessage.warning('请输入正确的联系电话')
    return
  }
  if (!form.fullAddress.trim()) {
    ElMessage.warning('请填写详细地址')
    return
  }
  try {
    await addressStore.save({ ...form })
    dialogVisible.value = false
    ElMessage.success('地址保存成功')
  } catch (error) {
    ElMessage.error(error.message || '地址保存失败，请稍后再试')
  }
}
</script>

<template>
  <div class="page-container account-layout">
    <UserSidebar />
    <section class="page-stack">
      <div class="panel-card">
        <SectionTitle title="地址管理" subtitle="支持新增、编辑和设为默认地址" />
        <el-button type="primary" @click="openDialog()">新增地址</el-button>
      </div>

      <div class="page-stack">
        <div v-for="item in addressStore.addresses" :key="item.id" class="panel-card address-card">
          <div>
            <div class="address-card__title">
              <strong>{{ item.tag }}</strong>
              <span>{{ item.contactName }}</span>
              <span>{{ item.contactPhone }}</span>
              <el-tag v-if="item.isDefault" type="primary" round>默认地址</el-tag>
            </div>
            <div class="text-muted">{{ item.fullAddress }}</div>
          </div>
          <div class="address-card__actions">
            <el-button text @click="openDialog(item)">编辑</el-button>
            <el-button text @click="addressStore.makeDefault(item.id)">设为默认</el-button>
            <el-button text @click="addressStore.remove(item.id)">删除</el-button>
          </div>
        </div>
      </div>
    </section>

    <el-dialog v-model="dialogVisible" title="地址信息" width="640px">
      <el-form label-position="top">
        <el-form-item label="地址标签">
          <el-input v-model="form.tag" />
        </el-form-item>
        <el-form-item label="联系人">
          <el-input v-model="form.contactName" />
        </el-form-item>
        <el-form-item label="联系电话">
          <el-input v-model="form.contactPhone" />
        </el-form-item>
        <el-form-item label="详细地址">
          <el-input v-model="form.fullAddress" placeholder="请输入详细地址" />
        </el-form-item>
        <el-form-item>
          <el-checkbox v-model="form.isDefault">设为默认地址</el-checkbox>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitAddress">保存地址</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.address-card {
  display: flex;
  justify-content: space-between;
  gap: 20px;
  align-items: center;
}

.address-card__title {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  align-items: center;
  margin-bottom: 10px;
}

.address-card__actions {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.address-card__picker {
  display: grid;
  grid-template-columns: 1fr auto;
  gap: 12px;
}
</style>
