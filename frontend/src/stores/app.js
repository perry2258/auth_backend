import { defineStore } from 'pinia'

export const useAppStore = defineStore('app', {
  state: () => ({
    // 侧边栏状态
    sidebar: {
      opened: true,
      withoutAnimation: false
    },
    
    // 设备类型
    device: 'desktop',
    
    // 主题设置
    theme: {
      mode: 'light', // light | dark
      primary: '#409EFF',
      layout: 'vertical' // vertical | horizontal
    },
    
    // 页面标题
    title: '权限管理系统',
    
    // 页面加载状态
    loading: false,
    
    // 面包屑导航
    breadcrumbs: []
  }),

  getters: {
    // 是否折叠侧边栏
    sidebarCollapsed: (state) => !state.sidebar.opened,
    
    // 是否移动端
    isMobile: (state) => state.device === 'mobile',
    
    // 是否暗色主题
    isDark: (state) => state.theme.mode === 'dark'
  },

  actions: {
    // 切换侧边栏
    toggleSidebar() {
      this.sidebar.opened = !this.sidebar.opened
      this.sidebar.withoutAnimation = false
    },

    // 关闭侧边栏
    closeSidebar(withoutAnimation = false) {
      this.sidebar.opened = false
      this.sidebar.withoutAnimation = withoutAnimation
    },

    // 设置设备类型
    setDevice(device) {
      this.device = device
    },

    // 切换主题模式
    toggleTheme() {
      this.theme.mode = this.theme.mode === 'light' ? 'dark' : 'light'
    },

    // 设置主题
    setTheme(theme) {
      this.theme = { ...this.theme, ...theme }
    },

    // 设置页面标题
    setTitle(title) {
      this.title = title
      document.title = title
    },

    // 设置加载状态
    setLoading(loading) {
      this.loading = loading
    },

    // 设置面包屑
    setBreadcrumbs(breadcrumbs) {
      this.breadcrumbs = breadcrumbs
    },

    // 添加面包屑
    addBreadcrumb(breadcrumb) {
      this.breadcrumbs.push(breadcrumb)
    },

    // 清除面包屑
    clearBreadcrumbs() {
      this.breadcrumbs = []
    }
  }
})