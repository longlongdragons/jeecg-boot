-- 注意：该页面对应的前台目录为views/teacher文件夹下
-- 如果你想更改到其他目录，请修改sql中component字段对应的值


-- 主菜单
INSERT INTO sys_permission(id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, description, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external)
VALUES ('176848297602801', NULL, '教师信息表', '/teacher/teacherList', 'teacher/TeacherList', NULL, NULL, 0, NULL, '1', 0.00, 0, NULL, 1, 0, 0, 0, 0, NULL, '1', 0, 0, 'admin', '2026-01-15 21:16:16', NULL, NULL, 0);

-- 新增
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176848297602902', '176848297602801', '添加教师信息表', NULL, NULL, 0, NULL, NULL, 2, 'teacher:teacher:add', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-15 21:16:16', NULL, NULL, 0, 0, '1', 0);

-- 编辑
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176848297602903', '176848297602801', '编辑教师信息表', NULL, NULL, 0, NULL, NULL, 2, 'teacher:teacher:edit', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-15 21:16:16', NULL, NULL, 0, 0, '1', 0);

-- 删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176848297602904', '176848297602801', '删除教师信息表', NULL, NULL, 0, NULL, NULL, 2, 'teacher:teacher:delete', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-15 21:16:16', NULL, NULL, 0, 0, '1', 0);

-- 批量删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176848297602905', '176848297602801', '批量删除教师信息表', NULL, NULL, 0, NULL, NULL, 2, 'teacher:teacher:deleteBatch', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-15 21:16:16', NULL, NULL, 0, 0, '1', 0);

-- 导出excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176848297602906', '176848297602801', '导出excel_教师信息表', NULL, NULL, 0, NULL, NULL, 2, 'teacher:teacher:exportXls', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-15 21:16:16', NULL, NULL, 0, 0, '1', 0);

-- 导入excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176848297602907', '176848297602801', '导入excel_教师信息表', NULL, NULL, 0, NULL, NULL, 2, 'teacher:teacher:importExcel', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-15 21:16:16', NULL, NULL, 0, 0, '1', 0);

-- 角色授权（以 admin 角色为例，role_id 可替换）
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176848297602908', 'f6817f48af4fb3af11b9e8bf182f618b', '176848297602801', NULL, '2026-01-15 21:16:16', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176848297602909', 'f6817f48af4fb3af11b9e8bf182f618b', '176848297602902', NULL, '2026-01-15 21:16:16', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176848297602910', 'f6817f48af4fb3af11b9e8bf182f618b', '176848297602903', NULL, '2026-01-15 21:16:16', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176848297602911', 'f6817f48af4fb3af11b9e8bf182f618b', '176848297602904', NULL, '2026-01-15 21:16:16', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176848297602912', 'f6817f48af4fb3af11b9e8bf182f618b', '176848297602905', NULL, '2026-01-15 21:16:16', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176848297602913', 'f6817f48af4fb3af11b9e8bf182f618b', '176848297602906', NULL, '2026-01-15 21:16:16', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176848297602914', 'f6817f48af4fb3af11b9e8bf182f618b', '176848297602907', NULL, '2026-01-15 21:16:16', '127.0.0.1');