<template>
  <div class="sidebar">
    <div class="sidebar-logo">
      <span class="logo-title">权限管理系统</span>
    </div>
    <el-menu
      :default-active="activeMenu"
      :collapse="false"
      unique-opened
      router
      background-color="#304156"
      text-color="#bfcbd9"
      active-text-color="#409EFF"
    >
      <SidebarItem
        v-for="route in routes"
        :key="route.path"
        :item="route"
        :base-path="route.path"
      />
    </el-menu>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import SidebarItem from './SidebarItem.vue'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

// 当前激活的菜单
const activeMenu = computed(() => {
  const { meta, path } = route
  if (meta.activeMenu) {
    return meta.activeMenu
  }
  return path
})

// 可访问的路由
const routes = computed(() => {
  return router.getRoutes().filter(route => {
    // 过滤掉不需要在菜单中显示的路由
    if (route.meta?.hidden) return false
    if (!route.meta?.title) return false
    if (route.path === '/') return false
    if (route.path.includes('/login')) return false
    if (route.path.includes('/error')) return false
    if (route.path.includes('/:')) return false
    
    // 检查权限
    if (route.meta?.permissions) {
      return userStore.hasAnyPermission(route.meta.permissions)
    }
    
    return true
  }).map(route => {
    // 处理子路由
    const children = route.children?.filter(child => {
      if (child.meta?.hidden) return false
      if (!child.meta?.title) return false
      
      // 检查权限
      if (child.meta?.permissions) {
        return userStore.hasAnyPermission(child.meta.permissions)
      }
      
      return true
    }) || []
    
    return {
      ...route,
      children
    }
  }).filter(route => {
    // 如果有子路由，显示父路由；如果没有子路由但自身有title，也显示
    return route.children?.length > 0 || route.meta?.title
  })
})
</script>

<style lang="scss" scoped>
.sidebar {
  height: 100%;
  background-color: #304156;
  
  .sidebar-logo {
    height: 50px;
    line-height: 50px;
    text-align: center;
    background: #2b2f3a;
    
    .logo-title {
      color: #fff;
      font-size: 16px;
      font-weight: 600;
    }
  }
  
  :deep(.el-menu) {
    border: none;
    height: calc(100vh - 50px);
    width: 100% !important;
  }
  
  :deep(.el-menu-item) {
    height: 50px;
    line-height: 50px;
    
    &.is-active {
      background-color: #409EFF !important;
    }
  }
  
  :deep(.el-submenu__title) {
    height: 50px;
    line-height: 50px;
  }
}
</style>