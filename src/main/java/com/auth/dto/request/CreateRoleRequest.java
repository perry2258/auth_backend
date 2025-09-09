package com.auth.dto.request;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * 创建角色请求DTO
 */
@Data
public class CreateRoleRequest {
    
    /**
     * 角色编码
     */
    @NotBlank(message = "角色编码不能为空")
    @Size(min = 2, max = 50, message = "角色编码长度必须在2-50字符之间")
    @Pattern(regexp = "^[A-Z_]+$", message = "角色编码只能包含大写字母和下划线")
    private String roleCode;
    
    /**
     * 角色名称
     */
    @NotBlank(message = "角色名称不能为空")
    @Size(min = 2, max = 100, message = "角色名称长度必须在2-100字符之间")
    private String roleName;
    
    /**
     * 角色描述
     */
    @Size(max = 500, message = "角色描述长度不能超过500字符")
    private String description;
    
    /**
     * 状态：1-启用 0-禁用
     */
    private Integer status = 1;
    
    /**
     * 排序
     */
    private Integer sortOrder = 0;
    
    /**
     * 权限ID列表
     */
    private List<String> permissionIds;
}