package com.auth.controller;

import com.auth.common.result.PageResult;
import com.auth.common.result.Result;
import com.auth.dto.request.CreateUserRequest;
import com.auth.dto.request.UpdateUserRequest;
import com.auth.dto.request.UserQueryRequest;
import com.auth.dto.response.RoleVO;
import com.auth.dto.response.UserVO;
import com.auth.service.UserService;
// import io.swagger.v3.oas.annotations.Operation;
// import io.swagger.v3.oas.annotations.Parameter;
// import io.swagger.v3.oas.annotations.tags.Tag;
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
// @Tag(name = "用户管理", description = "用户管理相关接口")
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasAuthority('user:read')")
    // //@Operation(summary = "分页查询用户列表", description = "根据条件分页查询用户列表")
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
    //@Operation(summary = "获取用户详情", description = "根据用户ID获取用户详细信息")
    public Result<UserVO> getUserById(
            //@Parameter(description = "用户ID", required = true)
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
    //@Operation(summary = "创建用户", description = "创建新用户")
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
    //@Operation(summary = "更新用户", description = "更新用户信息")
    public Result<UserVO> updateUser(
            //@Parameter(description = "用户ID", required = true)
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
    //@Operation(summary = "删除用户", description = "根据用户ID删除用户")
    public Result<Void> deleteUser(
            //@Parameter(description = "用户ID", required = true)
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
    //@Operation(summary = "更新用户状态", description = "启用或禁用用户")
    public Result<Void> updateUserStatus(
            //@Parameter(description = "用户ID", required = true)
            @PathVariable @NotBlank(message = "用户ID不能为空") String id,
            //@Parameter(description = "状态：1-启用，0-禁用", required = true)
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
    //@Operation(summary = "重置用户密码", description = "重置用户密码为默认密码")
    public Result<Void> resetPassword(
            //@Parameter(description = "用户ID", required = true)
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
    //@Operation(summary = "分配用户角色", description = "为用户分配角色")
    public Result<Void> assignRoles(
            //@Parameter(description = "用户ID", required = true)
            @PathVariable @NotBlank(message = "用户ID不能为空") String id,
            //@Parameter(description = "角色ID列表", required = true)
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
    //@Operation(summary = "获取用户角色", description = "获取用户的角色列表")
    public Result<List<RoleVO>> getUserRoles(
            //@Parameter(description = "用户ID", required = true)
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
    //@Operation(summary = "获取用户权限", description = "获取用户的权限集合")
    public Result<Set<String>> getUserPermissions(
            //@Parameter(description = "用户ID", required = true)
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
    //@Operation(summary = "检查用户权限", description = "检查用户是否拥有指定权限")
    public Result<Boolean> checkPermission(
            //@Parameter(description = "用户ID", required = true)
            @RequestParam @NotBlank(message = "用户ID不能为空") String userId,
            //@Parameter(description = "权限编码", required = true)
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