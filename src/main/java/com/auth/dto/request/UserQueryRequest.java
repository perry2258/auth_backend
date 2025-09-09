package com.auth.dto.request;

import lombok.Data;

/**
 * 用户查询请求DTO
 */
@Data
public class UserQueryRequest {
    
    /**
     * 用户名
     */
    private String username;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 手机号
     */
    private String phone;
    
    /**
     * 真实姓名
     */
    private String realName;
    
    /**
     * 状态：1-启用 0-禁用
     */
    private Integer status;
    
    /**
     * 角色ID列表
     */
    private String[] roleIds;
    
    /**
     * 创建时间开始
     */
    private String createdTimeStart;
    
    /**
     * 创建时间结束
     */
    private String createdTimeEnd;
    
    /**
     * 页码
     */
    private Integer pageNum = 1;
    
    /**
     * 页大小
     */
    private Integer pageSize = 10;
    
    /**
     * 排序字段
     */
    private String orderBy = "created_time";
    
    /**
     * 排序方向
     */
    private String orderDirection = "desc";
}