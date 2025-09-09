package com.auth.service.impl;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.MD5;
import com.auth.common.result.PageResult;
import com.auth.dto.request.CreateUserRequest;
import com.auth.dto.request.UpdateUserRequest;
import com.auth.dto.request.UserQueryRequest;
import com.auth.dto.response.RoleVO;
import com.auth.dto.response.UserVO;
import com.auth.entity.Role;
import com.auth.entity.User;
import com.auth.mapper.PermissionMapper;
import com.auth.mapper.RoleMapper;
import com.auth.mapper.UserMapper;
import com.auth.mapper.UserRoleMapper;
import com.auth.service.UserService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 用户服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final RoleMapper roleMapper;
    private final UserRoleMapper userRoleMapper;
    private final PermissionMapper permissionMapper;

    @Override
    public PageResult<UserVO> getUsers(UserQueryRequest request) {
        PageHelper.startPage(request.getPageNum(), request.getPageSize());
        List<User> users = userMapper.selectPage(request);
        PageInfo<User> pageInfo = new PageInfo<>(users);
        
        List<UserVO> userVOs = users.stream().map(this::convertToVO).collect(Collectors.toList());
        
        return PageResult.of(userVOs, pageInfo.getTotal(), 
                           (long) request.getPageNum(), (long) request.getPageSize());
    }

    @Override
    public UserVO getUserById(String id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        return convertToVO(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserVO createUser(CreateUserRequest request) {
        // 检查用户名是否已存在
        if (userMapper.checkUsernameExists(request.getUsername(), null) > 0) {
            throw new RuntimeException("用户名已存在");
        }
        
        // 检查邮箱是否已存在
        if (StrUtil.isNotBlank(request.getEmail()) && 
            userMapper.checkEmailExists(request.getEmail(), null) > 0) {
            throw new RuntimeException("邮箱已存在");
        }
        
        // 检查手机号是否已存在
        if (StrUtil.isNotBlank(request.getPhone()) && 
            userMapper.checkPhoneExists(request.getPhone(), null) > 0) {
            throw new RuntimeException("手机号已存在");
        }

        // 创建用户
        User user = new User();
        BeanUtils.copyProperties(request, user);
        user.setId(UUID.randomUUID().toString(true));
        
        // 密码加密
        String salt = UUID.randomUUID().toString(true);
        String encryptedPassword = MD5.create().digestHex(request.getPassword() + salt);
        user.setPassword(encryptedPassword);
        user.setSalt(salt);
        
        user.setCreatedBy("system"); // 实际应该从当前登录用户获取
        user.setUpdatedBy("system");
        
        userMapper.insert(user);

        // 分配角色
        if (request.getRoleIds() != null && !request.getRoleIds().isEmpty()) {
            assignRoles(user.getId(), request.getRoleIds());
        }

        return convertToVO(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserVO updateUser(String id, UpdateUserRequest request) {
        User existingUser = userMapper.selectById(id);
        if (existingUser == null) {
            throw new RuntimeException("用户不存在");
        }

        // 检查邮箱是否已存在
        if (StrUtil.isNotBlank(request.getEmail()) && 
            userMapper.checkEmailExists(request.getEmail(), id) > 0) {
            throw new RuntimeException("邮箱已存在");
        }
        
        // 检查手机号是否已存在
        if (StrUtil.isNotBlank(request.getPhone()) && 
            userMapper.checkPhoneExists(request.getPhone(), id) > 0) {
            throw new RuntimeException("手机号已存在");
        }

        // 更新用户信息
        User user = new User();
        BeanUtils.copyProperties(request, user);
        user.setId(id);
        user.setUpdatedBy("system"); // 实际应该从当前登录用户获取
        
        userMapper.updateById(user);

        // 更新角色分配
        if (request.getRoleIds() != null) {
            assignRoles(id, request.getRoleIds());
        }

        return getUserById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteUser(String id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        // 删除用户角色关联
        userRoleMapper.deleteByUserId(id);
        
        // 删除用户
        userMapper.deleteById(id);
    }

    @Override
    public void enableUser(String id) {
        userMapper.updateStatus(id, 1);
    }

    @Override
    public void disableUser(String id) {
        userMapper.updateStatus(id, 0);
    }

    @Override
    public void resetPassword(String id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        // 重置为默认密码：123456
        String defaultPassword = "123456";
        String salt = UUID.randomUUID().toString(true);
        String encryptedPassword = MD5.create().digestHex(defaultPassword + salt);
        
        userMapper.updatePassword(id, encryptedPassword, salt);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignRoles(String userId, List<String> roleIds) {
        // 删除现有角色分配
        userRoleMapper.deleteByUserId(userId);
        
        // 分配新角色
        if (roleIds != null && !roleIds.isEmpty()) {
            userRoleMapper.batchInsert(userId, roleIds, "system");
        }
    }

    @Override
    public List<RoleVO> getUserRoles(String userId) {
        List<Role> roles = roleMapper.selectByUserId(userId);
        return roles.stream().map(this::convertRoleToVO).collect(Collectors.toList());
    }

    @Override
    public Set<String> getUserPermissions(String userId) {
        List<String> permissions = permissionMapper.selectPermissionCodesByUserId(userId);
        return new HashSet<>(permissions);
    }

    @Override
    public boolean hasPermission(String userId, String permission) {
        Set<String> userPermissions = getUserPermissions(userId);
        return userPermissions.contains(permission);
    }

    @Override
    public UserVO getUserByUsername(String username) {
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            return null;
        }
        return convertToVO(user);
    }

    @Override
    public UserVO validateUser(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        if (user.getStatus() == 0) {
            throw new RuntimeException("用户已被禁用");
        }
        
        String encryptedPassword = MD5.create().digestHex(password + user.getSalt());
        if (!encryptedPassword.equals(user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        return convertToVO(user);
    }

    @Override
    public void updateLastLogin(String userId, String loginIp) {
        String loginTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        userMapper.updateLastLogin(userId, loginTime, loginIp);
    }

    /**
     * 转换为VO对象
     */
    private UserVO convertToVO(User user) {
        UserVO vo = new UserVO();
        BeanUtils.copyProperties(user, vo);
        
        // 设置状态描述
        vo.setStatusText(user.getStatus() == 1 ? "启用" : "禁用");
        
        // 设置角色信息
        List<Role> roles = roleMapper.selectByUserId(user.getId());
        vo.setRoles(roles.stream().map(this::convertRoleToVO).collect(Collectors.toList()));
        
        // 设置权限信息
        List<String> permissions = permissionMapper.selectPermissionCodesByUserId(user.getId());
        vo.setPermissions(permissions);
        
        return vo;
    }

    /**
     * 转换角色为VO对象
     */
    private RoleVO convertRoleToVO(Role role) {
        RoleVO vo = new RoleVO();
        BeanUtils.copyProperties(role, vo);
        vo.setStatusText(role.getStatus() == 1 ? "启用" : "禁用");
        return vo;
    }
}