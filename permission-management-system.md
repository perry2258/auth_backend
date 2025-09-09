# 权限管理系统设计文档

## 概述

权限管理系统是一个基于Vue.js前端和Java Spring Boot后端的企业级身份认证与授权管理平台。系统采用现代化的技术架构，支持OIDC（OpenID Connect）协议、RBAC3权限控制模型以及完整的IAM（Identity and Access Management）身份管理功能。

### 核心功能
- 用户身份管理和认证
- 基于角色的访问控制（RBAC3）
- OIDC协议支持
- 权限集中管理
- 系统资源访问控制
- 审计日志和合规性

### 技术栈
**前端技术栈：**
- Vue.js 3.x
- Vue Router
- Vuex/Pinia 状态管理
- Element Plus UI组件库
- Axios HTTP客户端

**后端技术栈：**
- Spring Boot 2.7+
- Spring Security 5.7+
- MyBatis 3.5+
- MySQL 8.0+
- Spring Security OAuth2 Resource Server

## 系统架构

### 整体架构设计

```mermaid
graph TB
    subgraph "客户端层"
        A[Vue.js前端应用] --> B[用户管理界面]
        A --> C[角色管理界面]
        A --> D[权限管理界面]
        A --> E[资源管理界面]
    end
    
    subgraph "网关层"
        F[API Gateway]
        G[身份认证服务]
    end
    
    subgraph "业务服务层"
        H[用户服务]
        I[角色服务]
        J[权限服务]
        K[资源服务]
        L[审计服务]
    end
    
    subgraph "数据访问层"
        M[MyBatis数据访问]
        N[缓存层Redis]
    end
    
    subgraph "数据存储层"
        O[MySQL数据库]
        P[日志存储]
    end
    
    A --> F
    F --> G
    G --> H
    G --> I
    G --> J
    G --> K
    H --> M
    I --> M
    J --> M
    K --> M
    L --> P
    M --> O
    H --> N
    I --> N
    J --> N
```

### 前端架构

#### 组件层次结构

```mermaid
graph TD
    A[App.vue] --> B[Layout布局组件]
    B --> C[Header组件]
    B --> D[Sidebar组件]
    B --> E[Main内容区]
    
    C --> F[用户信息组件]
    C --> G[导航菜单组件]
    
    D --> H[侧边菜单组件]
    
    E --> I[用户管理页面]
    E --> J[角色管理页面]
    E --> K[权限管理页面]
    E --> L[资源管理页面]
    
    I --> M[用户列表组件]
    I --> N[用户表单组件]
    
    J --> O[角色列表组件]
    J --> P[角色表单组件]
    
    K --> Q[权限树组件]
    K --> R[权限分配组件]
    
    L --> S[资源树组件]
    L --> T[资源表单组件]
```

#### 路由设计

| 路径 | 组件 | 描述 | 权限要求 |
|------|------|------|----------|
| `/` | Dashboard | 主控制台 | user:read |
| `/users` | UserManagement | 用户管理 | user:read |
| `/users/create` | UserForm | 创建用户 | user:create |
| `/users/:id/edit` | UserForm | 编辑用户 | user:update |
| `/roles` | RoleManagement | 角色管理 | role:read |
| `/roles/create` | RoleForm | 创建角色 | role:create |
| `/roles/:id/edit` | RoleForm | 编辑角色 | role:update |
| `/permissions` | PermissionManagement | 权限管理 | permission:read |
| `/resources` | ResourceManagement | 资源管理 | resource:read |

#### 状态管理策略

**Pinia Store结构：**

```typescript
// User Store
interface UserState {
  currentUser: User | null
  userList: User[]
  pagination: Pagination
  loading: boolean
}

// Role Store  
interface RoleState {
  roleList: Role[]
  rolePermissions: Map<string, Permission[]>
  loading: boolean
}

// Permission Store
interface PermissionState {
  permissionTree: PermissionNode[]
  userPermissions: Permission[]
  loading: boolean
}
```

#### API集成层

**API服务设计：**

```typescript
// 用户API服务
class UserApiService {
  async getUsers(params: UserQueryParams): Promise<PageResult<User>>
  async createUser(user: CreateUserRequest): Promise<User>
  async updateUser(id: string, user: UpdateUserRequest): Promise<User>
  async deleteUser(id: string): Promise<void>
  async resetPassword(id: string): Promise<void>
}

// 角色API服务
class RoleApiService {
  async getRoles(): Promise<Role[]>
  async createRole(role: CreateRoleRequest): Promise<Role>
  async updateRole(id: string, role: UpdateRoleRequest): Promise<Role>
  async deleteRole(id: string): Promise<void>
  async assignPermissions(roleId: string, permissionIds: string[]): Promise<void>
}
```

