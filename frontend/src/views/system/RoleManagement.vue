<template>
  <div class="role-management">
    <div class="page-container">
      <div class="page-header">
        <h1 class="page-title">角色管理</h1>
        <p class="page-description">管理系统角色及权限分配</p>
      </div>
      
      <div class="page-content">
        <!-- 搜索和操作栏 -->
        <div class="toolbar">
          <div class="search-form">
            <el-form :model="searchForm" inline>
              <el-form-item label="角色名称">
                <el-input
                  v-model="searchForm.roleName"
                  placeholder="请输入角色名称"
                  clearable
                  style="width: 180px"
                />
              </el-form-item>
              <el-form-item label="角色编码">
                <el-input
                  v-model="searchForm.roleCode"
                  placeholder="请输入角色编码"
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
              v-if="userStore.hasPermission('role:create')"
              type="primary"
              @click="handleCreate"
            >
              <el-icon><Plus /></el-icon>
              新增角色
            </el-button>
            <el-button @click="handleRefresh">
              <el-icon><Refresh /></el-icon>
              刷新
            </el-button>
          </div>
        </div>
        
        <!-- 角色表格 -->
        <div class="table-container">
          <el-table
            v-loading="loading"
            :data="roleList"
            class="custom-table"
            stripe
            border
          >
            <el-table-column prop="roleCode" label="角色编码" width="150" />
            <el-table-column prop="roleName" label="角色名称" width="150" />
            <el-table-column prop="description" label="描述" />
            <el-table-column label="状态" width="80">
              <template #default="{ row }">
                <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">
                  {{ row.status === 1 ? '启用' : '禁用' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="sortOrder" label="排序" width="80" />
            <el-table-column prop="createdTime" label="创建时间" width="150">
              <template #default="{ row }">
                {{ formatDate(row.createdTime) }}
              </template>
            </el-table-column>
            <el-table-column label="操作" width="200" fixed="right">
              <template #default="{ row }">
                <div class="btn-group">
                  <el-button
                    v-if="userStore.hasPermission('role:update')"
                    type="primary"
                    size="small"
                    @click="handleEdit(row)"
                  >
                    编辑
                  </el-button>
                  <el-button
                    v-if="userStore.hasPermission('role:permissions')"
                    type="success"
                    size="small"
                    @click="handlePermissions(row)"
                  >
                    权限
                  </el-button>
                  <el-button
                    v-if="userStore.hasPermission('role:delete')"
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
    
    <!-- 角色表单对话框 -->
    <RoleForm
      v-model:visible="formVisible"
      :role-data="currentRole"
      @success="handleFormSuccess"
    />
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useUserStore } from '@/stores/user'
import { roleApi } from '@/api'
import { ElMessage, ElMessageBox } from 'element-plus'
import RoleForm from './components/RoleForm.vue'

const userStore = useUserStore()

// 搜索表单
const searchForm = reactive({
  roleName: '',
  roleCode: '',
  status: null
})

// 表格数据
const roleList = ref([])
const loading = ref(false)

// 分页数据
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 表单对话框
const formVisible = ref(false)
const currentRole = ref(null)

// 格式化日期
const formatDate = (dateStr) => {
  if (!dateStr) return '-'
  return new Date(dateStr).toLocaleString('zh-CN')
}

// 加载角色列表
const loadRoles = async () => {
  loading.value = true
  try {
    const params = {
      pageNum: pagination.current,
      pageSize: pagination.size,
      ...searchForm
    }
    
    // 首先尝试调用真实API
    try {
      const response = await roleApi.getRoles(params)
      if (response.success) {
        roleList.value = response.data.records || []
        pagination.total = response.data.total || 0
        return
      }
    } catch (apiError) {
      console.warn('API调用失败，使用模拟数据:', apiError)
    }
    
    // 如果API调用失败，使用模拟数据
    await new Promise(resolve => setTimeout(resolve, 500)) // 模拟网络延迟
    
    const mockRoles = [
      {
        id: '1',
        roleCode: 'super_admin',
        roleName: '超级管理员',
        description: '系统超级管理员，拥有所有权限',
        status: 1,
        sortOrder: 1,
        createdTime: '2023-01-01T10:00:00.000Z'
      },
      {
        id: '2',
        roleCode: 'user_manager',
        roleName: '用户管理员',
        description: '负责用户管理相关功能',
        status: 1,
        sortOrder: 2,
        createdTime: '2023-01-02T10:00:00.000Z'
      },
      {
        id: '3',
        roleCode: 'role_manager',
        roleName: '角色管理员',
        description: '负责角色和权限管理',
        status: 1,
        sortOrder: 3,
        createdTime: '2023-01-03T10:00:00.000Z'
      },
      {
        id: '4',
        roleCode: 'ordinary_user',
        roleName: '普通用户',
        description: '系统普通用户角色',
        status: 1,
        sortOrder: 4,
        createdTime: '2023-01-04T10:00:00.000Z'
      }
    ]
    
    // 应用搜索过滤
    let filteredRoles = mockRoles
    if (searchForm.roleName) {
      filteredRoles = filteredRoles.filter(role => 
        role.roleName.toLowerCase().includes(searchForm.roleName.toLowerCase())
      )
    }
    if (searchForm.roleCode) {
      filteredRoles = filteredRoles.filter(role => 
        role.roleCode.toLowerCase().includes(searchForm.roleCode.toLowerCase())
      )
    }
    if (searchForm.status !== null) {
      filteredRoles = filteredRoles.filter(role => role.status === searchForm.status)
    }
    
    // 分页处理
    const startIndex = (pagination.current - 1) * pagination.size
    const endIndex = startIndex + pagination.size
    roleList.value = filteredRoles.slice(startIndex, endIndex)
    pagination.total = filteredRoles.length
    
  } catch (error) {
    console.error('加载角色列表失败:', error)
    ElMessage.error('加载角色列表失败')
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
  pagination.current = 1
  loadRoles()
}

// 重置搜索
const handleReset = () => {
  Object.keys(searchForm).forEach(key => {
    searchForm[key] = key === 'status' ? null : ''
  })
  pagination.current = 1
  loadRoles()
}

// 刷新
const handleRefresh = () => {
  loadRoles()
}

// 新增角色
const handleCreate = () => {
  currentRole.value = null
  formVisible.value = true
}

// 编辑角色
const handleEdit = (role) => {
  currentRole.value = { ...role }
  formVisible.value = true
}

// 权限配置
const handlePermissions = (role) => {
  // TODO: 打开权限配置对话框
  ElMessage.info('权限配置功能正在开发中')
}

// 删除角色
const handleDelete = async (role) => {
  try {
    await ElMessageBox.confirm(`确定要删除角色"${role.roleName}"吗？此操作不可恢复。`, '删除角色', {
      type: 'error'
    })
    
    await roleApi.deleteRole(role.id)
    ElMessage.success('删除成功')
    loadRoles()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除角色失败:', error)
      ElMessage.error('删除角色失败')
    }
  }
}

// 分页大小改变
const handleSizeChange = (size) => {
  pagination.size = size
  pagination.current = 1
  loadRoles()
}

// 当前页改变
const handleCurrentChange = (current) => {
  pagination.current = current
  loadRoles()
}

// 表单成功回调
const handleFormSuccess = () => {
  formVisible.value = false
  loadRoles()
}

onMounted(() => {
  loadRoles()
})
</script>

<style lang="scss" scoped>
.role-management {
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
  .role-management {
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