import { defineStore } from 'pinia'
import { authApi } from '@/api'
import Cookies from 'js-cookie'

export const useUserStore = defineStore('user', {
  state: () => ({
    // 用户信息
    userInfo: null,
    // Token
    token: Cookies.get('token') || '',
    // 用户权限
    permissions: [],
    // 用户角色
    roles: []
  }),

  getters: {
    // 是否已登录
    isLoggedIn: (state) => !!state.token,
    
    // 用户名
    username: (state) => state.userInfo?.username || '',
    
    // 用户头像
    avatar: (state) => state.userInfo?.avatar || '',
    
    // 用户真实姓名
    realName: (state) => state.userInfo?.realName || '',
    
    // 是否管理员
    isAdmin: (state) => state.userInfo?.isAdmin === 1,
    
    // 角色名称列表
    roleNames: (state) => state.roles.map(role => role.roleName),
    
    // 权限编码列表
    permissionCodes: (state) => state.permissions || []
  },

  actions: {
    // 设置Token
    setToken(token) {
      this.token = token
      Cookies.set('token', token, { expires: 7 })
    },

    // 清除Token
    clearToken() {
      this.token = ''
      Cookies.remove('token')
    },

    // 设置用户信息
    setUserInfo(userInfo) {
      this.userInfo = userInfo
      this.roles = userInfo.roles || []
      this.permissions = userInfo.permissions || []
    },

    // 清除用户信息
    clearUserInfo() {
      this.userInfo = null
      this.roles = []
      this.permissions = []
    },

    // 初始化用户信息
    async initUserInfo() {
      if (!this.token) {
        console.log('无token，跳过初始化')
        return false
      }

      try {
        console.log('初始化用户信息...')
        const response = await authApi.getCurrentUser()
        if (response.code === 200 && response.data) {
          console.log('用户信息获取成功:', response.data)
          this.setUserInfo(response.data)
          return true
        } else {
          console.warn('获取用户信息失败:', response.message)
          this.logout()
          return false
        }
      } catch (error) {
        console.error('获取用户信息失败:', error)
        // 如果是401错误，说明token已过期
        if (error.response?.status === 401) {
          this.logout()
        }
        return false
      }
    },

    // 登录
    async login(token) {
      this.setToken(token)
      return await this.initUserInfo()
    },

    // 退出登录
    async logout() {
      try {
        await authApi.logout()
      } catch (error) {
        console.error('退出登录失败:', error)
      } finally {
        this.clearToken()
        this.clearUserInfo()
        // 跳转到登录页
        window.location.href = '/login'
      }
    },

    // 检查权限
    hasPermission(permission) {
      if (this.isAdmin) {
        return true
      }
      return this.permissions.includes(permission)
    },

    // 检查角色
    hasRole(roleCode) {
      return this.roles.some(role => role.roleCode === roleCode)
    },

    // 检查是否有任一权限
    hasAnyPermission(permissions) {
      if (this.isAdmin) {
        return true
      }
      return permissions.some(permission => this.permissions.includes(permission))
    },

    // 检查是否有任一角色
    hasAnyRole(roleCodes) {
      return roleCodes.some(roleCode => this.hasRole(roleCode))
    }
  }
})