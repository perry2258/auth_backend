package com.auth.controller;

import com.auth.common.result.Result;
import com.auth.dto.request.CreatePermissionRequest;
import com.auth.dto.response.PermissionVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

/**
 * 权限管理控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/permissions")
@RequiredArgsConstructor
@Validated
public class PermissionController {

    @GetMapping
    @PreAuthorize("hasAuthority('permission:read')")
    public Result<List<PermissionVO>> getPermissionTree() {
        try {
            // 模拟数据
            List<PermissionVO> permissions = new ArrayList<>();
            PermissionVO systemMenu = new PermissionVO();
            systemMenu.setId("1");
            systemMenu.setPermissionName("系统管理");
            systemMenu.setPermissionCode("system");
            systemMenu.setPermissionType(1);
            systemMenu.setPath("/system");
            systemMenu.setIcon("system");
            systemMenu.setSortOrder(1);
            systemMenu.setStatus(1);
            permissions.add(systemMenu);
            
            return Result.success(permissions);
        } catch (Exception e) {
            log.error("获取权限树失败", e);
            return Result.error("获取权限树失败：" + e.getMessage());
        }
    }

    @PostMapping
    @PreAuthorize("hasAuthority('permission:create')")
    public Result<PermissionVO> createPermission(@Valid @RequestBody CreatePermissionRequest request) {
        try {
            // 模拟创建权限
            PermissionVO permission = new PermissionVO();
            permission.setId("new_permission_id");
            permission.setPermissionName(request.getPermissionName());
            permission.setPermissionCode(request.getPermissionCode());
            permission.setPermissionType(request.getPermissionType());
            permission.setParentId(request.getParentId());
            permission.setPath(request.getPath());
            permission.setComponent(request.getComponent());
            permission.setIcon(request.getIcon());
            permission.setSortOrder(request.getSortOrder());
            permission.setStatus(1);
            
            return Result.successWithData("权限创建成功", permission);
        } catch (Exception e) {
            log.error("创建权限失败", e);
            return Result.error("创建权限失败：" + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('permission:update')")
    public Result<PermissionVO> updatePermission(
            @PathVariable @NotBlank(message = "权限ID不能为空") String id,
            @Valid @RequestBody CreatePermissionRequest request) {
        try {
            // 模拟更新权限
            PermissionVO permission = new PermissionVO();
            permission.setId(id);
            permission.setPermissionName(request.getPermissionName());
            permission.setPermissionCode(request.getPermissionCode());
            permission.setPermissionType(request.getPermissionType());
            permission.setParentId(request.getParentId());
            permission.setPath(request.getPath());
            permission.setComponent(request.getComponent());
            permission.setIcon(request.getIcon());
            permission.setSortOrder(request.getSortOrder());
            permission.setStatus(1);
            
            return Result.successWithData("权限更新成功", permission);
        } catch (Exception e) {
            log.error("更新权限失败，ID：{}", id, e);
            return Result.error("更新权限失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('permission:delete')")
    public Result<Void> deletePermission(
            @PathVariable @NotBlank(message = "权限ID不能为空") String id) {
        try {
            // 模拟删除权限
            return Result.successWithData("权限删除成功", null);
        } catch (Exception e) {
            log.error("删除权限失败，ID：{}", id, e);
            return Result.error("删除权限失败：" + e.getMessage());
        }
    }
}