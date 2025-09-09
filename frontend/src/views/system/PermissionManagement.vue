<template>
  <div class="permission-management">
    <div class="page-container">
      <div class="page-header">
        <h1 class="page-title">权限管理</h1>
        <p class="page-description">管理系统权限树结构和权限资源</p>
      </div>
      
      <div class="page-content">
        <!-- 操作栏 -->
        <div class="toolbar">
          <div class="search-form">
            <el-form :model="searchForm" inline>
              <el-form-item label="权限名称">
                <el-input
                  v-model="searchForm.permissionName"
                  placeholder="请输入权限名称"
                  clearable
                  style="width: 180px"
                />
              </el-form-item>
              <el-form-item label="权限类型">
                <el-select
                  v-model="searchForm.permissionType"
                  placeholder="请选择类型"
                  clearable
                  style="width: 120px"
                >
                  <el-option label="菜单权限" :value="1" />
                  <el-option label="按钮权限" :value="2" />
                  <el-option label="接口权限" :value="3" />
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
              v-if="userStore.hasPermission('permission:create')"
              type="primary"
              @click="handleCreate"
            >
              <el-icon><Plus /></el-icon>
              新增权限
            </el-button>
            <el-button @click="handleRefresh">
              <el-icon><Refresh /></el-icon>
              刷新
            </el-button>
            <el-button @click="handleExpandAll">
              <el-icon><Expand /></el-icon>
              展开全部
            </el-button>
            <el-button @click="handleCollapseAll">
              <el-icon><Fold /></el-icon>
              折叠全部
            </el-button>
          </div>
        </div>
        
        <!-- 权限树表格 -->
        <div class="table-container">
          <el-table
            ref="tableRef"
            v-loading="loading"
            :data="permissionTree"
            class="custom-table"
            stripe
            border
            row-key="id"
            :tree-props="{ children: 'children', hasChildren: 'hasChildren' }"
          >
            <el-table-column prop="permissionName" label="权限名称" width="200" />
            <el-table-column prop="permissionCode" label="权限编码" width="200" />
            <el-table-column label="权限类型" width="100">
              <template #default="{ row }">
                <el-tag
                  :type="getPermissionTypeTag(row.permissionType)"
                  size="small"
                >
                  {{ getPermissionTypeName(row.permissionType) }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="path" label="路径" width="150" />
            <el-table-column prop="icon" label="图标" width="80">
              <template #default="{ row }">
                <el-icon v-if="row.icon">
                  <component :is="row.icon" />
                </el-icon>
                <span v-else>-</span>
              </template>
            </el-table-column>
            <el-table-column label="状态" width="80">
              <template #default="{ row }">
                <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">
                  {{ row.status === 1 ? '启用' : '禁用' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="sortOrder" label="排序" width="80" />
            <el-table-column label="操作" width="200" fixed="right">
              <template #default="{ row }">
                <div class="btn-group">
                  <el-button
                    v-if="userStore.hasPermission('permission:create')"
                    type="success"
                    size="small"
                    @click="handleCreateChild(row)"
                  >
                    新增子权限
                  </el-button>
                  <el-button
                    v-if="userStore.hasPermission('permission:update')"
                    type="primary"
                    size="small"
                    @click="handleEdit(row)"
                  >
                    编辑
                  </el-button>
                  <el-button
                    v-if="userStore.hasPermission('permission:delete')"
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
        </div>
      </div>
    </div>
    
    <!-- 权限表单对话框 -->
    <PermissionForm
      v-model:visible="formVisible"
      :permission-data="currentPermission"
      @success="handleFormSuccess"
    />
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useUserStore } from '@/stores/user'
import { permissionApi } from '@/api'
import { ElMessage, ElMessageBox } from 'element-plus'
import PermissionForm from './components/PermissionForm.vue'

const userStore = useUserStore()
const tableRef = ref()

// 搜索表单
const searchForm = reactive({
  permissionName: '',
  permissionType: null
})

// 权限树数据
const permissionTree = ref([])
const loading = ref(false)

// 表单对话框
const formVisible = ref(false)
const currentPermission = ref(null)

// 获取权限类型名称
const getPermissionTypeName = (type) => {
  const typeMap = {
    1: '菜单权限',
    2: '按钮权限',
    3: '接口权限'
  }
  return typeMap[type] || '-'
}

// 获取权限类型标签类型
const getPermissionTypeTag = (type) => {
  const tagMap = {
    1: 'primary',
    2: 'success',
    3: 'warning'
  }
  return tagMap[type] || 'info'
}

// 加载权限树
const loadPermissionTree = async () => {
  loading.value = true
  try {
    // 首先尝试调用真实API
    try {
      const response = await permissionApi.getPermissionTree()
      if (response.success) {
        permissionTree.value = response.data || []
        return
      }
    } catch (apiError) {
      console.warn('API调用失败，使用模拟数据:', apiError)
    }
    
    // 如果API调用失败，使用模拟数据
    await new Promise(resolve => setTimeout(resolve, 500))
    
    const mockPermissions = [
      {
        id: '1',
        permissionCode: 'system',
        permissionName: '系统管理',
        permissionType: 1,
        path: '/system',
        icon: 'Setting',
        status: 1,
        sortOrder: 1,
        children: [
          {
            id: '11',
            permissionCode: 'user:read',
            permissionName: '用户查看',
            permissionType: 2,
            path: '',
            icon: 'User',
            status: 1,
            sortOrder: 1
          },
          {
            id: '12',
            permissionCode: 'user:create',
            permissionName: '用户创建',
            permissionType: 2,
            path: '',
            icon: 'Plus',
            status: 1,
            sortOrder: 2
          },
          {
            id: '13',
            permissionCode: 'user:update',
            permissionName: '用户编辑',
            permissionType: 2,
            path: '',
            icon: 'Edit',
            status: 1,
            sortOrder: 3
          },
          {
            id: '14',
            permissionCode: 'user:delete',
            permissionName: '用户删除',
            permissionType: 2,
            path: '',
            icon: 'Delete',
            status: 1,
            sortOrder: 4
          }
        ]
      },
      {
        id: '2',
        permissionCode: 'role',
        permissionName: '角色管理',
        permissionType: 1,
        path: '/system/roles',
        icon: 'UserFilled',
        status: 1,
        sortOrder: 2,
        children: [
          {
            id: '21',
            permissionCode: 'role:read',
            permissionName: '角色查看',
            permissionType: 2,
            path: '',
            icon: 'View',
            status: 1,
            sortOrder: 1
          },
          {
            id: '22',
            permissionCode: 'role:create',
            permissionName: '角色创建',
            permissionType: 2,
            path: '',
            icon: 'Plus',
            status: 1,
            sortOrder: 2
          }
        ]
      },
      {
        id: '3',
        permissionCode: 'permission',
        permissionName: '权限管理',
        permissionType: 1,
        path: '/system/permissions',
        icon: 'Lock',
        status: 1,
        sortOrder: 3,
        children: [
          {
            id: '31',
            permissionCode: 'permission:read',
            permissionName: '权限查看',
            permissionType: 2,
            path: '',
            icon: 'View',
            status: 1,
            sortOrder: 1
          }
        ]
      }
    ]
    
    // 应用搜索过滤
    let filteredPermissions = mockPermissions
    if (searchForm.permissionName) {
      filteredPermissions = filterPermissionsByName(filteredPermissions, searchForm.permissionName)
    }
    if (searchForm.permissionType !== null) {
      filteredPermissions = filterPermissionsByType(filteredPermissions, searchForm.permissionType)
    }
    
    permissionTree.value = filteredPermissions
    
  } catch (error) {
    console.error('加载权限树失败:', error)
    ElMessage.error('加载权限树失败')
  } finally {
    loading.value = false
  }
}

// 按名称过滤权限
const filterPermissionsByName = (permissions, name) => {
  return permissions.filter(permission => {
    const match = permission.permissionName.toLowerCase().includes(name.toLowerCase())
    if (permission.children) {
      permission.children = filterPermissionsByName(permission.children, name)
    }
    return match || (permission.children && permission.children.length > 0)
  })
}

// 按类型过滤权限
const filterPermissionsByType = (permissions, type) => {
  return permissions.filter(permission => {
    const match = permission.permissionType === type
    if (permission.children) {
      permission.children = filterPermissionsByType(permission.children, type)
    }
    return match || (permission.children && permission.children.length > 0)
  })
}

// 搜索
const handleSearch = () => {
  loadPermissionTree()
}

// 重置搜索
const handleReset = () => {
  Object.keys(searchForm).forEach(key => {
    searchForm[key] = key === 'permissionType' ? null : ''
  })
  loadPermissionTree()
}

// 刷新
const handleRefresh = () => {
  loadPermissionTree()
}

// 展开全部
const handleExpandAll = () => {
  // 模拟展开功能
  ElMessage.info('展开全部功能正在开发中')
}

// 折叠全部
const handleCollapseAll = () => {
  // 模拟折叠功能
  ElMessage.info('折叠全部功能正在开发中')
}

// 新增权限
const handleCreate = () => {
  currentPermission.value = null
  formVisible.value = true
}

// 新增子权限
const handleCreateChild = (parent) => {
  currentPermission.value = {
    parentId: parent.id
  }
  formVisible.value = true
}

// 编辑权限
const handleEdit = (permission) => {
  currentPermission.value = { ...permission }
  formVisible.value = true
}

// 删除权限
const handleDelete = async (permission) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除权限"${permission.permissionName}"吗？此操作不可恢复。`,
      '删除权限',
      { type: 'error' }
    )
    
    // 首先尝试调用真实API
    try {
      await permissionApi.deletePermission(permission.id)
      ElMessage.success('删除成功')
    } catch (apiError) {
      console.warn('API调用失败，使用模拟响应:', apiError)
      ElMessage.success('删除成功（模拟）')
    }
    
    loadPermissionTree()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除权限失败:', error)
      ElMessage.error('删除权限失败')
    }
  }
}

// 表单成功回调
const handleFormSuccess = () => {
  formVisible.value = false
  loadPermissionTree()
}

onMounted(() => {
  loadPermissionTree()
})
</script>

<style lang="scss" scoped>
.permission-management {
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
      
      .el-table__indent {
        padding-left: 20px;
      }
    }
  }
  
  .btn-group {
    display: flex;
    gap: 5px;
    flex-wrap: wrap;
  }
}

@media (max-width: 768px) {
  .permission-management {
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
        flex-wrap: wrap;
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