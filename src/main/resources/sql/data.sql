-- Active: 1752477872757@@127.0.0.1@3306@auth_db
-- 权限管理系统初始化数据
USE auth_db;

-- 插入初始权限数据
INSERT INTO sys_permission (id, permission_code, permission_name, permission_type, parent_id, path, component, icon, sort_order, status) VALUES
-- 系统管理
('1', 'system', '系统管理', 1, NULL, '/system', 'Layout', 'system', 1, 1),
('101', 'system:user', '用户管理', 1, '1', '/system/user', 'system/user/index', 'user', 1, 1),
('102', 'system:role', '角色管理', 1, '1', '/system/role', 'system/role/index', 'role', 2, 1),
('103', 'system:permission', '权限管理', 1, '1', '/system/permission', 'system/permission/index', 'permission', 3, 1),
('104', 'system:resource', '资源管理', 1, '1', '/system/resource', 'system/resource/index', 'resource', 4, 1),

-- 用户管理权限
('10101', 'user:read', '用户查询', 3, '101', NULL, NULL, NULL, 1, 1),
('10102', 'user:create', '用户新增', 3, '101', NULL, NULL, NULL, 2, 1),
('10103', 'user:update', '用户修改', 3, '101', NULL, NULL, NULL, 3, 1),
('10104', 'user:delete', '用户删除', 3, '101', NULL, NULL, NULL, 4, 1),
('10105', 'user:reset-password', '重置密码', 3, '101', NULL, NULL, NULL, 5, 1),
('10106', 'user:update-status', '更新状态', 3, '101', NULL, NULL, NULL, 6, 1),

-- 角色管理权限
('10201', 'role:read', '角色查询', 3, '102', NULL, NULL, NULL, 1, 1),
('10202', 'role:create', '角色新增', 3, '102', NULL, NULL, NULL, 2, 1),
('10203', 'role:update', '角色修改', 3, '102', NULL, NULL, NULL, 3, 1),
('10204', 'role:delete', '角色删除', 3, '102', NULL, NULL, NULL, 4, 1),
('10205', 'role:assign-permission', '分配权限', 3, '102', NULL, NULL, NULL, 5, 1),

-- 权限管理权限
('10301', 'permission:read', '权限查询', 3, '103', NULL, NULL, NULL, 1, 1),
('10302', 'permission:create', '权限新增', 3, '103', NULL, NULL, NULL, 2, 1),
('10303', 'permission:update', '权限修改', 3, '103', NULL, NULL, NULL, 3, 1),
('10304', 'permission:delete', '权限删除', 3, '103', NULL, NULL, NULL, 4, 1),

-- 资源管理权限
('10401', 'resource:read', '资源查询', 3, '104', NULL, NULL, NULL, 1, 1),
('10402', 'resource:create', '资源新增', 3, '104', NULL, NULL, NULL, 2, 1),
('10403', 'resource:update', '资源修改', 3, '104', NULL, NULL, NULL, 3, 1),
('10404', 'resource:delete', '资源删除', 3, '104', NULL, NULL, NULL, 4, 1);

-- 插入初始角色数据
INSERT INTO sys_role (id, role_code, role_name, description, status, sort_order, created_by) VALUES
('1', 'ADMIN', '系统管理员', '系统管理员，拥有所有权限', 1, 1, 'system'),
('2', 'USER_MANAGER', '用户管理员', '用户管理员，负责用户管理相关操作', 1, 2, 'system'),
('3', 'ROLE_MANAGER', '角色管理员', '角色管理员，负责角色管理相关操作', 1, 3, 'system'),
('4', 'ORDINARY_USER', '普通用户', '普通用户，只有基本查询权限', 1, 4, 'system');

-- 插入初始用户数据 (密码统一为: admin123456)
INSERT INTO sys_user (id, username, email, password, salt, real_name, status, is_admin, created_by) VALUES
('1', 'admin', 'admin@example.com', 'e10adc3949ba59abbe56e057f20f883e', 'salt123', '系统管理员', 1, 1, 'system'),
('2', 'user_manager', 'user_manager@example.com', 'e10adc3949ba59abbe56e057f20f883e', 'salt123', '用户管理员', 1, 0, 'system'),
('3', 'role_manager', 'role_manager@example.com', 'e10adc3949ba59abbe56e057f20f883e', 'salt123', '角色管理员', 1, 0, 'system'),
('4', 'ordinary_user', 'ordinary_user@example.com', 'e10adc3949ba59abbe56e057f20f883e', 'salt123', '普通用户', 1, 0, 'system');

-- 为管理员分配管理员角色
INSERT INTO sys_user_role (id, user_id, role_id, created_by) VALUES
('1', '1', '1', 'system'),
('2', '2', '2', 'system'),
('3', '3', '3', 'system'),
('4', '4', '4', 'system');