### 后端架构

#### API端点参考

**用户管理API：**

| 方法 | 端点 | 描述 | 权限 |
|------|------|------|------|
| GET | `/api/users` | 获取用户列表 | user:read |
| POST | `/api/users` | 创建用户 | user:create |
| GET | `/api/users/{id}` | 获取用户详情 | user:read |
| PUT | `/api/users/{id}` | 更新用户 | user:update |
| DELETE | `/api/users/{id}` | 删除用户 | user:delete |
| POST | `/api/users/{id}/reset-password` | 重置密码 | user:reset-password |
| PUT | `/api/users/{id}/status` | 更新用户状态 | user:update-status |

**角色管理API：**

| 方法 | 端点 | 描述 | 权限 |
|------|------|------|------|
| GET | `/api/roles` | 获取角色列表 | role:read |
| POST | `/api/roles` | 创建角色 | role:create |
| GET | `/api/roles/{id}` | 获取角色详情 | role:read |
| PUT | `/api/roles/{id}` | 更新角色 | role:update |
| DELETE | `/api/roles/{id}` | 删除角色 | role:delete |
| POST | `/api/roles/{id}/permissions` | 分配权限 | role:assign-permission |

**权限管理API：**

| 方法 | 端点 | 描述 | 权限 |
|------|------|------|------|
| GET | `/api/permissions` | 获取权限树 | permission:read |
| POST | `/api/permissions` | 创建权限 | permission:create |
| PUT | `/api/permissions/{id}` | 更新权限 | permission:update |
| DELETE | `/api/permissions/{id}` | 删除权限 | permission:delete |

#### 数据模型设计

**核心实体模型：**

```sql
-- 用户表
CREATE TABLE sys_user (
    id VARCHAR(32) PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    password VARCHAR(255) NOT NULL,
    salt VARCHAR(32),
    real_name VARCHAR(50),
    avatar VARCHAR(255),
    status TINYINT DEFAULT 1 COMMENT '1:启用 0:禁用',
    last_login_time DATETIME,
    last_login_ip VARCHAR(50),
    is_admin TINYINT DEFAULT 0,
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by VARCHAR(32),
    updated_by VARCHAR(32)
);

-- 角色表
CREATE TABLE sys_role (
    id VARCHAR(32) PRIMARY KEY,
    role_code VARCHAR(50) UNIQUE NOT NULL,
    role_name VARCHAR(100) NOT NULL,
    description TEXT,
    status TINYINT DEFAULT 1,
    sort_order INT DEFAULT 0,
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_by VARCHAR(32),
    updated_by VARCHAR(32)
);

-- 权限表
CREATE TABLE sys_permission (
    id VARCHAR(32) PRIMARY KEY,
    permission_code VARCHAR(100) UNIQUE NOT NULL,
    permission_name VARCHAR(100) NOT NULL,
    permission_type TINYINT COMMENT '1:菜单 2:按钮 3:接口',
    parent_id VARCHAR(32),
    path VARCHAR(255),
    component VARCHAR(255),
    icon VARCHAR(50),
    sort_order INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 用户角色关联表
CREATE TABLE sys_user_role (
    id VARCHAR(32) PRIMARY KEY,
    user_id VARCHAR(32) NOT NULL,
    role_id VARCHAR(32) NOT NULL,
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(32),
    UNIQUE KEY uk_user_role (user_id, role_id)
);

-- 角色权限关联表
CREATE TABLE sys_role_permission (
    id VARCHAR(32) PRIMARY KEY,
    role_id VARCHAR(32) NOT NULL,
    permission_id VARCHAR(32) NOT NULL,
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(32),
    UNIQUE KEY uk_role_permission (role_id, permission_id)
);

-- 资源表
CREATE TABLE sys_resource (
    id VARCHAR(32) PRIMARY KEY,
    resource_code VARCHAR(100) UNIQUE NOT NULL,
    resource_name VARCHAR(100) NOT NULL,
    resource_type TINYINT COMMENT '1:URL 2:方法 3:数据',
    resource_url VARCHAR(255),
    method VARCHAR(10),
    description TEXT,
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 权限资源关联表
CREATE TABLE sys_permission_resource (
    id VARCHAR(32) PRIMARY KEY,
    permission_id VARCHAR(32) NOT NULL,
    resource_id VARCHAR(32) NOT NULL,
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_permission_resource (permission_id, resource_id)
);
```

