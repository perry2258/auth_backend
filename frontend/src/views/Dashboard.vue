<template>
  <div class="dashboard">
    <div class="page-container">
      <div class="page-header">
        <h1 class="page-title">控制台</h1>
        <p class="page-description">欢迎使用权限管理系统</p>
      </div>
      
      <div class="dashboard-content">
        <!-- 统计卡片 -->
        <div class="stats-grid">
          <div class="stat-card">
            <div class="stat-icon user-icon">
              <el-icon><User /></el-icon>
            </div>
            <div class="stat-content">
              <h3 class="stat-value">{{ stats.userCount }}</h3>
              <p class="stat-label">用户总数</p>
            </div>
          </div>
          
          <div class="stat-card">
            <div class="stat-icon role-icon">
              <el-icon><UserFilled /></el-icon>
            </div>
            <div class="stat-content">
              <h3 class="stat-value">{{ stats.roleCount }}</h3>
              <p class="stat-label">角色总数</p>
            </div>
          </div>
          
          <div class="stat-card">
            <div class="stat-icon permission-icon">
              <el-icon><Lock /></el-icon>
            </div>
            <div class="stat-content">
              <h3 class="stat-value">{{ stats.permissionCount }}</h3>
              <p class="stat-label">权限总数</p>
            </div>
          </div>
          
          <div class="stat-card">
            <div class="stat-icon online-icon">
              <el-icon><Connection /></el-icon>
            </div>
            <div class="stat-content">
              <h3 class="stat-value">{{ stats.onlineCount }}</h3>
              <p class="stat-label">在线用户</p>
            </div>
          </div>
        </div>
        
        <!-- 快捷操作 -->
        <div class="quick-actions">
          <h2 class="section-title">快捷操作</h2>
          <div class="action-grid">
            <div class="action-card" @click="$router.push('/system/users')">
              <el-icon class="action-icon"><User /></el-icon>
              <h3>用户管理</h3>
              <p>管理系统用户</p>
            </div>
            
            <div class="action-card" @click="$router.push('/system/roles')">
              <el-icon class="action-icon"><UserFilled /></el-icon>
              <h3>角色管理</h3>
              <p>管理系统角色</p>
            </div>
            
            <div class="action-card" @click="$router.push('/system/permissions')">
              <el-icon class="action-icon"><Lock /></el-icon>
              <h3>权限管理</h3>
              <p>管理系统权限</p>
            </div>
            
            <div class="action-card" @click="$router.push('/system/resources')">
              <el-icon class="action-icon"><Files /></el-icon>
              <h3>资源管理</h3>
              <p>管理系统资源</p>
            </div>
          </div>
        </div>
        
        <!-- 用户信息 -->
        <div class="user-info-card">
          <h2 class="section-title">当前用户信息</h2>
          <div class="user-details">
            <div class="user-avatar">
              <el-avatar :size="80" :src="userStore.avatar">
                <el-icon><User /></el-icon>
              </el-avatar>
            </div>
            <div class="user-basic">
              <h3>{{ userStore.realName || userStore.username }}</h3>
              <p class="user-email">{{ userStore.userInfo?.email || '未设置邮箱' }}</p>
              <p class="user-roles">
                角色：
                <el-tag
                  v-for="role in userStore.roles"
                  :key="role.id"
                  type="primary"
                  size="small"
                  style="margin-right: 5px"
                >
                  {{ role.roleName }}
                </el-tag>
              </p>
              <p class="user-login">
                最后登录：{{ formatDate(userStore.userInfo?.lastLoginTime) }}
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()

// 统计数据
const stats = ref({
  userCount: 0,
  roleCount: 0,
  permissionCount: 0,
  onlineCount: 0
})

// 格式化日期
const formatDate = (dateStr) => {
  if (!dateStr) return '暂无'
  return new Date(dateStr).toLocaleString('zh-CN')
}

