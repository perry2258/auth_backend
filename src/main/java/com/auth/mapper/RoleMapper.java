package com.auth.mapper;

import com.auth.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色Mapper接口
 */
@Mapper
public interface RoleMapper {
    
    /**
     * 插入角色
     */
    int insert(Role role);
    
    /**
     * 根据ID删除角色
     */
    int deleteById(String id);
    
    /**
     * 根据ID更新角色
     */
    int updateById(Role role);
    
    /**
     * 根据ID查询角色
     */
    Role selectById(String id);
    
    /**
     * 根据角色编码查询角色
     */
    Role selectByRoleCode(String roleCode);
    
    /**
     * 查询所有角色
     */
    List<Role> selectAll();
    
    /**
     * 根据状态查询角色列表
     */
    List<Role> selectByStatus(Integer status);
    
    /**
     * 根据用户ID查询角色列表
     */
    List<Role> selectByUserId(String userId);
    
    /**
     * 检查角色编码是否存在
     */
    int checkRoleCodeExists(@Param("roleCode") String roleCode, @Param("excludeId") String excludeId);
    
    /**
     * 检查角色名称是否存在
     */
    int checkRoleNameExists(@Param("roleName") String roleName, @Param("excludeId") String excludeId);
    
    /**
     * 查询角色下的用户数量
     */
    Long selectUserCountByRoleId(String roleId);
}