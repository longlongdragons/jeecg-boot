-- 注意：该页面对应的前台目录为views/rawMaterialConsume文件夹下
-- 如果你想更改到其他目录，请修改sql中component字段对应的值


-- 主菜单
INSERT INTO sys_permission(id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, description, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external)
VALUES ('176889612385601', NULL, '原料消耗数据表', '/rawMaterialConsume/rawMaterialConsumeList', 'rawMaterialConsume/RawMaterialConsumeList', NULL, NULL, 0, NULL, '1', 0.00, 0, NULL, 1, 0, 0, 0, 0, NULL, '1', 0, 0, 'admin', '2026-01-20 16:02:03', NULL, NULL, 0);

-- 新增
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176889612385602', '176889612385601', '添加原料消耗数据表', NULL, NULL, 0, NULL, NULL, 2, 'rawMaterialConsume:raw_material_consume:add', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-20 16:02:03', NULL, NULL, 0, 0, '1', 0);

-- 编辑
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176889612385603', '176889612385601', '编辑原料消耗数据表', NULL, NULL, 0, NULL, NULL, 2, 'rawMaterialConsume:raw_material_consume:edit', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-20 16:02:03', NULL, NULL, 0, 0, '1', 0);

-- 删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176889612385604', '176889612385601', '删除原料消耗数据表', NULL, NULL, 0, NULL, NULL, 2, 'rawMaterialConsume:raw_material_consume:delete', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-20 16:02:03', NULL, NULL, 0, 0, '1', 0);

-- 批量删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176889612385605', '176889612385601', '批量删除原料消耗数据表', NULL, NULL, 0, NULL, NULL, 2, 'rawMaterialConsume:raw_material_consume:deleteBatch', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-20 16:02:03', NULL, NULL, 0, 0, '1', 0);

-- 导出excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176889612385606', '176889612385601', '导出excel_原料消耗数据表', NULL, NULL, 0, NULL, NULL, 2, 'rawMaterialConsume:raw_material_consume:exportXls', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-20 16:02:03', NULL, NULL, 0, 0, '1', 0);

-- 导入excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('176889612385607', '176889612385601', '导入excel_原料消耗数据表', NULL, NULL, 0, NULL, NULL, 2, 'rawMaterialConsume:raw_material_consume:importExcel', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-01-20 16:02:03', NULL, NULL, 0, 0, '1', 0);

-- 角色授权（以 admin 角色为例，role_id 可替换）
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176889612385608', 'f6817f48af4fb3af11b9e8bf182f618b', '176889612385601', NULL, '2026-01-20 16:02:03', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176889612385609', 'f6817f48af4fb3af11b9e8bf182f618b', '176889612385602', NULL, '2026-01-20 16:02:03', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176889612385610', 'f6817f48af4fb3af11b9e8bf182f618b', '176889612385603', NULL, '2026-01-20 16:02:03', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176889612385611', 'f6817f48af4fb3af11b9e8bf182f618b', '176889612385604', NULL, '2026-01-20 16:02:03', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176889612385612', 'f6817f48af4fb3af11b9e8bf182f618b', '176889612385605', NULL, '2026-01-20 16:02:03', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176889612385613', 'f6817f48af4fb3af11b9e8bf182f618b', '176889612385606', NULL, '2026-01-20 16:02:03', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('176889612385614', 'f6817f48af4fb3af11b9e8bf182f618b', '176889612385607', NULL, '2026-01-20 16:02:03', '127.0.0.1');