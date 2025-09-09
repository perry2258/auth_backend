package com.auth.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 权限响应DTO
 */
@Data
public class PermissionVO {
    
    /**
     * 权限ID
     */
    private String id;
    
    /**
     * 权限编码
     */
    private String permissionCode;
    
    /**
     * 权限名称
     */
    private String permissionName;
    
    /**
     * 权限类型：1-菜单 2-按钮 3-接口
     */
    private Integer permissionType;
    
    /**
     * 权限类型描述
     */
    private String permissionTypeText;
    
    /**
     * 父权限ID
     */
    private String parentId;
    
    /**
     * 路由路径
     */
    private String path;
    
    /**
     * 组件路径
     */
    private String component;
    
    /**
     * 图标
     */
    private String icon;
    
    /**
     * 排序
     */
    private Integer sortOrder;
    
    /**
     * 状态：1-启用 0-禁用
     */
    private Integer status;
    
    /**
     * 状态描述
     */
    private String statusText;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
    
    /**
     * 子权限列表
     */
    private List<PermissionVO> children;
    
    /**
     * 关联资源列表
     */
    private List<ResourceVO> resources;
}