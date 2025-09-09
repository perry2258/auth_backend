# 权限管理系统

基于Spring Boot后端和Vue.js前端的企业级身份认证与授权管理平台。使用Qodersheng构建，不完整，仅供学习参考。

## 项目概述

本项目是一个完整的权限管理系统，采用现代化的技术架构，支持OIDC（OpenID Connect）协议、RBAC3权限控制模型以及完整的IAM（Identity and Access Management）身份管理功能。

### 技术栈

**后端技术栈：**
- Spring Boot 2.7+
- Spring Security 5.7+
- MyBatis 3.5+
- MySQL 8.0+
- Spring Security OAuth2 Resource Server
- Hutool工具库
- FastJSON2
- PageHelper分页插件

**前端技术栈：**
- Vue.js 3.x
- Vue Router
- Pinia 状态管理
- Element Plus UI组件库
- Axios HTTP客户端

## 项目结构

### 后端结构
```
auth_backend/
├── src/main/java/com/auth/
│   ├── AuthApplication.java          # 主启动类
│   ├── controller/                   # REST控制器层
│   │   ├── AuthController.java       # 认证控制器
│   │   ├── UserController.java       # 用户管理控制器
│   │   └── RoleController.java       # 角色管理控制器
│   ├── service/                      # 业务服务层
│   │   ├── UserService.java          # 用户服务接口
│   │   ├── RoleService.java          # 角色服务接口
│   │   └── impl/                     # 服务实现类
│   │       └── UserServiceImpl.java  # 用户服务实现
│   ├── mapper/                       # MyBatis映射器
│   │   ├── UserMapper.java           # 用户数据访问
│   │   ├── RoleMapper.java           # 角色数据访问
│   │   ├── PermissionMapper.java     # 权限数据访问
│   │   ├── ResourceMapper.java       # 资源数据访问
│   │   ├── UserRoleMapper.java       # 用户角色关联
│   │   └── RolePermissionMapper.java # 角色权限关联
│   ├── entity/                       # 实体类
│   │   ├── User.java                 # 用户实体
│   │   ├── Role.java                 # 角色实体
│   │   ├── Permission.java           # 权限实体
│   │   └── Resource.java             # 资源实体
│   ├── dto/                          # 数据传输对象
│   │   ├── request/                  # 请求DTO
│   │   │   ├── CreateUserRequest.java
│   │   │   ├── UpdateUserRequest.java
│   │   │   ├── UserQueryRequest.java
│   │   │   ├── CreateRoleRequest.java
│   │   │   └── CreatePermissionRequest.java
│   │   └── response/                 # 响应DTO
│   │       ├── UserVO.java
│   │       ├── RoleVO.java
│   │       ├── PermissionVO.java
│   │       └── ResourceVO.java
│   ├── config/                       # 配置类
│   │   └── SecurityConfig.java       # Spring Security配置
│   ├── security/                     # 安全相关
│   │   ├── JwtAuthenticationConverter.java    # JWT认证转换器
│   │   ├── JwtAuthenticationEntryPoint.java   # JWT认证入口点
│   │   └── JwtAccessDeniedHandler.java        # JWT访问拒绝处理器
│   └── common/                       # 公共类
│       └── result/                   # 响应结果封装
│           ├── Result.java           # 统一响应结果
│           └── PageResult.java       # 分页结果
├── src/main/resources/
│   ├── application.yml               # 应用配置
│   ├── mapper/                       # MyBatis映射文件
│   │   └── UserMapper.xml            # 用户映射文件
│   └── sql/                          # 数据库脚本
│       ├── schema.sql                # 建表脚本
│       └── data.sql                  # 初始数据
└── pom.xml                          # Maven配置
```

## 核心功能

### 用户管理
- ✅ 用户CRUD操作
- ✅ 用户状态管理（启用/禁用）
- ✅ 密码重置
- ✅ 用户角色分配
- ✅ 用户权限查询
- ✅ 分页查询用户列表

### 角色管理  
- ✅ 角色CRUD操作
- ✅ 角色权限分配
- ✅ 角色用户管理
- ✅ 角色唯一性校验

### 权限管理
- ✅ 权限树结构管理
- ✅ 权限类型支持（菜单、按钮、接口）
- ✅ 权限资源关联

### 安全认证
- ✅ Spring Security集成
- ✅ JWT Token支持
- ✅ OIDC协议支持
- ✅ 基于注解的权限控制
- ✅ 统一异常处理