-- 为管理员角色分配所有权限
INSERT INTO sys_role_permission (id, role_id, permission_id, created_by) VALUES
-- 管理员拥有所有权限
('1', '1', '1', 'system'),
('2', '1', '101', 'system'),
('3', '1', '102', 'system'),
('4', '1', '103', 'system'),
('5', '1', '104', 'system'),
('6', '1', '10101', 'system'),
('7', '1', '10102', 'system'),
('8', '1', '10103', 'system'),
('9', '1', '10104', 'system'),
('10', '1', '10105', 'system'),
('11', '1', '10106', 'system'),
('12', '1', '10201', 'system'),
('13', '1', '10202', 'system'),
('14', '1', '10203', 'system'),
('15', '1', '10204', 'system'),
('16', '1', '10205', 'system'),
('17', '1', '10301', 'system'),
('18', '1', '10302', 'system'),
('19', '1', '10303', 'system'),
('20', '1', '10304', 'system'),
('21', '1', '10401', 'system'),
('22', '1', '10402', 'system'),
('23', '1', '10403', 'system'),
('24', '1', '10404', 'system'),

-- 用户管理员权限
('25', '2', '1', 'system'),
('26', '2', '101', 'system'),
('27', '2', '10101', 'system'),
('28', '2', '10102', 'system'),
('29', '2', '10103', 'system'),
('30', '2', '10104', 'system'),
('31', '2', '10105', 'system'),
('32', '2', '10106', 'system'),

-- 角色管理员权限
('33', '3', '1', 'system'),
('34', '3', '102', 'system'),
('35', '3', '10201', 'system'),
('36', '3', '10202', 'system'),
('37', '3', '10203', 'system'),
('38', '3', '10204', 'system'),
('39', '3', '10205', 'system'),

-- 普通用户权限
('40', '4', '1', 'system'),
('41', '4', '101', 'system'),
('42', '4', '102', 'system'),
('43', '4', '103', 'system'),
('44', '4', '104', 'system'),
('45', '4', '10101', 'system'),
('46', '4', '10201', 'system'),
('47', '4', '10301', 'system'),
('48', '4', '10401', 'system');

-- 插入系统资源数据
INSERT INTO sys_resource (id, resource_code, resource_name, resource_type, resource_url, method, description) VALUES
-- 用户管理资源
('1', 'GET_/api/users', '查询用户列表', 1, '/api/users', 'GET', '获取用户列表'),
('2', 'POST_/api/users', '创建用户', 1, '/api/users', 'POST', '创建新用户'),
('3', 'GET_/api/users/*', '查询用户详情', 1, '/api/users/*', 'GET', '获取用户详情'),
('4', 'PUT_/api/users/*', '更新用户', 1, '/api/users/*', 'PUT', '更新用户信息'),
('5', 'DELETE_/api/users/*', '删除用户', 1, '/api/users/*', 'DELETE', '删除用户'),
('6', 'POST_/api/users/*/reset-password', '重置用户密码', 1, '/api/users/*/reset-password', 'POST', '重置用户密码'),
('7', 'PUT_/api/users/*/status', '更新用户状态', 1, '/api/users/*/status', 'PUT', '更新用户状态'),

-- 角色管理资源
('8', 'GET_/api/roles', '查询角色列表', 1, '/api/roles', 'GET', '获取角色列表'),
('9', 'POST_/api/roles', '创建角色', 1, '/api/roles', 'POST', '创建新角色'),
('10', 'GET_/api/roles/*', '查询角色详情', 1, '/api/roles/*', 'GET', '获取角色详情'),
('11', 'PUT_/api/roles/*', '更新角色', 1, '/api/roles/*', 'PUT', '更新角色信息'),
('12', 'DELETE_/api/roles/*', '删除角色', 1, '/api/roles/*', 'DELETE', '删除角色'),
('13', 'POST_/api/roles/*/permissions', '分配角色权限', 1, '/api/roles/*/permissions', 'POST', '为角色分配权限'),

-- 权限管理资源
('14', 'GET_/api/permissions', '查询权限列表', 1, '/api/permissions', 'GET', '获取权限树'),
('15', 'POST_/api/permissions', '创建权限', 1, '/api/permissions', 'POST', '创建新权限'),
('16', 'PUT_/api/permissions/*', '更新权限', 1, '/api/permissions/*', 'PUT', '更新权限信息'),
('17', 'DELETE_/api/permissions/*', '删除权限', 1, '/api/permissions/*', 'DELETE', '删除权限'),

-- 资源管理资源
('18', 'GET_/api/resources', '查询资源列表', 1, '/api/resources', 'GET', '获取资源列表'),
('19', 'POST_/api/resources', '创建资源', 1, '/api/resources', 'POST', '创建新资源'),
('20', 'PUT_/api/resources/*', '更新资源', 1, '/api/resources/*', 'PUT', '更新资源信息'),
('21', 'DELETE_/api/resources/*', '删除资源', 1, '/api/resources/*', 'DELETE', '删除资源');

-- 权限与资源关联
INSERT INTO sys_permission_resource (id, permission_id, resource_id) VALUES
-- 用户权限对应资源
('1', '10101', '1'), ('2', '10101', '3'),
('3', '10102', '2'),
('4', '10103', '4'),
('5', '10104', '5'),
('6', '10105', '6'),
('7', '10106', '7'),

-- 角色权限对应资源
('8', '10201', '8'), ('9', '10201', '10'),
('10', '10202', '9'),
('11', '10203', '11'),
('12', '10204', '12'),
('13', '10205', '13'),

-- 权限管理对应资源
('14', '10301', '14'),
('15', '10302', '15'),
('16', '10303', '16'),
('17', '10304', '17'),

-- 资源管理对应资源
('18', '10401', '18'),
('19', '10402', '19'),
('20', '10403', '20'),
('21', '10404', '21');