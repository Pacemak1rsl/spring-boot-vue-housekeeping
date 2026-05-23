<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import StatusTag from '@/components/admin/StatusTag.vue'
import { createAdminBanner, deleteAdminBanner, disableAdminBanner, enableAdminBanner, getAdminBanners, updateAdminBanner } from '@/api/adminBanner'

const loading = ref(false)
const dialogVisible = ref(false)
const editingId = ref(null)
const pageData = ref({ records: [], total: 0, page: 1, size: 10 })
const filters = reactive({ keyword: '', page: 1, size: 10 })
const form = reactive({ image: '', title: '', link: '', sort: 1, status: 'enabled' })

async function fetchData() {
  loading.value = true
  try {
    pageData.value = await getAdminBanners(filters)
  } finally {
    loading.value = false
  }
}

function openCreate() {
  editingId.value = null
  Object.assign(form, { image: '', title: '', link: '', sort: 1, status: 'enabled' })
  dialogVisible.value = true
}

function openEdit(row) {
  editingId.value = row.id
  Object.assign(form, row)
  dialogVisible.value = true
}

async function submitForm() {
  if (editingId.value) await updateAdminBanner(editingId.value, form)
  else await createAdminBanner(form)
  ElMessage.success('轮播图已保存')
  dialogVisible.value = false
  fetchData()
}

async function removeBanner(row) {
  await ElMessageBox.confirm('确认删除该轮播图吗？', '删除确认', { type: 'warning' })
  await deleteAdminBanner(row.id)
  ElMessage.success('轮播图已删除')
  fetchData()
}

async function toggleStatus(row) {
  const enable = row.status !== 'enabled'
  await ElMessageBox.confirm(
    enable ? '确认启用该轮播图吗？' : '确认停用该轮播图吗？',
    enable ? '启用确认' : '停用确认',
    { type: 'warning' },
  )
  if (enable) await enableAdminBanner(row.id)
  else await disableAdminBanner(row.id)
  ElMessage.success(enable ? '轮播图已启用' : '轮播图已停用')
  fetchData()
}

onMounted(fetchData)
</script>

<template>
  <div class="admin-page">
    <div class="admin-panel">
      <div class="admin-toolbar">
        <div class="admin-page__header">
          <div><h2>首页轮播图管理</h2><p>用于用户端首页展示，支持标题、链接与排序维护。</p></div>
        </div>
        <div class="admin-filter-bar">
          <el-input v-model="filters.keyword" placeholder="搜索轮播标题" clearable @keyup.enter="fetchData" />
          <el-button @click="fetchData">查询</el-button>
          <el-button type="primary" @click="openCreate">新增轮播图</el-button>
        </div>
      </div>

      <el-table :data="pageData.records" v-loading="loading">
        <el-table-column label="图片" min-width="140">
          <template #default="{ row }"><img :src="row.image" class="admin-cover" alt="banner" /></template>
        </el-table-column>
        <el-table-column prop="title" label="标题" min-width="180" />
        <el-table-column prop="link" label="跳转链接" min-width="180" />
        <el-table-column prop="sort" label="排序" min-width="80" />
        <el-table-column label="状态" min-width="100">
          <template #default="{ row }"><StatusTag :status="row.status" :text="row.status" /></template>
        </el-table-column>
        <el-table-column label="操作" min-width="180" fixed="right">
          <template #default="{ row }">
            <div class="admin-table-actions">
              <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
              <el-button link :type="row.status === 'enabled' ? 'warning' : 'success'" @click="toggleStatus(row)">
                {{ row.status === 'enabled' ? '停用' : '启用' }}
              </el-button>
              <el-button link type="danger" @click="removeBanner(row)">删除</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <div class="admin-pagination">
        <el-pagination v-model:current-page="filters.page" v-model:page-size="filters.size" layout="total, prev, pager, next" :total="pageData.total" @current-change="fetchData" />
      </div>
    </div>

    <el-dialog v-model="dialogVisible" :title="editingId ? '编辑轮播图' : '新增轮播图'" width="680px">
      <el-form label-position="top">
        <el-form-item label="图片链接"><el-input v-model="form.image" /></el-form-item>
        <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="跳转链接"><el-input v-model="form.link" /></el-form-item>
        <el-form-item label="排序"><el-input-number v-model="form.sort" :min="1" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>
