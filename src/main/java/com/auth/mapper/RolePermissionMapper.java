package com.auth.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色权限关联Mapper接口
 */
@Mapper
public interface RolePermissionMapper {
    
    /**
     * 插入角色权限关联
     */
    int insert(@Param("id") String id, @Param("roleId") String roleId, 
               @Param("permissionId") String permissionId, @Param("createdBy") String createdBy);
    
    /**
     * 批量插入角色权限关联
     */
    int batchInsert(@Param("roleId") String roleId, @Param("permissionIds") List<String> permissionIds, 
                   @Param("createdBy") String createdBy);
    
    /**
     * 根据角色ID删除关联
     */
    int deleteByRoleId(String roleId);
    
    /**
     * 根据权限ID删除关联
     */
    int deleteByPermissionId(String permissionId);
    
    /**
     * 删除指定角色权限关联
     */
    int deleteByRoleIdAndPermissionId(@Param("roleId") String roleId, @Param("permissionId") String permissionId);
    
    /**
     * 查询角色的权限ID列表
     */
    List<String> selectPermissionIdsByRoleId(String roleId);
    
    /**
     * 查询权限的角色ID列表
     */
    List<String> selectRoleIdsByPermissionId(String permissionId);
    
    /**
     * 检查角色权限关联是否存在
     */
    int checkExists(@Param("roleId") String roleId, @Param("permissionId") String permissionId);
}