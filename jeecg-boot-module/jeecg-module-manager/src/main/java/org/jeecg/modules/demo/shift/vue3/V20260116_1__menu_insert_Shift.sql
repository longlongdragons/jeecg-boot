-- 注意：该页面对应的前台目录为views/shift文件夹下
-- 如果你想更改到其他目录，请修改sql中component字段对应的值


-- 主菜单
INSERT INTO sys_permission(id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, description, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external)
VALUES ('176855857981801', NULL, '班次信息表', '/shift/shiftList', 'shift/ShiftList', NULL, NULL, 0, NULL, '1', 0.00, 0, NULL, 1, 0, 0, 0, 0, NULL, '1', 0, 0, 'admin', '2026-01-16 18:16:19', NULL, NULL, 0);

-- 新增
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855857981802', '176855857981801', '添加班次信息表', NULL, NULL, 0, NULL, NULL, 2, 'shift:shift:add', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:16:19', NULL, NULL, 0, 0, '1', 0);

-- 编辑
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855857981803', '176855857981801', '编辑班次信息表', NULL, NULL, 0, NULL, NULL, 2, 'shift:shift:edit', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:16:19', NULL, NULL, 0, 0, '1', 0);

-- 删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855857981804', '176855857981801', '删除班次信息表', NULL, NULL, 0, NULL, NULL, 2, 'shift:shift:delete', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:16:19', NULL, NULL, 0, 0, '1', 0);

-- 批量删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855857981805', '176855857981801', '批量删除班次信息表', NULL, NULL, 0, NULL, NULL, 2, 'shift:shift:deleteBatch', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:16:19', NULL, NULL, 0, 0, '1', 0);

-- 导出excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855857981806', '176855857981801', '导出excel_班次信息表', NULL, NULL, 0, NULL, NULL, 2, 'shift:shift:exportXls', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:16:19', NULL, NULL, 0, 0, '1', 0);

-- 导入excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855857981807', '176855857981801', '导入excel_班次信息表', NULL, NULL, 0, NULL, NULL, 2, 'shift:shift:importExcel', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:16:19', NULL, NULL, 0, 0, '1', 0);

-- 角色授权（以 admin 角色为例，role_id 可替换）
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855857981808', 'f6817f48af4fb3af11b9e8bf182f618b', '176855857981801', NULL, '2026-01-16 18:16:19', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855857981809', 'f6817f48af4fb3af11b9e8bf182f618b', '176855857981802', NULL, '2026-01-16 18:16:19', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855857981810', 'f6817f48af4fb3af11b9e8bf182f618b', '176855857981803', NULL, '2026-01-16 18:16:19', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855857981811', 'f6817f48af4fb3af11b9e8bf182f618b', '176855857981804', NULL, '2026-01-16 18:16:19', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855857981812', 'f6817f48af4fb3af11b9e8bf182f618b', '176855857981805', NULL, '2026-01-16 18:16:19', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855857981813', 'f6817f48af4fb3af11b9e8bf182f618b', '176855857981806', NULL, '2026-01-16 18:16:19', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855857981914', 'f6817f48af4fb3af11b9e8bf182f618b', '176855857981807', NULL, '2026-01-16 18:16:19', '127.0.0.1');