// 加载统计数据
const loadStats = async () => {
  try {
    // 模拟数据，实际项目中应该调用API
    stats.value = {
      userCount: 156,
      roleCount: 8,
      permissionCount: 32,
      onlineCount: 12
    }
    console.log('统计数据加载成功:', stats.value)
  } catch (error) {
    console.error('加载统计数据失败:', error)
  }
}

onMounted(() => {
  console.log('Dashboard组件已挂载')
  console.log('用户信息:', userStore.userInfo)
  console.log('用户角色:', userStore.roles)
  loadStats()
})
</script>

<style lang="scss" scoped>
.dashboard {
  padding: 0;
  background-color: transparent;
  min-height: 100%;
  width: 100%;
  max-width: 100%;
  box-sizing: border-box;
  margin: 0;
}

.page-container {
  padding: 20px;
  width: 100%;
  max-width: none;
  box-sizing: border-box;
  
  .page-header {
    background: white;
    padding: 20px;
    margin-bottom: 20px;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  }
}

.dashboard-content {
  display: grid;
  gap: 20px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 30px;
  
  @media (max-width: 1200px) {
    grid-template-columns: repeat(2, 1fr);
  }
  
  @media (max-width: 768px) {
    grid-template-columns: 1fr;
  }
}

.stat-card {
  background: white;
  padding: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  display: flex;
  align-items: center;
  gap: 16px;
  min-height: 100px;
  transition: all 0.3s ease;
  
  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
  }
  
  .stat-icon {
    width: 48px;
    height: 48px;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 24px;
    color: white;
    
    &.user-icon {
      background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    }
    
    &.role-icon {
      background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
    }
    
    &.permission-icon {
      background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
    }
    
    &.online-icon {
      background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
    }
  }
  
  .stat-content {
    .stat-value {
      font-size: 28px;
      font-weight: 600;
      color: #303133;
      margin: 0 0 4px 0;
    }
    
    .stat-label {
      font-size: 14px;
      color: #909399;
      margin: 0;
    }
  }
}

.quick-actions {
  background: white;
  padding: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
  
  .section-title {
    font-size: 18px;
    font-weight: 600;
    color: #303133;
    margin: 0 0 20px 0;
  }
  
  .action-grid {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 16px;
    
    @media (max-width: 1200px) {
      grid-template-columns: repeat(2, 1fr);
    }
    
    @media (max-width: 768px) {
      grid-template-columns: 1fr;
    }
  }
  
  .action-card {
    padding: 20px;
    text-align: center;
    border: 2px solid #f0f0f0;
    border-radius: 8px;
    cursor: pointer;
    transition: all 0.3s;
    
    &:hover {
      border-color: #409eff;
      transform: translateY(-2px);
      box-shadow: 0 4px 12px rgba(64, 158, 255, 0.15);
    }
    
    .action-icon {
      font-size: 32px;
      color: #409eff;
      margin-bottom: 12px;
    }
    
    h3 {
      font-size: 16px;
      color: #303133;
      margin: 0 0 8px 0;
    }
    
    p {
      font-size: 14px;
      color: #909399;
      margin: 0;
    }
  }
}

.user-info-card {
  background: white;
  padding: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  
  .section-title {
    font-size: 18px;
    font-weight: 600;
    color: #303133;
    margin: 0 0 20px 0;
  }
  
  .user-details {
    display: flex;
    gap: 20px;
    align-items: flex-start;
    
    .user-avatar {
      flex-shrink: 0;
    }
    
    .user-basic {
      h3 {
        font-size: 20px;
        color: #303133;
        margin: 0 0 8px 0;
      }
      
      p {
        margin: 0 0 8px 0;
        font-size: 14px;
        
        &.user-email {
          color: #909399;
        }
        
        &.user-roles {
          color: #606266;
        }
        
        &.user-login {
          color: #909399;
        }
      }
    }
  }
}

@media (max-width: 768px) {
  .dashboard {
    padding: 10px;
  }
  
  .user-details {
    flex-direction: column;
    text-align: center;
  }
}
</style>