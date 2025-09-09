package com.auth.service;

import com.auth.dto.request.CreateRoleRequest;
import com.auth.dto.request.UpdateUserRequest;
import com.auth.dto.response.PermissionVO;
import com.auth.dto.response.RoleVO;
import com.auth.dto.response.UserVO;

import java.util.List;

/**
 * 角色服务接口
 */
public interface RoleService {
    
    /**
     * 查询所有角色
     */
    List<RoleVO> getAllRoles();
    
    /**
     * 根据状态查询角色列表
     */
    List<RoleVO> getRolesByStatus(Integer status);
    
    /**
     * 根据ID查询角色详情
     */
    RoleVO getRoleById(String id);
    
    /**
     * 创建角色
     */
    RoleVO createRole(CreateRoleRequest request);
    
    /**
     * 更新角色
     */
    RoleVO updateRole(String id, UpdateUserRequest request);
    
    /**
     * 删除角色
     */
    void deleteRole(String id);
    
    /**
     * 为角色分配权限
     */
    void assignPermissions(String roleId, List<String> permissionIds);
    
    /**
     * 获取角色权限列表
     */
    List<PermissionVO> getRolePermissions(String roleId);
    
    /**
     * 获取角色用户列表
     */
    List<UserVO> getRoleUsers(String roleId);
    
    /**
     * 从角色中移除用户
     */
    void removeUserFromRole(String roleId, String userId);
    
    /**
     * 检查角色编码是否存在
     */
    boolean checkRoleCodeExists(String roleCode, String excludeId);
    
    /**
     * 检查角色名称是否存在
     */
    boolean checkRoleNameExists(String roleName, String excludeId);
}