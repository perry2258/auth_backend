package com.auth.mapper;

import com.auth.entity.Resource;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 资源Mapper接口
 */
@Mapper
public interface ResourceMapper {
    
    /**
     * 插入资源
     */
    int insert(Resource resource);
    
    /**
     * 根据ID删除资源
     */
    int deleteById(String id);
    
    /**
     * 根据ID更新资源
     */
    int updateById(Resource resource);
    
    /**
     * 根据ID查询资源
     */
    Resource selectById(String id);
    
    /**
     * 根据资源编码查询资源
     */
    Resource selectByResourceCode(String resourceCode);
    
    /**
     * 查询所有资源
     */
    List<Resource> selectAll();
    
    /**
     * 根据资源类型查询资源列表
     */
    List<Resource> selectByType(Integer resourceType);
    
    /**
     * 根据权限ID查询资源列表
     */
    List<Resource> selectByPermissionId(String permissionId);
    
    /**
     * 根据URL和方法查询资源
     */
    Resource selectByUrlAndMethod(@Param("resourceUrl") String resourceUrl, @Param("method") String method);
    
    /**
     * 检查资源编码是否存在
     */
    int checkResourceCodeExists(@Param("resourceCode") String resourceCode, @Param("excludeId") String excludeId);
    
    /**
     * 分页查询资源列表
     */
    List<Resource> selectPage(@Param("resourceType") Integer resourceType, 
                             @Param("resourceName") String resourceName);
    
    /**
     * 查询资源总数
     */
    Long selectCount(@Param("resourceType") Integer resourceType, 
                    @Param("resourceName") String resourceName);
}