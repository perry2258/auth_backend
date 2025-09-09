package com.auth.controller;

import com.auth.common.result.Result;
import com.auth.dto.response.ResourceVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

/**
 * 资源管理控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
@Validated
public class ResourceController {

    @GetMapping
    @PreAuthorize("hasAuthority('resource:read')")
    public Result<List<ResourceVO>> getAllResources(
            @RequestParam(required = false) Integer resourceType) {
        try {
            // 模拟数据
            List<ResourceVO> resources = new ArrayList<>();
            ResourceVO resource = new ResourceVO();
            resource.setId("1");
            resource.setResourceCode("GET_/api/users");
            resource.setResourceName("查询用户列表");
            resource.setResourceType(1);
            resource.setResourceUrl("/api/users");
            resource.setMethod("GET");
            resource.setDescription("获取用户列表");
            resources.add(resource);
            
            return Result.success(resources);
        } catch (Exception e) {
            log.error("获取资源列表失败", e);
            return Result.error("获取资源列表失败：" + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('resource:read')")
    public Result<ResourceVO> getResourceById(
            @PathVariable @NotBlank(message = "资源ID不能为空") String id) {
        try {
            // 模拟数据
            ResourceVO resource = new ResourceVO();
            resource.setId(id);
            resource.setResourceCode("GET_/api/users");
            resource.setResourceName("查询用户列表");
            resource.setResourceType(1);
            resource.setResourceUrl("/api/users");
            resource.setMethod("GET");
            resource.setDescription("获取用户列表");
            
            return Result.success(resource);
        } catch (Exception e) {
            log.error("获取资源详情失败，ID：{}", id, e);
            return Result.error("获取资源详情失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('resource:delete')")
    public Result<Void> deleteResource(
            @PathVariable @NotBlank(message = "资源ID不能为空") String id) {
        try {
            // 模拟删除资源
            return Result.successWithData("资源删除成功", null);
        } catch (Exception e) {
            log.error("删除资源失败，ID：{}", id, e);
            return Result.error("删除资源失败：" + e.getMessage());
        }
    }
}