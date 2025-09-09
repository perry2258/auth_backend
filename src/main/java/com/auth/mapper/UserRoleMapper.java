package com.auth.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户角色关联Mapper接口
 */
@Mapper
public interface UserRoleMapper {
    
    /**
     * 插入用户角色关联
     */
    int insert(@Param("id") String id, @Param("userId") String userId, 
               @Param("roleId") String roleId, @Param("createdBy") String createdBy);
    
    /**
     * 批量插入用户角色关联
     */
    int batchInsert(@Param("userId") String userId, @Param("roleIds") List<String> roleIds, 
                   @Param("createdBy") String createdBy);
    
    /**
     * 根据用户ID删除关联
     */
    int deleteByUserId(String userId);
    
    /**
     * 根据角色ID删除关联
     */
    int deleteByRoleId(String roleId);
    
    /**
     * 删除指定用户角色关联
     */
    int deleteByUserIdAndRoleId(@Param("userId") String userId, @Param("roleId") String roleId);
    
    /**
     * 查询用户的角色ID列表
     */
    List<String> selectRoleIdsByUserId(String userId);
    
    /**
     * 查询角色的用户ID列表
     */
    List<String> selectUserIdsByRoleId(String roleId);
    
    /**
     * 检查用户角色关联是否存在
     */
    int checkExists(@Param("userId") String userId, @Param("roleId") String roleId);
}