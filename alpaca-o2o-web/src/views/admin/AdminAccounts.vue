<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { createAdminAccount, disableAdminAccount, enableAdminAccount, getAdminAccounts, updateAdminAccount } from '@/api/adminLog'
import StatusTag from '@/components/admin/StatusTag.vue'

const loading = ref(false)
const dialogVisible = ref(false)
const editingId = ref(null)
const list = ref([])
const form = reactive({
  username: '',
  password: '',
  nickname: '',
  phone: '',
  role: '管理员',
})

async function fetchData() {
  loading.value = true
  try {
    list.value = await getAdminAccounts()
  } finally {
    loading.value = false
  }
}

function resetForm() {
  editingId.value = null
  Object.assign(form, { username: '', password: '', nickname: '', phone: '', role: '管理员' })
}

function openCreate() {
  resetForm()
  dialogVisible.value = true
}

function openEdit(row) {
  editingId.value = row.id
  Object.assign(form, {
    username: row.username,
    password: '',
    nickname: row.nickname || row.name || '',
    phone: row.phone || '',
    role: row.role || '管理员',
  })
  dialogVisible.value = true
}

async function submitForm() {
  if (!form.username.trim()) {
    ElMessage.warning('请输入账号')
    return
  }
  if (!editingId.value && !form.password) {
    ElMessage.warning('请输入密码')
    return
  }
  const payload = { ...form }
  if (editingId.value && !payload.password) {
    delete payload.password
  }
  if (editingId.value) {
    await updateAdminAccount(editingId.value, payload)
    ElMessage.success('管理员已更新')
  } else {
    await createAdminAccount(payload)
    ElMessage.success('管理员已创建')
  }
  dialogVisible.value = false
  fetchData()
}

async function toggleStatus(row) {
  const enable = row.status !== 'enabled'
  await ElMessageBox.confirm(
    enable ? `确认启用账号"${row.username}"吗？` : `确认停用账号"${row.username}"吗？`,
    enable ? '启用确认' : '停用确认',
    { type: 'warning' },
  )
  if (enable) await enableAdminAccount(row.id)
  else await disableAdminAccount(row.id)
  ElMessage.success(enable ? '账号已启用' : '账号已停用')
  fetchData()
}

onMounted(fetchData)
</script>

<template>
  <div class="admin-page">
    <div class="admin-panel">
      <div class="admin-toolbar">
        <div class="admin-page__header">
          <div><h2>管理员账号管理</h2><p>管理后台管理员账号、角色与状态。</p></div>
        </div>
        <div class="admin-filter-bar">
          <el-button @click="fetchData">刷新</el-button>
          <el-button type="primary" @click="openCreate">新增管理员</el-button>
        </div>
      </div>

      <el-table :data="list" v-loading="loading">
        <el-table-column prop="username" label="账号" min-width="120" />
        <el-table-column prop="name" label="姓名" min-width="140" />
        <el-table-column prop="role" label="角色" min-width="140" />
        <el-table-column prop="phone" label="手机号" min-width="140" />
        <el-table-column label="状态" min-width="100">
          <template #default="{ row }"><StatusTag :status="row.status" :text="row.statusText || row.status" /></template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" min-width="180" />
        <el-table-column label="操作" min-width="180" fixed="right">
          <template #default="{ row }">
            <div class="admin-table-actions">
              <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
              <el-button link :type="row.status === 'enabled' ? 'warning' : 'success'" @click="toggleStatus(row)">
                {{ row.status === 'enabled' ? '停用' : '启用' }}
              </el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <el-dialog v-model="dialogVisible" :title="editingId ? '编辑管理员' : '新增管理员'" width="520px">
      <el-form label-position="top">
        <el-form-item label="账号"><el-input v-model="form.username" placeholder="登录账号" /></el-form-item>
        <el-form-item :label="editingId ? '新密码（留空不修改）' : '密码'">
          <el-input v-model="form.password" type="password" show-password :placeholder="editingId ? '留空则不修改密码' : '请输入密码'" />
        </el-form-item>
        <el-form-item label="姓名"><el-input v-model="form.nickname" placeholder="管理员姓名" /></el-form-item>
        <el-form-item label="手机号"><el-input v-model="form.phone" placeholder="手机号码" /></el-form-item>
        <el-form-item label="角色">
          <el-select v-model="form.role">
            <el-option label="超级管理员" value="超级管理员" />
            <el-option label="管理员" value="管理员" />
            <el-option label="运营" value="运营" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>