#### 业务逻辑层架构

**用户管理服务：**

```java
@Service
public class UserService {
    
    // 用户CRUD操作
    public PageResult<UserVO> getUsers(UserQueryDTO queryDTO)
    public UserVO createUser(CreateUserDTO createDTO)
    public UserVO updateUser(String userId, UpdateUserDTO updateDTO)
    public void deleteUser(String userId)
    
    // 用户状态管理
    public void enableUser(String userId)
    public void disableUser(String userId)
    public void resetPassword(String userId)
    
    // 用户角色管理
    public void assignRoles(String userId, List<String> roleIds)
    public List<RoleVO> getUserRoles(String userId)
    
    // 用户权限查询
    public Set<String> getUserPermissions(String userId)
    public boolean hasPermission(String userId, String permission)
}
```

**角色管理服务：**

```java
@Service
public class RoleService {
    
    // 角色CRUD操作
    public List<RoleVO> getAllRoles()
    public RoleVO createRole(CreateRoleDTO createDTO)
    public RoleVO updateRole(String roleId, UpdateRoleDTO updateDTO)
    public void deleteRole(String roleId)
    
    // 角色权限管理
    public void assignPermissions(String roleId, List<String> permissionIds)
    public List<PermissionVO> getRolePermissions(String roleId)
    
    // 角色用户管理
    public List<UserVO> getRoleUsers(String roleId)
    public void removeUserFromRole(String roleId, String userId)
}
```

**权限管理服务：**

```java
@Service
public class PermissionService {
    
    // 权限树管理
    public List<PermissionTreeVO> getPermissionTree()
    public List<PermissionVO> getAllPermissions()
    
    // 权限CRUD操作
    public PermissionVO createPermission(CreatePermissionDTO createDTO)
    public PermissionVO updatePermission(String permissionId, UpdatePermissionDTO updateDTO)
    public void deletePermission(String permissionId)
    
    // 权限资源管理
    public void assignResources(String permissionId, List<String> resourceIds)
    public List<ResourceVO> getPermissionResources(String permissionId)
}
```

#### Spring Security集成

**安全配置：**

```java
@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.oauth2ResourceServer(oauth2 -> oauth2
            .jwt(jwt -> jwt
                .jwtAuthenticationConverter(jwtAuthenticationConverter())
            )
        )
        .authorizeHttpRequests(authz -> authz
            .requestMatchers("/api/auth/**").permitAll()
            .requestMatchers(HttpMethod.GET, "/api/users").hasAuthority("user:read")
            .requestMatchers(HttpMethod.POST, "/api/users").hasAuthority("user:create")
            .requestMatchers(HttpMethod.PUT, "/api/users/**").hasAuthority("user:update")
            .requestMatchers(HttpMethod.DELETE, "/api/users/**").hasAuthority("user:delete")
            .anyRequest().authenticated()
        );
        return http.build();
    }
    
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter authoritiesConverter = 
            new JwtGrantedAuthoritiesConverter();
        authoritiesConverter.setAuthorityPrefix("");
        authoritiesConverter.setAuthoritiesClaimName("permissions");
        
        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);
        return converter;
    }
}
```

#### OIDC支持实现

**OIDC配置：**

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: http://localhost:8080/auth/realms/master
          jwk-set-uri: http://localhost:8080/auth/realms/master/protocol/openid-connect/certs
```

**自定义JWT解析器：**

```java
@Component
public class CustomJwtDecoder {
    
    public Authentication decodeJwt(String token) {
        // 解析JWT Token
        // 提取用户信息和权限
        // 构建Authentication对象
        return authentication;
    }
    
    public Set<String> extractPermissions(Jwt jwt) {
        // 从JWT中提取权限信息
        // 查询用户角色和权限
        return permissions;
    }
}
```

## 数据流设计

### 用户认证流程

```mermaid
sequenceDiagram
    participant U as 用户
    participant F as Vue前端
    participant G as API网关
    participant A as 认证服务
    participant D as 数据库
    
    U->>F: 输入用户名密码
    F->>G: POST /api/auth/login
    G->>A: 验证用户凭据
    A->>D: 查询用户信息
    D-->>A: 返回用户数据
    A->>A: 生成JWT Token
    A-->>G: 返回Token和用户信息
    G-->>F: 返回认证结果
    F->>F: 存储Token到localStorage
    F-->>U: 跳转到主界面
