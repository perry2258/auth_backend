package com.auth.mapper;

import com.auth.dto.request.UserQueryRequest;
import com.auth.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户Mapper接口
 */
@Mapper
public interface UserMapper {
    
    /**
     * 插入用户
     */
    int insert(User user);
    
    /**
     * 根据ID删除用户
     */
    int deleteById(String id);
    
    /**
     * 根据ID更新用户
     */
    int updateById(User user);
    
    /**
     * 根据ID查询用户
     */
    User selectById(String id);
    
    /**
     * 根据用户名查询用户
     */
    User selectByUsername(String username);
    
    /**
     * 根据邮箱查询用户
     */
    User selectByEmail(String email);
    
    /**
     * 根据手机号查询用户
     */
    User selectByPhone(String phone);
    
    /**
     * 分页查询用户列表
     */
    List<User> selectPage(UserQueryRequest request);
    
    /**
     * 查询用户总数
     */
    Long selectCount(UserQueryRequest request);
    
    /**
     * 根据角色ID查询用户列表
     */
    List<User> selectByRoleId(String roleId);
    
    /**
     * 检查用户名是否存在
     */
    int checkUsernameExists(@Param("username") String username, @Param("excludeId") String excludeId);
    
    /**
     * 检查邮箱是否存在
     */
    int checkEmailExists(@Param("email") String email, @Param("excludeId") String excludeId);
    
    /**
     * 检查手机号是否存在
     */
    int checkPhoneExists(@Param("phone") String phone, @Param("excludeId") String excludeId);
    
    /**
     * 更新用户状态
     */
    int updateStatus(@Param("id") String id, @Param("status") Integer status);
    
    /**
     * 重置用户密码
     */
    int updatePassword(@Param("id") String id, @Param("password") String password, @Param("salt") String salt);
    
    /**
     * 更新最后登录信息
     */
    int updateLastLogin(@Param("id") String id, @Param("loginTime") String loginTime, @Param("loginIp") String loginIp);
}