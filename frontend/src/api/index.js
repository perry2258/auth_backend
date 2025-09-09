import request from '@/utils/request'

// 用户API
export const userApi = {
  // 获取用户列表
  getUsers(params) {
    return request({
      url: '/users',
      method: 'get',
      params
    })
  },
  
  // 获取用户详情
  getUserById(id) {
    return request({
      url: `/users/${id}`,
      method: 'get'
    })
  },
  
  // 创建用户
  createUser(data) {
    return request({
      url: '/users',
      method: 'post',
      data
    })
  },
  
  // 更新用户
  updateUser(id, data) {
    return request({
      url: `/users/${id}`,
      method: 'put',
      data
    })
  },
  
  // 删除用户
  deleteUser(id) {
    return request({
      url: `/users/${id}`,
      method: 'delete'
    })
  },
  
  // 更新用户状态
  updateUserStatus(id, status) {
    return request({
      url: `/users/${id}/status`,
      method: 'put',
      params: { status }
    })
  },
  
  // 重置用户密码
  resetPassword(id) {
    return request({
      url: `/users/${id}/reset-password`,
      method: 'post'
    })
  },
  
  // 分配用户角色
  assignRoles(id, roleIds) {
    return request({
      url: `/users/${id}/roles`,
      method: 'post',
      data: roleIds
    })
  },
  
  // 获取用户角色
  getUserRoles(id) {
    return request({
      url: `/users/${id}/roles`,
      method: 'get'
    })
  },
  
  // 获取用户权限
  getUserPermissions(id) {
    return request({
      url: `/users/${id}/permissions`,
      method: 'get'
    })
  },
  
  // 检查用户权限
  checkPermission(userId, permission) {
    return request({
      url: '/users/check-permission',
      method: 'get',
      params: { userId, permission }
    })
  }
}

// 角色API
export const roleApi = {
  // 获取角色列表
  getRoles(params) {
    return request({
      url: '/roles',
      method: 'get',
      params
    })
  },
  
  // 获取角色详情
  getRoleById(id) {
    return request({
      url: `/roles/${id}`,
      method: 'get'
    })
  },
  
  // 创建角色
  createRole(data) {
    return request({
      url: '/roles',
      method: 'post',
      data
    })
  },
  
  // 更新角色
  updateRole(id, data) {
    return request({
      url: `/roles/${id}`,
      method: 'put',
      data
    })
  },
  
  // 删除角色
  deleteRole(id) {
    return request({
      url: `/roles/${id}`,
      method: 'delete'
    })
  },
  
  // 分配角色权限
  assignPermissions(id, permissionIds) {
    return request({
      url: `/roles/${id}/permissions`,
      method: 'post',
      data: permissionIds
    })
  },
  
  // 获取角色权限
  getRolePermissions(id) {
    return request({
      url: `/roles/${id}/permissions`,
      method: 'get'
    })
  },
  
  // 获取角色用户
  getRoleUsers(id) {
    return request({
      url: `/roles/${id}/users`,
      method: 'get'
    })
  },
  
  // 移除角色用户
  removeUserFromRole(roleId, userId) {
    return request({
      url: `/roles/${roleId}/users/${userId}`,
      method: 'delete'
    })
  },
  
  // 检查角色编码
  checkRoleCode(roleCode, excludeId) {
    return request({
      url: '/roles/check-code',
      method: 'get',
      params: { roleCode, excludeId }
    })
  },
  
  // 检查角色名称
  checkRoleName(roleName, excludeId) {
    return request({
      url: '/roles/check-name',
      method: 'get',
      params: { roleName, excludeId }
    })
  }
}

// 权限API
export const permissionApi = {
  // 获取权限树
  getPermissionTree() {
    return request({
      url: '/permissions',
      method: 'get'
    })
  },
  
  // 获取权限详情
  getPermissionById(id) {
    return request({
      url: `/permissions/${id}`,
      method: 'get'
    })
  },
  
  // 创建权限
  createPermission(data) {
    return request({
      url: '/permissions',
      method: 'post',
      data
    })
  },
  
  // 更新权限
  updatePermission(id, data) {
    return request({
      url: `/permissions/${id}`,
      method: 'put',
      data
    })
  },
  
  // 删除权限
  deletePermission(id) {
    return request({
      url: `/permissions/${id}`,
      method: 'delete'
    })
  }
}

// 认证API
export const authApi = {
  // 用户登录
  login(data) {
    return request({
      url: '/auth/login',
      method: 'post',
      data
    })
  },
  
  // 获取当前用户信息
  getCurrentUser() {
    return request({
      url: '/auth/user-info',
      method: 'get'
    })
  },
  
  // 用户退出
  logout() {
    return request({
      url: '/auth/logout',
      method: 'post'
    })
  },
  
  // 检查Token有效性
  checkToken() {
    return request({
      url: '/auth/check-token',
      method: 'get'
    })
  }
}

// 资源API
export const resourceApi = {
  // 获取资源列表
  getResources(params) {
    return request({
      url: '/resources',
      method: 'get',
      params
    })
  },
  
  // 获取资源详情
  getResourceById(id) {
    return request({
      url: `/resources/${id}`,
      method: 'get'
    })
  },
  
  // 创建资源
  createResource(data) {
    return request({
      url: '/resources',
      method: 'post',
      data
    })
  },
  
  // 更新资源
  updateResource(id, data) {
    return request({
      url: `/resources/${id}`,
      method: 'put',
      data
    })
  },
  
  // 删除资源
  deleteResource(id) {
    return request({
      url: `/resources/${id}`,
      method: 'delete'
    })
  }
}