package com.auth.controller;

import com.auth.common.result.Result;
import com.auth.dto.request.CreateRoleRequest;
import com.auth.dto.response.PermissionVO;
import com.auth.dto.response.RoleVO;
import com.auth.dto.response.UserVO;
import com.auth.service.RoleService;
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

/**
 * 角色管理控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
@Validated
// @Tag(name = "角色管理", description = "角色管理相关接口")
public class RoleController {

    private final RoleService roleService;

    @GetMapping
    @PreAuthorize("hasAuthority('role:read')")
    //@Operation(summary = "获取角色列表", description = "获取所有角色列表")
    public Result<List<RoleVO>> getAllRoles(
            //@Parameter(description = "状态：1-启用，0-禁用")
            @RequestParam(required = false) Integer status) {
        try {
            List<RoleVO> roles;
            if (status != null) {
                roles = roleService.getRolesByStatus(status);
            } else {
                roles = roleService.getAllRoles();
            }
            return Result.success(roles);
        } catch (Exception e) {
            log.error("获取角色列表失败", e);
            return Result.error("获取角色列表失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('role:read')")
    //@Operation(summary = "获取角色详情", description = "根据角色ID获取角色详细信息")
    public Result<RoleVO> getRoleById(
            //@Parameter(description = "角色ID", required = true)
            @PathVariable @NotBlank(message = "角色ID不能为空") String id) {
        try {
            RoleVO role = roleService.getRoleById(id);
            return Result.success(role);
        } catch (Exception e) {
            log.error("获取角色详情失败，ID：{}", id, e);
            return Result.error("获取角色详情失败：" + e.getMessage());
        }
    }

    @PostMapping
    @PreAuthorize("hasAuthority('role:create')")
    //@Operation(summary = "创建角色", description = "创建新角色")
    public Result<RoleVO> createRole(@Valid @RequestBody CreateRoleRequest request) {
        try {
            RoleVO role = roleService.createRole(request);
            return Result.successWithData("角色创建成功", role);
        } catch (Exception e) {
            log.error("创建角色失败", e);
            return Result.error("创建角色失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('role:delete')")
    //@Operation(summary = "删除角色", description = "根据角色ID删除角色")
    public Result<Void> deleteRole(
            //@Parameter(description = "角色ID", required = true)
            @PathVariable @NotBlank(message = "角色ID不能为空") String id) {
        try {
            roleService.deleteRole(id);
            return Result.successWithData("角色删除成功", null);
        } catch (Exception e) {
            log.error("删除角色失败，ID：{}", id, e);
            return Result.error("删除角色失败：" + e.getMessage());
        }
    }

    @PostMapping("/{id}/permissions")
    @PreAuthorize("hasAuthority('role:assign-permission')")
    //@Operation(summary = "分配角色权限", description = "为角色分配权限")
    public Result<Void> assignPermissions(
            //@Parameter(description = "角色ID", required = true)
            @PathVariable @NotBlank(message = "角色ID不能为空") String id,
            //@Parameter(description = "权限ID列表", required = true)
            @RequestBody List<String> permissionIds) {
        try {
            roleService.assignPermissions(id, permissionIds);
            return Result.successWithData("权限分配成功", null);
        } catch (Exception e) {
            log.error("分配权限失败，角色ID：{}，权限IDs：{}", id, permissionIds, e);
            return Result.error("分配权限失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}/permissions")
    @PreAuthorize("hasAuthority('role:read')")
    //@Operation(summary = "获取角色权限", description = "获取角色的权限列表")
    public Result<List<PermissionVO>> getRolePermissions(
            //@Parameter(description = "角色ID", required = true)
            @PathVariable @NotBlank(message = "角色ID不能为空") String id) {
        try {
            List<PermissionVO> permissions = roleService.getRolePermissions(id);
            return Result.success(permissions);
        } catch (Exception e) {
            log.error("获取角色权限失败，ID：{}", id, e);
            return Result.error("获取角色权限失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}/users")
    @PreAuthorize("hasAuthority('role:read')")
    //@Operation(summary = "获取角色用户", description = "获取角色的用户列表")
    public Result<List<UserVO>> getRoleUsers(
            //@Parameter(description = "角色ID", required = true)
            @PathVariable @NotBlank(message = "角色ID不能为空") String id) {
        try {
            List<UserVO> users = roleService.getRoleUsers(id);
            return Result.success(users);
        } catch (Exception e) {
            log.error("获取角色用户失败，ID：{}", id, e);
            return Result.error("获取角色用户失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{roleId}/users/{userId}")
    @PreAuthorize("hasAuthority('role:update')")
    //@Operation(summary = "移除角色用户", description = "从角色中移除用户")
    public Result<Void> removeUserFromRole(
            //@Parameter(description = "角色ID", required = true)
            @PathVariable @NotBlank(message = "角色ID不能为空") String roleId,
            //@Parameter(description = "用户ID", required = true)
            @PathVariable @NotBlank(message = "用户ID不能为空") String userId) {
        try {
            roleService.removeUserFromRole(roleId, userId);
            return Result.successWithData("用户移除成功", null);
        } catch (Exception e) {
            log.error("移除角色用户失败，角色ID：{}，用户ID：{}", roleId, userId, e);
            return Result.error("移除角色用户失败：" + e.getMessage());
        }
    }

    @GetMapping("/check-code")
    @PreAuthorize("hasAuthority('role:read')")
    //@Operation(summary = "检查角色编码", description = "检查角色编码是否已存在")
    public Result<Boolean> checkRoleCode(
            //@Parameter(description = "角色编码", required = true)
            @RequestParam @NotBlank(message = "角色编码不能为空") String roleCode,
            //@Parameter(description = "排除的角色ID")
            @RequestParam(required = false) String excludeId) {
        try {
            boolean exists = roleService.checkRoleCodeExists(roleCode, excludeId);
            return Result.success(exists);
        } catch (Exception e) {
            log.error("检查角色编码失败，角色编码：{}", roleCode, e);
            return Result.error("检查角色编码失败：" + e.getMessage());
        }
    }

    @GetMapping("/check-name")
    @PreAuthorize("hasAuthority('role:read')")
    //@Operation(summary = "检查角色名称", description = "检查角色名称是否已存在")
    public Result<Boolean> checkRoleName(
            //@Parameter(description = "角色名称", required = true)
            @RequestParam @NotBlank(message = "角色名称不能为空") String roleName,
            //@Parameter(description = "排除的角色ID")
            @RequestParam(required = false) String excludeId) {
        try {
            boolean exists = roleService.checkRoleNameExists(roleName, excludeId);
            return Result.success(exists);
        } catch (Exception e) {
            log.error("检查角色名称失败，角色名称：{}", roleName, e);
            return Result.error("检查角色名称失败：" + e.getMessage());
        }
    }
}