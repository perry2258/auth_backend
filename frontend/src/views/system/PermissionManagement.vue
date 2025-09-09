<template>
  <div class="permission-management">
    <el-card class="page-card">
      <template #header>
        <div class="card-header">
          <span>权限管理</span>
          <el-button type="primary" @click="handleAdd">添加权限</el-button>
        </div>
      </template>
      
      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="name" label="权限名称"></el-table-column>
          <el-table-column prop="code" label="权限编码"></el-table-column>
          <el-table-column prop="type" label="权限类型"></el-table-column>
          <el-table-column prop="description" label="描述"></el-table-column>
          <el-table-column prop="status" label="状态">
            <template #default="scope">
              <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
                {{ scope.row.status === 1 ? '启用' : '禁用' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间"></el-table-column>
          <el-table-column label="操作" width="200">
            <template #default="scope">
              <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
              <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

const tableData = ref([])
const loading = ref(false)

const fetchData = async () => {
  loading.value = true
  try {
    // 模拟数据
    await new Promise(resolve => setTimeout(resolve, 1000))
    tableData.value = [
      {
        id: 1,
        name: '用户查看',
        code: 'user:read',
        type: '数据权限',
        description: '查看用户列表',
        status: 1,
        createTime: '2023-01-01 10:00:00'
      },
      {
        id: 2,
        name: '用户创建',
        code: 'user:create',
        type: '操作权限',
        description: '创建新用户',
        status: 1,
        createTime: '2023-01-01 10:00:00'
      },
      {
        id: 3,
        name: '角色管理',
        code: 'role:manage',
        type: '功能权限',
        description: '管理系统角色',
        status: 1,
        createTime: '2023-01-01 10:00:00'
      }
    ]
  } catch (error) {
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  ElMessage.info('添加功能正在开发中')
}

const handleEdit = (row) => {
  ElMessage.info('编辑功能正在开发中')
}

const handleDelete = (row) => {
  ElMessage.info('删除功能正在开发中')
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.permission-management {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.table-container {
  margin-top: 20px;
}
</style>