<template>
  <div class="login-container">
    <div class="login-box">
      <div class="login-header">
        <h2 class="login-title">权限管理系统</h2>
        <p class="login-subtitle">企业级身份认证与授权管理平台</p>
      </div>
      
      <el-form
        ref="loginFormRef"
        :model="loginForm"
        :rules="loginRules"
        class="login-form"
        size="large"
      >
        <el-form-item prop="username">
          <el-input
            v-model="loginForm.username"
            placeholder="请输入用户名"
            prefix-icon="User"
            @keyup.enter="handleLogin"
          />
        </el-form-item>
        
        <el-form-item prop="password">
          <el-input
            v-model="loginForm.password"
            type="password"
            placeholder="请输入密码"
            prefix-icon="Lock"
            show-password
            @keyup.enter="handleLogin"
          />
        </el-form-item>
        
        <el-form-item>
          <el-button
            type="primary"
            size="large"
            style="width: 100%"
            :loading="loading"
            @click="handleLogin"
          >
            {{ loading ? '登录中...' : '登录' }}
          </el-button>
        </el-form-item>
      </el-form>
      
      <div class="login-footer">
        <div class="demo-accounts">
          <h4>演示账户</h4>
          <div class="account-list">
            <div class="account-item" @click="fillAccount('admin', 'admin123456')">
              <span class="account-role">系统管理员</span>
              <span class="account-info">admin / admin123456</span>
            </div>
            <div class="account-item" @click="fillAccount('user_manager', 'admin123456')">
              <span class="account-role">用户管理员</span>
              <span class="account-info">user_manager / admin123456</span>
            </div>
            <div class="account-item" @click="fillAccount('role_manager', 'admin123456')">
              <span class="account-role">角色管理员</span>
              <span class="account-info">role_manager / admin123456</span>
            </div>
            <div class="account-item" @click="fillAccount('ordinary_user', 'admin123456')">
              <span class="account-role">普通用户</span>
              <span class="account-info">ordinary_user / admin123456</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { authApi } from '@/api'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()

const loginFormRef = ref()
const loading = ref(false)

// 登录表单
const loginForm = reactive({
  username: '',
  password: ''
})

// 表单验证规则
const loginRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
  ]
}

// 填充演示账户
const fillAccount = (username, password) => {
  loginForm.username = username
  loginForm.password = password
}

// 登录处理
const handleLogin = async () => {
  if (!loginFormRef.value) return
  
  try {
    await loginFormRef.value.validate()
    
    loading.value = true
    
    // 调用真实的登录API
    const response = await authApi.login({
      username: loginForm.username,
      password: loginForm.password
    })
    
    if (response.code === 200 && response.data?.token) {
      // 使用返回的token进行登录
      const success = await userStore.login(response.data.token)
      
      if (success) {
        ElMessage.success('登录成功')
        router.push('/')
      } else {
        ElMessage.error('获取用户信息失败')
      }
    } else {
      ElMessage.error(response.message || '登录失败，请检查用户名和密码')
    }
  } catch (error) {
    console.error('登录失败:', error)
    if (error.response?.status === 401) {
      ElMessage.error('用户名或密码错误')
    } else {
      ElMessage.error('登录失败，请稍后重试')
    }
  } finally {
    loading.value = false
  }
}
</script>

<style lang="scss" scoped>
.login-container {
  min-height: 100vh;
  width: 100%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
}

.login-box {
  width: 100%;
  max-width: 420px;
  background: white;
  border-radius: 10px;
  box-shadow: 0 12px 40px rgba(0, 0, 0, 0.15);
  overflow: hidden;
}

.login-header {
  text-align: center;
  padding: 40px 40px 20px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  
  .login-title {
    font-size: 28px;
    font-weight: 600;
    margin: 0 0 10px 0;
  }
  
  .login-subtitle {
    font-size: 14px;
    opacity: 0.9;
    margin: 0;
  }
}

.login-form {
  padding: 40px;
  
  :deep(.el-form-item) {
    margin-bottom: 20px;
  }
  
  :deep(.el-input__wrapper) {
    box-shadow: 0 0 0 1px #e4e7ed inset;
    
    &:hover {
      box-shadow: 0 0 0 1px #c0c4cc inset;
    }
    
    &.is-focus {
      box-shadow: 0 0 0 1px #409eff inset;
    }
  }
}

.login-footer {
  padding: 0 40px 40px;
  
  .demo-accounts {
    h4 {
      font-size: 16px;
      color: #303133;
      margin: 0 0 15px 0;
      text-align: center;
    }
    
    .account-list {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 10px;
    }
    
    .account-item {
      padding: 12px;
      background: #f8f9fa;
      border-radius: 6px;
      cursor: pointer;
      transition: all 0.3s;
      border: 1px solid transparent;
      
      &:hover {
        background: #e7f3ff;
        border-color: #409eff;
        transform: translateY(-1px);
      }
      
      .account-role {
        display: block;
        font-size: 13px;
        font-weight: 600;
        color: #303133;
        margin-bottom: 4px;
      }
      
      .account-info {
        display: block;
        font-size: 12px;
        color: #909399;
        font-family: 'Courier New', monospace;
      }
    }
  }
}

@media (max-width: 768px) {
  .login-container {
    padding: 10px;
  }
  
  .login-box {
    max-width: 100%;
  }
  
  .login-header {
    padding: 30px 20px 15px;
    
    .login-title {
      font-size: 24px;
    }
  }
  
  .login-form {
    padding: 30px 20px;
  }
  
  .login-footer {
    padding: 0 20px 30px;
    
    .account-list {
      grid-template-columns: 1fr;
    }
  }
}
</style>