# 权限管理系统 - 前端

基于Vue.js 3.x构建的现代化权限管理系统前端应用。

## 技术栈

- **框架**: Vue.js 3.x
- **构建工具**: Vite 4.x
- **UI组件库**: Element Plus 2.x
- **状态管理**: Pinia
- **路由**: Vue Router 4.x
- **HTTP客户端**: Axios
- **样式**: Sass/SCSS
- **图标**: Element Plus Icons

## 项目结构

```
frontend/
├── public/                  # 静态资源
├── src/
│   ├── api/                # API接口定义
│   │   └── index.js        # 统一API导出
│   ├── components/         # 公共组件
│   ├── layout/            # 布局组件
│   │   ├── components/    # 布局子组件
│   │   └── index.vue      # 主布局
│   ├── router/            # 路由配置
│   │   └── index.js       # 路由定义
│   ├── stores/            # Pinia状态管理
│   │   ├── app.js         # 应用状态
│   │   └── user.js        # 用户状态
│   ├── styles/            # 全局样式
│   │   ├── index.scss     # 主样式文件
│   │   └── reset.scss     # 样式重置
│   ├── utils/             # 工具函数
│   │   ├── request.js     # HTTP请求封装
│   │   └── validate.js    # 验证工具
│   ├── views/             # 页面组件
│   │   ├── system/        # 系统管理页面
│   │   ├── Dashboard.vue  # 控制台
│   │   └── Login.vue      # 登录页
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── .env.development       # 开发环境配置
├── .env.production        # 生产环境配置
├── package.json           # 项目配置
├── vite.config.js         # Vite配置
└── index.html             # HTML模板
```

## 功能特性

### 🔐 认证授权
- JWT Token认证
- 基于权限的路由守卫
- 用户信息管理
- 权限动态校验

### 🎨 用户界面
- 现代化设计风格
- 响应式布局
- 深色/浅色主题切换
- 面包屑导航
- 侧边栏菜单

### 📊 系统管理
- 用户管理（增删改查）
- 角色管理
- 权限管理
- 资源管理
- 数据统计

### 🚀 开发体验
- 热重载开发
- 自动导入组件
- TypeScript支持
- ESLint代码检查
- Prettier代码格式化

## 开始使用

### 环境要求
- Node.js >= 16.0.0
- npm >= 8.0.0 或 yarn >= 1.22.0

### 安装依赖
```bash
cd frontend
npm install
# 或者
yarn install
```

### 开发运行
```bash
npm run dev
# 或者
yarn dev
```

访问 http://localhost:3000

### 构建生产版本
```bash
npm run build
# 或者
yarn build
```

### 预览生产版本
```bash
npm run preview
# 或者
yarn preview
```

## API代理配置

开发环境下，Vite会自动将 `/api` 请求代理到后端服务器：

```javascript
// vite.config.js
server: {
  proxy: {
    '/api': {
      target: 'http://localhost:8080/auth-api',
      changeOrigin: true,
      rewrite: (path) => path.replace(/^\/api/, '/api')
    }
  }
}
```

## 环境变量

### 开发环境 (.env.development)
```env
NODE_ENV = 'development'
VITE_API_BASE_URL = '/api'
VITE_APP_TITLE = '权限管理系统'
```

### 生产环境 (.env.production)
```env
NODE_ENV = 'production'
VITE_API_BASE_URL = '/auth-api/api'
VITE_APP_TITLE = '权限管理系统'
```

## 核心功能

### 1. 用户认证
- 登录/退出
- Token自动刷新
- 用户信息获取

### 2. 权限控制
- 路由级权限控制
- 组件级权限控制
- 按钮级权限控制

### 3. 用户管理
- 用户列表查询
- 用户信息编辑
- 用户状态管理
- 角色分配

### 4. 角色管理
- 角色列表管理
- 权限分配
- 用户关联

## 主要页面

### 登录页 (`/login`)
- 用户认证
- 演示账户快速登录
- 响应式设计

### 控制台 (`/`)
- 系统概览
- 统计数据展示
- 快捷操作入口

### 用户管理 (`/system/users`)
- 用户列表
- 搜索筛选
- 用户操作（新增、编辑、删除、禁用等）

### 角色管理 (`/system/roles`)
- 角色列表
- 权限分配
- 角色操作

## 状态管理

### 用户状态 (useUserStore)
```javascript
// 主要状态
- userInfo: 用户信息
- token: 认证令牌
- permissions: 用户权限列表
- roles: 用户角色列表

// 主要方法
- login(): 用户登录
- logout(): 用户退出
- hasPermission(): 权限检查
- hasRole(): 角色检查
```

### 应用状态 (useAppStore)
```javascript
// 主要状态
- sidebar: 侧边栏状态
- theme: 主题设置
- loading: 加载状态

// 主要方法
- toggleSidebar(): 切换侧边栏
- setTheme(): 设置主题
- setLoading(): 设置加载状态
```

## 开发规范

### 代码风格
- 使用 ESLint + Prettier 进行代码格式化
- 组件使用 `<script setup>` 语法
- 样式使用 SCSS
- 遵循 Vue.js 官方风格指南

### 命名规范
- 组件：PascalCase (UserManagement.vue)
- 文件夹：kebab-case (user-management)
- 变量/函数：camelCase (getUserInfo)
- 常量：UPPER_SNAKE_CASE (API_BASE_URL)

### 目录规范
- 页面组件放在 `views/` 目录
- 公共组件放在 `components/` 目录
- 工具函数放在 `utils/` 目录
- API接口放在 `api/` 目录

## 部署说明

### 1. 构建项目
```bash
npm run build
```

### 2. 上传文件
将 `dist/` 目录中的文件上传到Web服务器

### 3. 配置代理
配置Web服务器将API请求代理到后端服务器

### Nginx配置示例
```nginx
server {
    listen 80;
    server_name your-domain.com;
    root /path/to/dist;
    index index.html;

    # 前端路由
    location / {
        try_files $uri $uri/ /index.html;
    }

    # API代理
    location /auth-api/ {
        proxy_pass http://backend-server:8080/auth-api/;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    }
}
```

## 常见问题

### 1. 开发环境API请求失败
- 检查后端服务是否启动
- 确认API代理配置是否正确
- 查看浏览器控制台错误信息

### 2. 生产环境白屏
- 检查资源路径是否正确
- 确认Web服务器配置是否支持SPA
- 查看浏览器控制台错误信息

### 3. 权限验证失败
- 检查Token是否有效
- 确认用户权限配置是否正确
- 查看网络请求是否成功

## 浏览器支持

- Chrome >= 87
- Firefox >= 78
- Safari >= 14
- Edge >= 88

## 贡献指南

1. Fork 项目
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 打开 Pull Request

## 许可证

本项目采用MIT许可证 - 查看 [LICENSE](LICENSE) 文件了解详情。