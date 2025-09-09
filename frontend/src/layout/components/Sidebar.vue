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
        :base-path="''"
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
  // 直接使用路由配置中的原始路由
  const routerRoutes = router.options.routes
  
  // 过滤出需要在侧边栏显示的路由
  const visibleRoutes = []
  
  routerRoutes.forEach(route => {
    // 跳过不需要在侧边栏显示的路由
    if (route.path === '/login' || 
        route.path === '/403' || 
        route.path === '/404' || 
        route.path.includes('/:pathMatch') ||
        route.meta?.hidden) {
      return
    }
    
    // 处理有children的路由
    if (route.children && route.children.length > 0) {
      const validChildren = route.children.filter(child => {
        if (child.meta?.hidden) return false
        if (!child.meta?.title) return false
        
        // 检查权限
        if (child.meta?.permissions) {
          return userStore.hasAnyPermission(child.meta.permissions)
        }
        
        return true
      })
      
      // 检查父路由权限
      if (route.meta?.permissions) {
        const hasParentPermission = userStore.hasAnyPermission(route.meta.permissions)
        if (!hasParentPermission) {
          return
        }
      }
      
      // 如果有有效的子路由
      if (validChildren.length > 0) {
        // 对于根路径，直接使用子路由
        if (route.path === '/') {
          validChildren.forEach(child => {
            visibleRoutes.push({
              ...child,
              path: child.path === 'dashboard' ? '/' : `/${child.path}`
            })
          })
        } else {
          // 对于其他路径，保持父子结构
          visibleRoutes.push({
            ...route,
            children: validChildren
          })
        }
      }
    } else if (route.meta?.title) {
      // 单个路由项
      visibleRoutes.push(route)
    }
  })
  
  return visibleRoutes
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