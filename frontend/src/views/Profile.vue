<template>
  <div class="profile-container">
    <el-card class="profile-card">
      <template #header>
        <div class="card-header">
          <span>个人信息</span>
        </div>
      </template>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="用户名">{{ userInfo?.username || '-' }}</el-descriptions-item>
        <el-descriptions-item label="邮箱">{{ userInfo?.email || '-' }}</el-descriptions-item>
        <el-descriptions-item label="真实姓名">{{ userInfo?.realName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="手机号">{{ userInfo?.phone || '-' }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="userInfo?.status === 1 ? 'success' : 'danger'">
            {{ userInfo?.status === 1 ? '正常' : '禁用' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ userInfo?.createTime || '-' }}</el-descriptions-item>
      </el-descriptions>
      
      <div class="profile-actions">
        <el-button type="primary" @click="handleEdit">编辑信息</el-button>
        <el-button @click="handleChangePassword">修改密码</el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const userStore = useUserStore()
const userInfo = computed(() => userStore.userInfo)

const handleEdit = () => {
  ElMessage.info('编辑功能正在开发中')
}

const handleChangePassword = () => {
  ElMessage.info('修改密码功能正在开发中')
}
</script>

<style scoped>
.profile-container {
  padding: 20px;
}

.profile-card {
  max-width: 800px;
  margin: 0 auto;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.profile-actions {
  margin-top: 20px;
  text-align: center;
}

.profile-actions .el-button {
  margin: 0 10px;
}
</style>