```

### 权限验证流程

```mermaid
sequenceDiagram
    participant F as Vue前端
    participant G as API网关
    participant S as 权限服务
    participant C as 缓存
    participant D as 数据库
    
    F->>G: 请求API (携带JWT)
    G->>G: 验证JWT有效性
    G->>S: 检查API权限
    S->>C: 查询用户权限缓存
    alt 缓存命中
        C-->>S: 返回权限列表
    else 缓存未命中
        S->>D: 查询用户角色权限
        D-->>S: 返回权限数据
        S->>C: 更新权限缓存
    end
    S-->>G: 返回权限验证结果
    alt 有权限
        G->>G: 转发请求到业务服务
        G-->>F: 返回业务数据
    else 无权限
        G-->>F: 返回403错误
    end
```

## 核心功能设计

### 用户管理功能

**用户列表界面设计：**

```typescript
interface UserListComponent {
  // 数据结构
  users: User[]
  pagination: {
    current: number
    pageSize: number
    total: number
  }
  filters: {
    username: string
    email: string
    status: number
    roleIds: string[]
  }
  
  // 方法
  loadUsers(): Promise<void>
  handleSearch(): void
  handleCreate(): void
  handleEdit(user: User): void
  handleDelete(user: User): void
  handleResetPassword(user: User): void
  handleStatusChange(user: User): void
}
```

**用户表单组件：**

```typescript
interface UserFormComponent {
  // 表单数据
  form: {
    username: string
    email: string
    phone: string
    realName: string
    roleIds: string[]
    status: number
  }
  
  // 验证规则
  rules: FormRules
  
  // 可选角色列表
  availableRoles: Role[]
  
  // 方法
  handleSubmit(): Promise<void>
  handleCancel(): void
  loadRoles(): Promise<void>
  validateForm(): boolean
}
```

### 角色管理功能

**角色权限分配界面：**

```typescript
interface RolePermissionComponent {
  // 权限树数据
  permissionTree: PermissionTreeNode[]
  
  // 当前角色已分配权限
  assignedPermissions: string[]
  
  // 选中的权限节点
  checkedKeys: string[]
  
  // 方法
  loadPermissionTree(): Promise<void>
  loadRolePermissions(roleId: string): Promise<void>
  handlePermissionChange(): void
  handleSave(): Promise<void>
}
```

### 权限管理功能

**权限树组件设计：**

```typescript
interface PermissionTreeComponent {
  // 树形数据
  treeData: PermissionTreeNode[]
  
  // 当前选中节点
  selectedNode: PermissionTreeNode | null
  
  // 展开的节点
  expandedKeys: string[]
  
  // 方法
  loadPermissionTree(): Promise<void>
  handleNodeSelect(node: PermissionTreeNode): void
  handleNodeExpand(node: PermissionTreeNode): void
  handleAddChild(parentNode: PermissionTreeNode): void
  handleEdit(node: PermissionTreeNode): void
  handleDelete(node: PermissionTreeNode): void
}
```

## 开发实施指南

### 前端实施要点

**项目初始化：**
```bash
# 在 auth_frontend 目录中
npm create vue@latest .
npm install element-plus
npm install @element-plus/icons-vue
npm install axios
npm install pinia
npm install vue-router@4
```

**目录结构建议：**
```
auth_frontend/
├── src/
│   ├── components/          # 可复用组件
│   │   ├── layout/         # 布局组件
│   │   ├── user/           # 用户相关组件
│   │   ├── role/           # 角色相关组件
│   │   └── permission/     # 权限相关组件
│   ├── views/              # 页面组件
│   │   ├── UserManagement.vue
│   │   ├── RoleManagement.vue
│   │   └── PermissionManagement.vue
│   ├── stores/             # Pinia状态管理
│   ├── api/                # API服务
│   ├── utils/              # 工具函数
│   └── router/             # 路由配置
```

### 后端实施要点

**项目初始化依赖：**
```xml
<!-- 在 auth_backend 的 pom.xml 中添加 -->
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-security</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-oauth2-resource-server</artifactId>
    </dependency>
    <dependency>
        <groupId>org.mybatis.spring.boot</groupId>
        <artifactId>mybatis-spring-boot-starter</artifactId>
        <version>3.0.0</version>
    </dependency>
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <scope>runtime</scope>
    </dependency>
