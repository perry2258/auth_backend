package com.auth.service.impl;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.StrUtil;
import com.auth.dto.request.CreateRoleRequest;
import com.auth.dto.request.UpdateUserRequest;
import com.auth.dto.response.PermissionVO;
import com.auth.dto.response.RoleVO;
import com.auth.dto.response.UserVO;
import com.auth.entity.Role;
import com.auth.entity.User;
import com.auth.mapper.PermissionMapper;
import com.auth.mapper.RoleMapper;
import com.auth.mapper.UserMapper;
import com.auth.mapper.UserRoleMapper;
import com.auth.service.RoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 角色服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleMapper roleMapper;
    private final UserMapper userMapper;
    private final UserRoleMapper userRoleMapper;
    private final PermissionMapper permissionMapper;

    @Override
    public List<RoleVO> getAllRoles() {
        List<Role> roles = roleMapper.selectAll();
        return roles.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public List<RoleVO> getRolesByStatus(Integer status) {
        List<Role> roles = roleMapper.selectByStatus(status);
        return roles.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public RoleVO getRoleById(String id) {
        Role role = roleMapper.selectById(id);
        if (role == null) {
            throw new RuntimeException("角色不存在");
        }
        return convertToVO(role);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RoleVO createRole(CreateRoleRequest request) {
        // 检查角色编码是否已存在
        if (roleMapper.checkRoleCodeExists(request.getRoleCode(), null) > 0) {
            throw new RuntimeException("角色编码已存在");
        }
        
        // 检查角色名称是否已存在
        if (roleMapper.checkRoleNameExists(request.getRoleName(), null) > 0) {
            throw new RuntimeException("角色名称已存在");
        }

        // 创建角色
        Role role = new Role();
        BeanUtils.copyProperties(request, role);
        role.setId(UUID.randomUUID().toString(true));
        role.setCreatedBy("system"); // 实际应该从当前登录用户获取
        role.setUpdatedBy("system");
        
        roleMapper.insert(role);

        // TODO: 分配权限
        if (request.getPermissionIds() != null && !request.getPermissionIds().isEmpty()) {
            assignPermissions(role.getId(), request.getPermissionIds());
        }

        return convertToVO(role);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RoleVO updateRole(String id, UpdateUserRequest request) {
        Role existingRole = roleMapper.selectById(id);
        if (existingRole == null) {
            throw new RuntimeException("角色不存在");
        }

        // 简单实现，仅更新基本信息
        // TODO: 实际应该有UpdateRoleRequest类
        Role role = new Role();
        role.setId(id);
        role.setUpdatedBy("system"); // 实际应该从当前登录用户获取
        
        roleMapper.updateById(role);

        return getRoleById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteRole(String id) {
        Role role = roleMapper.selectById(id);
        if (role == null) {
            throw new RuntimeException("角色不存在");
        }
        
        // 检查是否有用户关联此角色
        Long userCount = roleMapper.selectUserCountByRoleId(id);
        if (userCount > 0) {
            throw new RuntimeException("角色下还有用户，无法删除");
        }
        
        // 删除角色权限关联
        // TODO: 实现角色权限关联删除
        
        // 删除角色
        roleMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignPermissions(String roleId, List<String> permissionIds) {
        // TODO: 实现角色权限分配
        log.info("分配角色权限：roleId={}, permissionIds={}", roleId, permissionIds);
    }

    @Override
    public List<PermissionVO> getRolePermissions(String roleId) {
        // TODO: 实现获取角色权限列表
        log.info("获取角色权限：roleId={}", roleId);
        return List.of();
    }

    @Override
    public List<UserVO> getRoleUsers(String roleId) {
        List<String> userIds = userRoleMapper.selectUserIdsByRoleId(roleId);
        if (userIds.isEmpty()) {
            return List.of();
        }
        
        // TODO: 实现批量查询用户信息
        log.info("获取角色用户：roleId={}, userIds={}", roleId, userIds);
        return List.of();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeUserFromRole(String roleId, String userId) {
        userRoleMapper.deleteByUserIdAndRoleId(userId, roleId);
    }

    @Override
    public boolean checkRoleCodeExists(String roleCode, String excludeId) {
        return roleMapper.checkRoleCodeExists(roleCode, excludeId) > 0;
    }

    @Override
    public boolean checkRoleNameExists(String roleName, String excludeId) {
        return roleMapper.checkRoleNameExists(roleName, excludeId) > 0;
    }

    /**
     * 转换为VO对象
     */
    private RoleVO convertToVO(Role role) {
        RoleVO vo = new RoleVO();
        BeanUtils.copyProperties(role, vo);
        
        // 设置状态描述
        vo.setStatusText(role.getStatus() == 1 ? "启用" : "禁用");
        
        // 设置用户数量
        Long userCount = roleMapper.selectUserCountByRoleId(role.getId());
        vo.setUserCount(userCount.intValue());
        
        return vo;
    }
}