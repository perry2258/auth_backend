package com.auth.controller;

import com.auth.common.result.PageResult;
import com.auth.common.result.Result;
import com.auth.dto.request.CreateUserRequest;
import com.auth.dto.request.UpdateUserRequest;
import com.auth.dto.request.UserQueryRequest;
import com.auth.dto.response.RoleVO;
import com.auth.dto.response.UserVO;
import com.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.List;
import java.util.Set;

/**
 * 用户管理控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Validated
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasAuthority('user:read')")
    public Result<PageResult<UserVO>> getUsers(UserQueryRequest request) {
        try {
            PageResult<UserVO> result = userService.getUsers(request);
            return Result.success(result);
        } catch (Exception e) {
            log.error("查询用户列表失败", e);
            return Result.error("查询用户列表失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('user:read')")
    public Result<UserVO> getUserById(
            @PathVariable @NotBlank(message = "用户ID不能为空") String id) {
        try {
            UserVO user = userService.getUserById(id);
            return Result.success(user);
        } catch (Exception e) {
            log.error("获取用户详情失败，ID：{}", id, e);
            return Result.error("获取用户详情失败：" + e.getMessage());
        }
    }

    @PostMapping
    @PreAuthorize("hasAuthority('user:create')")
    public Result<UserVO> createUser(@Valid @RequestBody CreateUserRequest request) {
        try {
            UserVO user = userService.createUser(request);
            return Result.successWithData("用户创建成功", user);
        } catch (Exception e) {
            log.error("创建用户失败", e);
            return Result.error("创建用户失败：" + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('user:update')")
    public Result<UserVO> updateUser(
            @PathVariable @NotBlank(message = "用户ID不能为空") String id,
            @Valid @RequestBody UpdateUserRequest request) {
        try {
            UserVO user = userService.updateUser(id, request);
            return Result.successWithData("用户更新成功", user);
        } catch (Exception e) {
            log.error("更新用户失败，ID：{}", id, e);
            return Result.error("更新用户失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('user:delete')")
    public Result<Void> deleteUser(
            @PathVariable @NotBlank(message = "用户ID不能为空") String id) {
        try {
            userService.deleteUser(id);
            return Result.successWithData("用户删除成功", null);
        } catch (Exception e) {
            log.error("删除用户失败，ID：{}", id, e);
            return Result.error("删除用户失败：" + e.getMessage());
        }
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAuthority('user:update-status')")
    public Result<Void> updateUserStatus(
            @PathVariable @NotBlank(message = "用户ID不能为空") String id,
            @RequestParam Integer status) {
        try {
            if (status == 1) {
                userService.enableUser(id);
            } else if (status == 0) {
                userService.disableUser(id);
            } else {
                return Result.error("无效的状态值");
            }
            return Result.successWithData("用户状态更新成功", null);
        } catch (Exception e) {
            log.error("更新用户状态失败，ID：{}，状态：{}", id, status, e);
            return Result.error("更新用户状态失败：" + e.getMessage());
        }
    }

    @PostMapping("/{id}/reset-password")
    @PreAuthorize("hasAuthority('user:reset-password')")
    public Result<Void> resetPassword(
            @PathVariable @NotBlank(message = "用户ID不能为空") String id) {
        try {
            userService.resetPassword(id);
            return Result.successWithData("密码重置成功", null);
        } catch (Exception e) {
            log.error("重置密码失败，ID：{}", id, e);
            return Result.error("重置密码失败：" + e.getMessage());
        }
    }

    @PostMapping("/{id}/roles")
    @PreAuthorize("hasAuthority('user:assign-role')")
    public Result<Void> assignRoles(
            @PathVariable @NotBlank(message = "用户ID不能为空") String id,
            @RequestBody List<String> roleIds) {
        try {
            userService.assignRoles(id, roleIds);
            return Result.successWithData("角色分配成功", null);
        } catch (Exception e) {
            log.error("分配角色失败，用户ID：{}，角色IDs：{}", id, roleIds, e);
            return Result.error("分配角色失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}/roles")
    @PreAuthorize("hasAuthority('user:read')")
    public Result<List<RoleVO>> getUserRoles(
            @PathVariable @NotBlank(message = "用户ID不能为空") String id) {
        try {
            List<RoleVO> roles = userService.getUserRoles(id);
            return Result.success(roles);
        } catch (Exception e) {
            log.error("获取用户角色失败，ID：{}", id, e);
            return Result.error("获取用户角色失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}/permissions")
    @PreAuthorize("hasAuthority('user:read')")
    public Result<Set<String>> getUserPermissions(
            @PathVariable @NotBlank(message = "用户ID不能为空") String id) {
        try {
            Set<String> permissions = userService.getUserPermissions(id);
            return Result.success(permissions);
        } catch (Exception e) {
            log.error("获取用户权限失败，ID：{}", id, e);
            return Result.error("获取用户权限失败：" + e.getMessage());
        }
    }

    @GetMapping("/check-permission")
    @PreAuthorize("hasAuthority('user:read')")
    public Result<Boolean> checkPermission(
            @RequestParam @NotBlank(message = "用户ID不能为空") String userId,
            @RequestParam @NotBlank(message = "权限编码不能为空") String permission) {
        try {
            boolean hasPermission = userService.hasPermission(userId, permission);
            return Result.success(hasPermission);
        } catch (Exception e) {
            log.error("检查用户权限失败，用户ID：{}，权限：{}", userId, permission, e);
            return Result.error("检查用户权限失败：" + e.getMessage());
        }
    }
}