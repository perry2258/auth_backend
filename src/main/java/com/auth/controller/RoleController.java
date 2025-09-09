package com.auth.controller;

import com.auth.common.result.Result;
import com.auth.dto.request.CreateRoleRequest;
import com.auth.dto.response.PermissionVO;
import com.auth.dto.response.RoleVO;
import com.auth.dto.response.UserVO;
import com.auth.service.RoleService;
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
public class RoleController {

    private final RoleService roleService;

    @GetMapping
    @PreAuthorize("hasAuthority('role:read')")
    public Result<List<RoleVO>> getAllRoles(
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
    public Result<RoleVO> getRoleById(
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
    public Result<Void> deleteRole(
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
    public Result<Void> assignPermissions(
            @PathVariable @NotBlank(message = "角色ID不能为空") String id,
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
    public Result<List<PermissionVO>> getRolePermissions(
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
    public Result<List<UserVO>> getRoleUsers(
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
    public Result<Void> removeUserFromRole(
            @PathVariable @NotBlank(message = "角色ID不能为空") String roleId,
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
    public Result<Boolean> checkRoleCode(
            @RequestParam @NotBlank(message = "角色编码不能为空") String roleCode,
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
    public Result<Boolean> checkRoleName(
            @RequestParam @NotBlank(message = "角色名称不能为空") String roleName,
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