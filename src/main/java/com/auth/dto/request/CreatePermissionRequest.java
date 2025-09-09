package com.auth.dto.request;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * 创建权限请求DTO
 */
@Data
public class CreatePermissionRequest {
    
    /**
     * 权限编码
     */
    @NotBlank(message = "权限编码不能为空")
    @Size(min = 2, max = 100, message = "权限编码长度必须在2-100字符之间")
    private String permissionCode;
    
    /**
     * 权限名称
     */
    @NotBlank(message = "权限名称不能为空")
    @Size(min = 2, max = 100, message = "权限名称长度必须在2-100字符之间")
    private String permissionName;
    
    /**
     * 权限类型：1-菜单 2-按钮 3-接口
     */
    private Integer permissionType;
    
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
    private Integer sortOrder = 0;
    
    /**
     * 状态：1-启用 0-禁用
     */
    private Integer status = 1;
    
    /**
     * 资源ID列表
     */
    private List<String> resourceIds;
}