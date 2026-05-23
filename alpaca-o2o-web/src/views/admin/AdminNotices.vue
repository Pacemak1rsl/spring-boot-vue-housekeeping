<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { createAdminNotice, deleteAdminNotice, disableAdminNotice, enableAdminNotice, getAdminNotices, updateAdminNotice } from '@/api/adminNotice'
import StatusTag from '@/components/admin/StatusTag.vue'

const loading = ref(false)
const dialogVisible = ref(false)
const editingId = ref(null)
const pageData = ref({ records: [], total: 0, page: 1, size: 10 })
const filters = reactive({ keyword: '', position: '', page: 1, size: 10 })
const form = reactive({ title: '', content: '', position: 'all', status: 'enabled' })

async function fetchData() {
  loading.value = true
  try {
    pageData.value = await getAdminNotices(filters)
  } finally {
    loading.value = false
  }
}

function openCreate() {
  editingId.value = null
  Object.assign(form, { title: '', content: '', position: 'all', status: 'enabled' })
  dialogVisible.value = true
}

function openEdit(row) {
  editingId.value = row.id
  Object.assign(form, row)
  dialogVisible.value = true
}

async function submitForm() {
  if (editingId.value) await updateAdminNotice(editingId.value, form)
  else await createAdminNotice(form)
  ElMessage.success('公告已保存')
  dialogVisible.value = false
  fetchData()
}

async function removeNotice(row) {
  await ElMessageBox.confirm('确认删除该公告吗？', '删除确认', { type: 'warning' })
  await deleteAdminNotice(row.id)
  ElMessage.success('公告已删除')
  fetchData()
}

async function toggleStatus(row) {
  const enable = row.status !== 'enabled'
  await ElMessageBox.confirm(
    enable ? '确认启用该公告吗？' : '确认停用该公告吗？',
    enable ? '启用确认' : '停用确认',
    { type: 'warning' },
  )
  if (enable) await enableAdminNotice(row.id)
  else await disableAdminNotice(row.id)
  ElMessage.success(enable ? '公告已启用' : '公告已停用')
  fetchData()
}

onMounted(fetchData)
</script>

<template>
  <div class="admin-page">
    <div class="admin-panel">
      <div class="admin-toolbar">
        <div class="admin-page__header">
          <div><h2>平台公告管理</h2><p>公告可投放到用户端、商家端或全部端口。</p></div>
        </div>
        <div class="admin-filter-bar">
          <el-input v-model="filters.keyword" placeholder="搜索公告标题" clearable @keyup.enter="fetchData" />
          <el-select v-model="filters.position" placeholder="发布位置" clearable>
            <el-option label="用户端" value="user" />
            <el-option label="商家端" value="merchant" />
            <el-option label="全部" value="all" />
          </el-select>
          <el-button @click="fetchData">查询</el-button>
          <el-button type="primary" @click="openCreate">新建公告</el-button>
        </div>
      </div>

      <el-table :data="pageData.records" v-loading="loading">
        <el-table-column prop="title" label="公告标题" min-width="180" />
        <el-table-column prop="position" label="发布位置" min-width="100" />
        <el-table-column prop="content" label="公告内容" min-width="280" show-overflow-tooltip />
        <el-table-column label="状态" min-width="100">
          <template #default="{ row }"><StatusTag :status="row.status" :text="row.status" /></template>
        </el-table-column>
        <el-table-column prop="publishTime" label="发布时间" min-width="180" />
        <el-table-column label="操作" min-width="180" fixed="right">
          <template #default="{ row }">
            <div class="admin-table-actions">
              <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
              <el-button link :type="row.status === 'enabled' ? 'warning' : 'success'" @click="toggleStatus(row)">
                {{ row.status === 'enabled' ? '停用' : '启用' }}
              </el-button>
              <el-button link type="danger" @click="removeNotice(row)">删除</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <div class="admin-pagination">
        <el-pagination v-model:current-page="filters.page" v-model:page-size="filters.size" layout="total, prev, pager, next" :total="pageData.total" @current-change="fetchData" />
      </div>
    </div>

    <el-dialog v-model="dialogVisible" :title="editingId ? '编辑公告' : '新建公告'" width="680px">
      <el-form label-position="top">
        <el-form-item label="公告标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="公告内容"><el-input v-model="form.content" type="textarea" :rows="4" /></el-form-item>
        <el-form-item label="发布位置">
          <el-select v-model="form.position">
            <el-option label="用户端" value="user" />
            <el-option label="商家端" value="merchant" />
            <el-option label="全部" value="all" />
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
