USE surgical_robot_support_v1;

INSERT INTO sys_user (username, password, display_name, real_name, phone, email, operator_type, status, remark)
SELECT 'admin_robot', '12345678', 'Admin', '系统管理员', '13800001001', 'admin_robot@test.com', 1, 1, '系统管理员测试账号'
WHERE NOT EXISTS (SELECT 1 FROM sys_user WHERE username = 'admin_robot');

INSERT INTO sys_user (username, password, display_name, real_name, phone, email, operator_type, status, remark)
SELECT 'surgeon_demo', '12345678', 'Surgeon', '张术者', '13800001002', 'surgeon_demo@test.com', 2, 1, '手术医生测试账号'
WHERE NOT EXISTS (SELECT 1 FROM sys_user WHERE username = 'surgeon_demo');

INSERT INTO sys_user (username, password, display_name, real_name, phone, email, operator_type, status, remark)
SELECT 'clinical_engineer_demo', '12345678', 'ClinicalEngineer', '李工程师', '13800001003', 'clinical_engineer_demo@test.com', 3, 1, '临床工程师测试账号'
WHERE NOT EXISTS (SELECT 1 FROM sys_user WHERE username = 'clinical_engineer_demo');

INSERT INTO sys_user (username, password, display_name, real_name, phone, email, operator_type, status, remark)
SELECT 'operator_demo', '12345678', 'Operator', '王操作员', '13800001004', 'operator_demo@test.com', 4, 1, '操作员测试账号'
WHERE NOT EXISTS (SELECT 1 FROM sys_user WHERE username = 'operator_demo');

INSERT INTO sys_user (username, password, display_name, real_name, phone, email, operator_type, status, remark)
SELECT 'test_engineer_demo', '12345678', 'TestEngineer', '赵测试', '13800001005', 'test_engineer_demo@test.com', 5, 1, '测试工程师测试账号'
WHERE NOT EXISTS (SELECT 1 FROM sys_user WHERE username = 'test_engineer_demo');

INSERT INTO sys_user (username, password, display_name, real_name, phone, email, operator_type, status, remark)
SELECT 'viewer_demo', '12345678', 'Viewer', '陈查看', '13800001006', 'viewer_demo@test.com', 6, 1, '查看者测试账号'
WHERE NOT EXISTS (SELECT 1 FROM sys_user WHERE username = 'viewer_demo');

INSERT INTO sys_user_role (user_id, role_id)
SELECT u.id, r.id
FROM sys_user u
JOIN sys_role r ON r.role_code = 'ADMIN'
WHERE u.username = 'admin_robot'
  AND NOT EXISTS (
      SELECT 1 FROM sys_user_role sur WHERE sur.user_id = u.id AND sur.role_id = r.id
  );

INSERT INTO sys_user_role (user_id, role_id)
SELECT u.id, r.id
FROM sys_user u
JOIN sys_role r ON r.role_code = 'SURGEON'
WHERE u.username = 'surgeon_demo'
  AND NOT EXISTS (
      SELECT 1 FROM sys_user_role sur WHERE sur.user_id = u.id AND sur.role_id = r.id
  );

INSERT INTO sys_user_role (user_id, role_id)
SELECT u.id, r.id
FROM sys_user u
JOIN sys_role r ON r.role_code = 'CLINICAL_ENGINEER'
WHERE u.username = 'clinical_engineer_demo'
  AND NOT EXISTS (
      SELECT 1 FROM sys_user_role sur WHERE sur.user_id = u.id AND sur.role_id = r.id
  );

INSERT INTO sys_user_role (user_id, role_id)
SELECT u.id, r.id
FROM sys_user u
JOIN sys_role r ON r.role_code = 'OPERATOR'
WHERE u.username = 'operator_demo'
  AND NOT EXISTS (
      SELECT 1 FROM sys_user_role sur WHERE sur.user_id = u.id AND sur.role_id = r.id
  );

INSERT INTO sys_user_role (user_id, role_id)
SELECT u.id, r.id
FROM sys_user u
JOIN sys_role r ON r.role_code = 'TEST_ENGINEER'
WHERE u.username = 'test_engineer_demo'
  AND NOT EXISTS (
      SELECT 1 FROM sys_user_role sur WHERE sur.user_id = u.id AND sur.role_id = r.id
  );

INSERT INTO sys_user_role (user_id, role_id)
SELECT u.id, r.id
FROM sys_user u
JOIN sys_role r ON r.role_code = 'VIEWER'
WHERE u.username = 'viewer_demo'
  AND NOT EXISTS (
      SELECT 1 FROM sys_user_role sur WHERE sur.user_id = u.id AND sur.role_id = r.id
  );