</dependencies>
```

**数据库配置：**
```yaml
# application.yml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/auth_system?useUnicode=true&characterEncoding=utf8&serverTimezone=UTC
    username: root
    password: Tmt@123456
    driver-class-name: com.mysql.cj.jdbc.Driver
  
mybatis:
  mapper-locations: classpath:mapper/*.xml
  type-aliases-package: com.auth.entity
  configuration:
    map-underscore-to-camel-case: true
```

**包结构建议：**
```
auth_backend/src/main/java/
├── com.auth/
│   ├── controller/         # REST控制器
│   │   ├── UserController.java
│   │   ├── RoleController.java
│   │   └── PermissionController.java
│   ├── service/            # 业务服务层
│   │   ├── UserService.java
│   │   ├── RoleService.java
│   │   └── PermissionService.java
│   ├── mapper/             # MyBatis映射器
│   │   ├── UserMapper.java
│   │   ├── RoleMapper.java
│   │   └── PermissionMapper.java
│   ├── entity/             # 实体类
│   │   ├── User.java
│   │   ├── Role.java
│   │   └── Permission.java
│   ├── dto/                # 数据传输对象
│   ├── config/             # 配置类
│   │   ├── SecurityConfig.java
│   │   └── MyBatisConfig.java
│   └── AuthApplication.java
```

## 测试策略

### 前端测试

**单元测试：**
- 使用Jest + Vue Test Utils
- 组件渲染测试
- 用户交互测试
- API调用模拟测试

**集成测试：**
- 使用Cypress
- 端到端用户流程测试
- 权限验证测试
- 表单提交测试

**测试用例示例：**

```typescript
// 用户列表组件测试
describe('UserList Component', () => {
  test('应该正确渲染用户列表', async () => {
    const wrapper = mount(UserList)
    await wrapper.vm.loadUsers()
    expect(wrapper.findAll('.user-row')).toHaveLength(mockUsers.length)
  })
  
  test('应该支持用户搜索功能', async () => {
    const wrapper = mount(UserList)
    await wrapper.find('input[name="username"]').setValue('test')
    await wrapper.find('.search-btn').trigger('click')
    expect(wrapper.vm.loadUsers).toHaveBeenCalledWith({ username: 'test' })
  })
})
```

### 后端测试

**单元测试：**
- 使用JUnit 5 + Mockito
- Service层业务逻辑测试
- Repository层数据访问测试
- 权限验证逻辑测试

**集成测试：**
- 使用SpringBootTest
- API端点测试
- 数据库集成测试
- 安全认证测试

**测试用例示例：**

```java
@SpringBootTest
@AutoConfigureTestDatabase
class UserServiceTest {
    
    @Test
    void shouldCreateUserSuccessfully() {
        // Given
        CreateUserDTO createDTO = new CreateUserDTO();
        createDTO.setUsername("testuser");
        createDTO.setEmail("test@example.com");
        
        // When
        UserVO result = userService.createUser(createDTO);
        
        // Then
        assertThat(result.getUsername()).isEqualTo("testuser");
        assertThat(result.getEmail()).isEqualTo("test@example.com");
    }
    
    @Test
    void shouldThrowExceptionWhenUsernameExists() {
        // Given
        CreateUserDTO createDTO = new CreateUserDTO();
        createDTO.setUsername("existinguser");
        
        // When & Then
        assertThrows(UsernameExistsException.class, 
            () -> userService.createUser(createDTO));
    }
}
```

**API集成测试：**

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestDatabase
class UserControllerIntegrationTest {
    
    @Test
    @WithMockUser(authorities = {"user:read"})
    void shouldReturnUserList() throws Exception {
        mockMvc.perform(get("/api/users"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data").isArray())
            .andExpect(jsonPath("$.success").value(true));
    }
    
    @Test
    @WithMockUser(authorities = {"user:create"})
    void shouldCreateUserSuccessfully() throws Exception {
        String userJson = """
            {
                "username": "newuser",
                "email": "newuser@example.com",
                "realName": "New User"
            }
            """;
            
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.data.username").value("newuser"));
    }
}
```