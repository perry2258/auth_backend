package com.auth.mapper;

import com.auth.entity.Permission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 权限Mapper接口
 */
@Mapper
public interface PermissionMapper {
    
    /**
     * 插入权限
     */
    int insert(Permission permission);
    
    /**
     * 根据ID删除权限
     */
    int deleteById(String id);
    
    /**
     * 根据ID更新权限
     */
    int updateById(Permission permission);
    
    /**
     * 根据ID查询权限
     */
    Permission selectById(String id);
    
    /**
     * 根据权限编码查询权限
     */
    Permission selectByPermissionCode(String permissionCode);
    
    /**
     * 查询所有权限
     */
    List<Permission> selectAll();
    
    /**
     * 根据父ID查询子权限列表
     */
    List<Permission> selectByParentId(String parentId);
    
    /**
     * 根据权限类型查询权限列表
     */
    List<Permission> selectByType(Integer permissionType);
    
    /**
     * 根据状态查询权限列表
     */
    List<Permission> selectByStatus(Integer status);
    
    /**
     * 根据用户ID查询权限列表
     */
    List<Permission> selectByUserId(String userId);
    
    /**
     * 根据角色ID查询权限列表
     */
    List<Permission> selectByRoleId(String roleId);
    
    /**
     * 根据用户ID查询权限编码列表
     */
    List<String> selectPermissionCodesByUserId(String userId);
    
    /**
     * 检查权限编码是否存在
     */
    int checkPermissionCodeExists(@Param("permissionCode") String permissionCode, @Param("excludeId") String excludeId);
    
    /**
     * 查询权限树（根权限）
     */
    List<Permission> selectRootPermissions();
    
    /**
     * 查询权限及其子权限
     */
    List<Permission> selectPermissionWithChildren(String parentId);
}