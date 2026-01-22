-- 注意：该页面对应的前台目录为views/furnace文件夹下
-- 如果你想更改到其他目录，请修改sql中component字段对应的值


-- 主菜单
INSERT INTO sys_permission(id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, description, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external)
VALUES ('176855766017701', NULL, '高炉信息表', '/furnace/blastFurnaceList', 'furnace/BlastFurnaceList', NULL, NULL, 0, NULL, '1', 0.00, 0, NULL, 1, 0, 0, 0, 0, NULL, '1', 0, 0, 'admin', '2026-01-16 18:01:00', NULL, NULL, 0);

-- 新增
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855766017702', '176855766017701', '添加高炉信息表', NULL, NULL, 0, NULL, NULL, 2, 'furnace:blast_furnace:add', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:01:00', NULL, NULL, 0, 0, '1', 0);

-- 编辑
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855766017703', '176855766017701', '编辑高炉信息表', NULL, NULL, 0, NULL, NULL, 2, 'furnace:blast_furnace:edit', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:01:00', NULL, NULL, 0, 0, '1', 0);

-- 删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855766017804', '176855766017701', '删除高炉信息表', NULL, NULL, 0, NULL, NULL, 2, 'furnace:blast_furnace:delete', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:01:00', NULL, NULL, 0, 0, '1', 0);

-- 批量删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855766017805', '176855766017701', '批量删除高炉信息表', NULL, NULL, 0, NULL, NULL, 2, 'furnace:blast_furnace:deleteBatch', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:01:00', NULL, NULL, 0, 0, '1', 0);

-- 导出excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855766017806', '176855766017701', '导出excel_高炉信息表', NULL, NULL, 0, NULL, NULL, 2, 'furnace:blast_furnace:exportXls', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:01:00', NULL, NULL, 0, 0, '1', 0);

-- 导入excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176855766017807', '176855766017701', '导入excel_高炉信息表', NULL, NULL, 0, NULL, NULL, 2, 'furnace:blast_furnace:importExcel', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 18:01:00', NULL, NULL, 0, 0, '1', 0);

-- 角色授权（以 admin 角色为例，role_id 可替换）
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855766017808', 'f6817f48af4fb3af11b9e8bf182f618b', '176855766017701', NULL, '2026-01-16 18:01:00', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855766017809', 'f6817f48af4fb3af11b9e8bf182f618b', '176855766017702', NULL, '2026-01-16 18:01:00', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855766017810', 'f6817f48af4fb3af11b9e8bf182f618b', '176855766017703', NULL, '2026-01-16 18:01:00', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855766017811', 'f6817f48af4fb3af11b9e8bf182f618b', '176855766017804', NULL, '2026-01-16 18:01:00', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855766017812', 'f6817f48af4fb3af11b9e8bf182f618b', '176855766017805', NULL, '2026-01-16 18:01:00', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855766017813', 'f6817f48af4fb3af11b9e8bf182f618b', '176855766017806', NULL, '2026-01-16 18:01:00', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176855766017814', 'f6817f48af4fb3af11b9e8bf182f618b', '176855766017807', NULL, '2026-01-16 18:01:00', '127.0.0.1');