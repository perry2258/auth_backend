package com.auth.service;

import com.auth.common.result.PageResult;
import com.auth.dto.request.CreateUserRequest;
import com.auth.dto.request.UpdateUserRequest;
import com.auth.dto.request.UserQueryRequest;
import com.auth.dto.response.RoleVO;
import com.auth.dto.response.UserVO;

import java.util.List;
import java.util.Set;

/**
 * 用户服务接口
 */
public interface UserService {
    
    /**
     * 分页查询用户列表
     */
    PageResult<UserVO> getUsers(UserQueryRequest request);
    
    /**
     * 根据ID查询用户详情
     */
    UserVO getUserById(String id);
    
    /**
     * 创建用户
     */
    UserVO createUser(CreateUserRequest request);
    
    /**
     * 更新用户
     */
    UserVO updateUser(String id, UpdateUserRequest request);
    
    /**
     * 删除用户
     */
    void deleteUser(String id);
    
    /**
     * 启用用户
     */
    void enableUser(String id);
    
    /**
     * 禁用用户
     */
    void disableUser(String id);
    
    /**
     * 重置用户密码
     */
    void resetPassword(String id);
    
    /**
     * 为用户分配角色
     */
    void assignRoles(String userId, List<String> roleIds);
    
    /**
     * 获取用户角色列表
     */
    List<RoleVO> getUserRoles(String userId);
    
    /**
     * 获取用户权限集合
     */
    Set<String> getUserPermissions(String userId);
    
    /**
     * 检查用户是否拥有指定权限
     */
    boolean hasPermission(String userId, String permission);
    
    /**
     * 根据用户名查询用户
     */
    UserVO getUserByUsername(String username);
    
    /**
     * 验证用户凭据
     */
    UserVO validateUser(String username, String password);
    
    /**
     * 更新用户最后登录信息
     */
    void updateLastLogin(String userId, String loginIp);
}