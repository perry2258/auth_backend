package com.auth.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 资源实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class Resource {
    
    /**
     * 资源ID
     */
    private String id;
    
    /**
     * 资源编码
     */
    private String resourceCode;
    
    /**
     * 资源名称
     */
    private String resourceName;
    
    /**
     * 资源类型：1-URL 2-方法 3-数据
     */
    private Integer resourceType;
    
    /**
     * 资源URL
     */
    private String resourceUrl;
    
    /**
     * HTTP方法
     */
    private String method;
    
    /**
     * 资源描述
     */
    private String description;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;
}