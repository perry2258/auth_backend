<template>
  <div class="user-management">
    <div class="page-container">
      <div class="page-header">
        <h1 class="page-title">用户管理</h1>
        <p class="page-description">管理系统用户信息、角色分配等</p>
      </div>
      
      <div class="page-content">
        <!-- 搜索和操作栏 -->
        <div class="toolbar">
          <div class="search-form">
            <el-form :model="searchForm" inline>
              <el-form-item label="用户名">
                <el-input
                  v-model="searchForm.username"
                  placeholder="请输入用户名"
                  clearable
                  style="width: 180px"
                />
              </el-form-item>
              <el-form-item label="邮箱">
                <el-input
                  v-model="searchForm.email"
                  placeholder="请输入邮箱"
                  clearable
                  style="width: 180px"
                />
              </el-form-item>
              <el-form-item label="状态">
                <el-select
                  v-model="searchForm.status"
                  placeholder="请选择状态"
                  clearable
                  style="width: 120px"
                >
                  <el-option label="启用" :value="1" />
                  <el-option label="禁用" :value="0" />
                </el-select>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="handleSearch">
                  <el-icon><Search /></el-icon>
                  搜索
                </el-button>
                <el-button @click="handleReset">
                  <el-icon><Refresh /></el-icon>
                  重置
                </el-button>
              </el-form-item>
            </el-form>
          </div>
          
          <div class="action-buttons">
            <el-button
              v-if="userStore.hasPermission('user:create')"
              type="primary"
              @click="handleCreate"
            >
              <el-icon><Plus /></el-icon>
              新增用户
            </el-button>
            <el-button @click="handleRefresh">
              <el-icon><Refresh /></el-icon>
              刷新
            </el-button>
          </div>
        </div>
        
        <!-- 用户表格 -->
        <div class="table-container">
          <el-table
            v-loading="loading"
            :data="userList"
            class="custom-table"
            stripe
            border
          >
            <el-table-column prop="username" label="用户名" width="120" />
            <el-table-column prop="realName" label="真实姓名" width="120" />
            <el-table-column prop="email" label="邮箱" width="200" />
            <el-table-column prop="phone" label="手机号" width="130" />
            <el-table-column label="状态" width="80">
              <template #default="{ row }">
                <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">
                  {{ row.status === 1 ? '启用' : '禁用' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="角色" width="200">
              <template #default="{ row }">
                <el-tag
                  v-for="role in row.roles"
                  :key="role.id"
                  type="primary"
                  size="small"
                  style="margin-right: 5px"
                >
                  {{ role.roleName }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="lastLoginTime" label="最后登录" width="150">
              <template #default="{ row }">
                {{ formatDate(row.lastLoginTime) }}
              </template>
            </el-table-column>
            <el-table-column prop="createdTime" label="创建时间" width="150">
              <template #default="{ row }">
                {{ formatDate(row.createdTime) }}
              </template>
            </el-table-column>
            <el-table-column label="操作" width="220" fixed="right">
              <template #default="{ row }">
                <div class="btn-group">
                  <el-button
                    v-if="userStore.hasPermission('user:update')"
                    type="primary"
                    size="small"
                    @click="handleEdit(row)"
                  >
                    编辑
                  </el-button>
                  <el-button
                    v-if="userStore.hasPermission('user:update-status')"
                    :type="row.status === 1 ? 'warning' : 'success'"
                    size="small"
                    @click="handleToggleStatus(row)"
                  >
                    {{ row.status === 1 ? '禁用' : '启用' }}
                  </el-button>
                  <el-button
                    v-if="userStore.hasPermission('user:reset-password')"
                    type="info"
                    size="small"
                    @click="handleResetPassword(row)"
                  >
                    重置密码
                  </el-button>
                  <el-button
                    v-if="userStore.hasPermission('user:delete')"
                    type="danger"
                    size="small"
                    @click="handleDelete(row)"
                  >
                    删除
                  </el-button>
                </div>
              </template>
            </el-table-column>
          </el-table>
          
          <!-- 分页 -->
          <div class="pagination-container">
            <el-pagination
              v-model:current-page="pagination.current"
              v-model:page-size="pagination.size"
              :total="pagination.total"
              :page-sizes="[10, 20, 50, 100]"
              layout="total, sizes, prev, pager, next, jumper"
              @size-change="handleSizeChange"
              @current-change="handleCurrentChange"
            />
          </div>
        </div>
      </div>
    </div>
    
    <!-- 用户表单对话框 -->
    <UserForm
      v-model:visible="formVisible"
      :user-data="currentUser"
      @success="handleFormSuccess"
    />
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useUserStore } from '@/stores/user'
import { userApi } from '@/api'
import { ElMessage, ElMessageBox } from 'element-plus'
import UserForm from './components/UserForm.vue'

const userStore = useUserStore()

// 搜索表单
const searchForm = reactive({
  username: '',
  email: '',
  status: null
})

// 表格数据
const userList = ref([])
const loading = ref(false)

// 分页数据
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 表单对话框
const formVisible = ref(false)
const currentUser = ref(null)

// 格式化日期
const formatDate = (dateStr) => {
  if (!dateStr) return '-'
  return new Date(dateStr).toLocaleString('zh-CN')
}

// 加载用户列表
const loadUsers = async () => {
  loading.value = true
  try {
    const params = {
      pageNum: pagination.current,
      pageSize: pagination.size,
      ...searchForm
    }
    
    const response = await userApi.getUsers(params)
    if (response.code === 200) {
      userList.value = response.data.records || []
      pagination.total = response.data.total || 0
    } else {
      ElMessage.error(response.message || '查询失败')
    }
  } catch (error) {
    console.error('加载用户列表失败:', error)
    ElMessage.error('加载用户列表失败')
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
  pagination.current = 1
  loadUsers()
}

// 重置搜索
const handleReset = () => {
  Object.keys(searchForm).forEach(key => {
    searchForm[key] = key === 'status' ? null : ''
  })
  pagination.current = 1
  loadUsers()
}

// 刷新
const handleRefresh = () => {
  loadUsers()
}

// 新增用户
const handleCreate = () => {
  currentUser.value = null
  formVisible.value = true
}

// 编辑用户
const handleEdit = (user) => {
  currentUser.value = { ...user }
  formVisible.value = true
}

// 切换用户状态
const handleToggleStatus = async (user) => {
  const newStatus = user.status === 1 ? 0 : 1
  const action = newStatus === 1 ? '启用' : '禁用'
  
  try {
    await ElMessageBox.confirm(`确定要${action}用户"${user.username}"吗？`, '提示', {
      type: 'warning'
    })
    
    const response = await userApi.updateUserStatus(user.id, newStatus)
    if (response.code === 200) {
      ElMessage.success(`${action}成功`)
      loadUsers()
    } else {
      ElMessage.error(response.message || `${action}失败`)
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error(`${action}用户失败:`, error)
      ElMessage.error(`${action}用户失败`)
    }
  }
}

// 重置密码
const handleResetPassword = async (user) => {
  try {
    await ElMessageBox.confirm(
      `确定要重置用户"${user.username}"的密码吗？密码将重置为默认密码。`,
      '重置密码',
      { type: 'warning' }
    )
    
    const response = await userApi.resetPassword(user.id)
    if (response.code === 200) {
      ElMessage.success('密码重置成功，默认密码为：123456')
    } else {
      ElMessage.error(response.message || '重置密码失败')
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('重置密码失败:', error)
      ElMessage.error('重置密码失败')
    }
  }
}

// 删除用户
const handleDelete = async (user) => {
  try {
    await ElMessageBox.confirm(`确定要删除用户"${user.username}"吗？此操作不可恢复。`, '删除用户', {
      type: 'error'
    })
    
    const response = await userApi.deleteUser(user.id)
    if (response.code === 200) {
      ElMessage.success('删除成功')
      loadUsers()
    } else {
      ElMessage.error(response.message || '删除失败')
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除用户失败:', error)
      ElMessage.error('删除用户失败')
    }
  }
}

// 分页大小改变
const handleSizeChange = (size) => {
  pagination.size = size
  pagination.current = 1
  loadUsers()
}

// 当前页改变
const handleCurrentChange = (current) => {
  pagination.current = current
  loadUsers()
}

// 表单成功回调
const handleFormSuccess = () => {
  formVisible.value = false
  loadUsers()
}

onMounted(() => {
  loadUsers()
})
</script>

<style lang="scss" scoped>
.user-management {
  .toolbar {
    display: flex;
    justify-content: space-between;
    align-items: flex-start;
    margin-bottom: 20px;
    padding: 20px;
    background: white;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    
    .search-form {
      flex: 1;
    }
    
    .action-buttons {
      display: flex;
      gap: 10px;
    }
  }
  
  .table-container {
    background: white;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    overflow: hidden;
    
    :deep(.el-table) {
      .el-table__header th {
        background-color: #fafafa;
        font-weight: 600;
        color: #303133;
      }
      
      .el-table__row:hover {
        background-color: #f5f7fa;
      }
    }
    
    .pagination-container {
      padding: 20px;
      text-align: right;
      border-top: 1px solid #ebeef5;
    }
  }
  
  .btn-group {
    display: flex;
    gap: 5px;
    flex-wrap: wrap;
  }
}

@media (max-width: 768px) {
  .user-management {
    .toolbar {
      flex-direction: column;
      gap: 15px;
      
      .search-form {
        width: 100%;
        
        :deep(.el-form--inline .el-form-item) {
          display: block;
          margin-right: 0;
          margin-bottom: 15px;
        }
      }
      
      .action-buttons {
        width: 100%;
        justify-content: center;
      }
    }
    
    .table-container {
      :deep(.el-table) {
        font-size: 12px;
      }
      
      .btn-group {
        flex-direction: column;
        gap: 2px;
        
        .el-button {
          width: 100%;
          font-size: 12px;
          padding: 4px 8px;
        }
      }
    }
  }
}
</style>