### 数据访问
- ✅ MyBatis集成
- ✅ 分页查询支持
- ✅ 事务管理
- ✅ 数据库连接池配置

## 已完成的开发任务

- ✅ **任务1**: 创建后端项目基础结构和配置文件
- ✅ **任务2**: 创建数据库表结构SQL脚本
- ✅ **任务3**: 创建后端实体类(Entity)和DTO类
- ✅ **任务4**: 创建MyBatis映射器(Mapper)接口和XML
- ✅ **任务5**: 创建业务服务层(Service)实现
- ✅ **任务6**: 创建REST控制器(Controller)层
- ✅ **任务7**: 配置Spring Security和OIDC支持

## 待完成的开发任务

- ⏳ **任务8**: 创建前端项目基础结构
- ⏳ **任务9**: 创建前端API服务和状态管理
- ⏳ **任务10**: 创建前端UI组件和页面

## 数据库设计

### 核心表结构
- `sys_user` - 用户表
- `sys_role` - 角色表  
- `sys_permission` - 权限表
- `sys_resource` - 资源表
- `sys_user_role` - 用户角色关联表
- `sys_role_permission` - 角色权限关联表
- `sys_permission_resource` - 权限资源关联表
- `sys_operation_log` - 操作日志表
- `sys_login_log` - 登录日志表

### 初始数据
系统预置了管理员账户和基础权限数据：
- 管理员用户：admin/admin123456
- 基础角色：系统管理员、用户管理员、角色管理员、普通用户
- 完整的权限树结构

## API接口

### 认证接口
- `GET /api/auth/user-info` - 获取当前用户信息
- `POST /api/auth/logout` - 用户退出
- `GET /api/auth/check-token` - 检查Token有效性

### 用户管理接口
- `GET /api/users` - 分页查询用户列表
- `GET /api/users/{id}` - 获取用户详情
- `POST /api/users` - 创建用户
- `PUT /api/users/{id}` - 更新用户
- `DELETE /api/users/{id}` - 删除用户
- `PUT /api/users/{id}/status` - 更新用户状态
- `POST /api/users/{id}/reset-password` - 重置密码
- `POST /api/users/{id}/roles` - 分配用户角色
- `GET /api/users/{id}/roles` - 获取用户角色
- `GET /api/users/{id}/permissions` - 获取用户权限

### 角色管理接口
- `GET /api/roles` - 获取角色列表
- `GET /api/roles/{id}` - 获取角色详情
- `POST /api/roles` - 创建角色
- `DELETE /api/roles/{id}` - 删除角色
- `POST /api/roles/{id}/permissions` - 分配角色权限
- `GET /api/roles/{id}/permissions` - 获取角色权限
- `GET /api/roles/{id}/users` - 获取角色用户

## 快速开始

### 环境要求
- JDK 8+
- Maven 3.6+
- MySQL 8.0+
- Redis (可选)

### 启动步骤

1. **克隆项目**
```bash
cd auth_backend
```

2. **配置数据库**
```bash
# 创建数据库
mysql -u root -p < src/main/resources/sql/schema.sql

# 导入初始数据
mysql -u root -p auth_system < src/main/resources/sql/data.sql
```

3. **修改配置**
编辑 `src/main/resources/application.yml`，修改数据库连接信息：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/auth_system
    username: your_username
    password: your_password
```

4. **启动应用**
```bash
mvn spring-boot:run
```

5. **验证启动**
访问 http://localhost:8080/auth-api/api/auth/check-token

### 测试账户
- 管理员：admin / admin123456
- 用户管理员：user_manager / admin123456  
- 角色管理员：role_manager / admin123456
- 普通用户：ordinary_user / admin123456

## 技术特性

### 安全特性
- JWT Token认证
- RBAC权限控制
- API接口权限校验
- CORS跨域支持
- 密码加密存储

### 性能优化
- 分页查询支持
- 数据库连接池
- Redis缓存支持（可选）
- SQL查询优化

### 代码质量
- 统一异常处理
- 参数验证
- 日志记录
- 代码注释完整

## 后续开发计划

1. 完成前端Vue.js项目开发
2. 集成真实的OIDC提供商（如Keycloak）
3. 添加操作日志功能
4. 添加数据权限控制
5. 完善单元测试
6. 添加Docker支持

## 贡献指南

欢迎提交Issue和Pull Request来完善这个项目！

## 许可证

本项目采用MIT许可证。