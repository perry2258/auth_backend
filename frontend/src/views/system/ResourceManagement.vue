<template>
  <div class="resource-management">
    <el-card class="page-card">
      <template #header>
        <div class="card-header">
          <span>资源管理</span>
          <el-button type="primary" @click="handleAdd">添加资源</el-button>
        </div>
      </template>
      
      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column prop="id" label="ID" width="80"></el-table-column>
          <el-table-column prop="name" label="资源名称"></el-table-column>
          <el-table-column prop="url" label="资源URL"></el-table-column>
          <el-table-column prop="method" label="请求方法">
            <template #default="scope">
              <el-tag :type="getMethodType(scope.row.method)">
                {{ scope.row.method }}
              </el-tag>
            </template>
          </el-table-column>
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

const getMethodType = (method) => {
  const types = {
    'GET': 'success',
    'POST': 'primary',
    'PUT': 'warning',
    'DELETE': 'danger'
  }
  return types[method] || 'info'
}

const fetchData = async () => {
  loading.value = true
  try {
    // 模拟数据
    await new Promise(resolve => setTimeout(resolve, 1000))
    tableData.value = [
      {
        id: 1,
        name: '用户列表',
        url: '/api/users',
        method: 'GET',
        description: '获取用户列表接口',
        status: 1,
        createTime: '2023-01-01 10:00:00'
      },
      {
        id: 2,
        name: '创建用户',
        url: '/api/users',
        method: 'POST',
        description: '创建用户接口',
        status: 1,
        createTime: '2023-01-01 10:00:00'
      },
      {
        id: 3,
        name: '更新用户',
        url: '/api/users/{id}',
        method: 'PUT',
        description: '更新用户信息接口',
        status: 1,
        createTime: '2023-01-01 10:00:00'
      },
      {
        id: 4,
        name: '删除用户',
        url: '/api/users/{id}',
        method: 'DELETE',
        description: '删除用户接口',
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
.resource-management {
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