-- 注意：该页面对应的前台目录为views/material文件夹下
-- 如果你想更改到其他目录，请修改sql中component字段对应的值


-- 主菜单
INSERT INTO sys_permission(id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, description, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external)
VALUES ('176854826901701', NULL, '原料信息表', '/material/rawMaterialList', 'material/RawMaterialList', NULL, NULL, 0, NULL, '1', 0.00, 0, NULL, 1, 0, 0, 0, 0, NULL, '1', 0, 0, 'admin', '2026-01-16 15:24:29', NULL, NULL, 0);

-- 新增
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176854826901702', '176854826901701', '添加原料信息表', NULL, NULL, 0, NULL, NULL, 2, 'material:raw_material:add', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 15:24:29', NULL, NULL, 0, 0, '1', 0);

-- 编辑
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176854826901703', '176854826901701', '编辑原料信息表', NULL, NULL, 0, NULL, NULL, 2, 'material:raw_material:edit', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 15:24:29', NULL, NULL, 0, 0, '1', 0);

-- 删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176854826901704', '176854826901701', '删除原料信息表', NULL, NULL, 0, NULL, NULL, 2, 'material:raw_material:delete', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 15:24:29', NULL, NULL, 0, 0, '1', 0);

-- 批量删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176854826901705', '176854826901701', '批量删除原料信息表', NULL, NULL, 0, NULL, NULL, 2, 'material:raw_material:deleteBatch', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 15:24:29', NULL, NULL, 0, 0, '1', 0);

-- 导出excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176854826901706', '176854826901701', '导出excel_原料信息表', NULL, NULL, 0, NULL, NULL, 2, 'material:raw_material:exportXls', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 15:24:29', NULL, NULL, 0, 0, '1', 0);

-- 导入excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176854826901707', '176854826901701', '导入excel_原料信息表', NULL, NULL, 0, NULL, NULL, 2, 'material:raw_material:importExcel', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-16 15:24:29', NULL, NULL, 0, 0, '1', 0);

-- 角色授权（以 admin 角色为例，role_id 可替换）
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176854826901708', 'f6817f48af4fb3af11b9e8bf182f618b', '176854826901701', NULL, '2026-01-16 15:24:29', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176854826901709', 'f6817f48af4fb3af11b9e8bf182f618b', '176854826901702', NULL, '2026-01-16 15:24:29', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176854826901710', 'f6817f48af4fb3af11b9e8bf182f618b', '176854826901703', NULL, '2026-01-16 15:24:29', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176854826901711', 'f6817f48af4fb3af11b9e8bf182f618b', '176854826901704', NULL, '2026-01-16 15:24:29', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176854826901712', 'f6817f48af4fb3af11b9e8bf182f618b', '176854826901705', NULL, '2026-01-16 15:24:29', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176854826901713', 'f6817f48af4fb3af11b9e8bf182f618b', '176854826901706', NULL, '2026-01-16 15:24:29', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176854826901714', 'f6817f48af4fb3af11b9e8bf182f618b', '176854826901707', NULL, '2026-01-16 15:24:29', '127.0.0.1');