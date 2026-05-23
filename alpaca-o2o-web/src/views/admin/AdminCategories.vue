<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import StatusTag from '@/components/admin/StatusTag.vue'
import { createCategory, deleteCategory, disableCategory, enableCategory, getAdminCategories, updateCategory } from '@/api/adminCategory'

const loading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const list = ref([])
const form = reactive({
  id: null,
  name: '',
  categoryType: '',
  icon: '',
  image: '',
  description: '',
  sort: 1,
})

function resetForm() {
  Object.assign(form, { id: null, name: '', categoryType: '', icon: '', image: '', description: '', sort: 1 })
}

async function fetchData() {
  loading.value = true
  try {
    list.value = await getAdminCategories()
  } finally {
    loading.value = false
  }
}

function openCreate() {
  isEdit.value = false
  resetForm()
  dialogVisible.value = true
}

function openEdit(row) {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}

async function submitForm() {
  if (isEdit.value) await updateCategory(form.id, form)
  else await createCategory(form)
  ElMessage.success(isEdit.value ? '分类已更新' : '分类已新增')
  dialogVisible.value = false
  fetchData()
}

async function toggleStatus(row, action) {
  await (action === 'enable' ? enableCategory(row.id) : disableCategory(row.id))
  ElMessage.success('操作成功')
  fetchData()
}

async function removeCategory(row) {
  await ElMessageBox.confirm('确认删除该分类吗？', '删除确认', { type: 'warning' })
  await deleteCategory(row.id)
  ElMessage.success('分类已删除')
  fetchData()
}

onMounted(fetchData)
</script>

<template>
  <div class="admin-page">
    <div class="admin-panel">
      <div class="admin-toolbar">
        <div class="admin-page__header">
          <div>
            <h2>服务分类管理</h2>
            <p>维护平台统一的 8 个核心服务分类，并同步给用户端和商家端。</p>
          </div>
        </div>
        <el-button type="primary" @click="openCreate">新增分类</el-button>
      </div>

      <el-table :data="list" v-loading="loading">
        <el-table-column prop="sort" label="排序" min-width="80" />
        <el-table-column prop="name" label="分类名称" min-width="120" />
        <el-table-column prop="categoryType" label="分类标识" min-width="150" />
        <el-table-column prop="icon" label="图标" min-width="80" />
        <el-table-column prop="description" label="简介" min-width="260" show-overflow-tooltip />
        <el-table-column label="状态" min-width="100">
          <template #default="{ row }">
            <StatusTag :status="row.status" :text="row.statusText" />
          </template>
        </el-table-column>
        <el-table-column label="操作" min-width="260" fixed="right">
          <template #default="{ row }">
            <div class="admin-table-actions">
              <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
              <el-button v-if="row.status === 'enabled'" link type="warning" @click="toggleStatus(row, 'disable')">禁用</el-button>
              <el-button v-else link type="success" @click="toggleStatus(row, 'enable')">启用</el-button>
              <el-button link type="danger" @click="removeCategory(row)">删除</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑分类' : '新增分类'" width="680px">
      <div class="admin-form-grid">
        <el-form label-position="top">
          <el-form-item label="分类名称"><el-input v-model="form.name" /></el-form-item>
          <el-form-item label="分类标识"><el-input v-model="form.categoryType" /></el-form-item>
          <el-form-item label="图标"><el-input v-model="form.icon" /></el-form-item>
          <el-form-item label="图片链接"><el-input v-model="form.image" /></el-form-item>
          <el-form-item label="排序号"><el-input-number v-model="form.sort" :min="1" /></el-form-item>
          <el-form-item label="简介"><el-input v-model="form.description" type="textarea" :rows="3" /></el-form-item>
        </el-form>
      </div>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>
