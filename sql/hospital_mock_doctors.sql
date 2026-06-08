USE hospital_resume_v1;

-- 1. 模拟医生账号
INSERT INTO sys_user (username, password, real_name, phone, email, user_type, status, remark)
SELECT 'doctor_zhang', '12345678', '张主任', '13800000001', 'doctor_zhang@test.com', 2, 1, '内科主任医生'
WHERE NOT EXISTS (
    SELECT 1 FROM sys_user WHERE username = 'doctor_zhang'
);

INSERT INTO sys_user (username, password, real_name, phone, email, user_type, status, remark)
SELECT 'doctor_li', '12345678', '李医生', '13800000002', 'doctor_li@test.com', 2, 1, '外科主治医生'
WHERE NOT EXISTS (
    SELECT 1 FROM sys_user WHERE username = 'doctor_li'
);

INSERT INTO sys_user (username, password, real_name, phone, email, user_type, status, remark)
SELECT 'doctor_wang', '12345678', '王医生', '13800000003', 'doctor_wang@test.com', 2, 1, '儿科门诊医生'
WHERE NOT EXISTS (
    SELECT 1 FROM sys_user WHERE username = 'doctor_wang'
);

INSERT INTO sys_user (username, password, real_name, phone, email, user_type, status, remark)
SELECT 'doctor_chen', '12345678', '陈医生', '13800000004', 'doctor_chen@test.com', 2, 1, '妇产科门诊医生'
WHERE NOT EXISTS (
    SELECT 1 FROM sys_user WHERE username = 'doctor_chen'
);

-- 2. 绑定 DOCTOR 角色
INSERT INTO sys_user_role (user_id, role_id)
SELECT u.id, r.id
FROM sys_user u
JOIN sys_role r ON r.role_code = 'DOCTOR'
WHERE u.username = 'doctor_zhang'
  AND NOT EXISTS (
      SELECT 1 FROM sys_user_role sur WHERE sur.user_id = u.id AND sur.role_id = r.id
  );

INSERT INTO sys_user_role (user_id, role_id)
SELECT u.id, r.id
FROM sys_user u
JOIN sys_role r ON r.role_code = 'DOCTOR'
WHERE u.username = 'doctor_li'
  AND NOT EXISTS (
      SELECT 1 FROM sys_user_role sur WHERE sur.user_id = u.id AND sur.role_id = r.id
  );

INSERT INTO sys_user_role (user_id, role_id)
SELECT u.id, r.id
FROM sys_user u
JOIN sys_role r ON r.role_code = 'DOCTOR'
WHERE u.username = 'doctor_wang'
  AND NOT EXISTS (
      SELECT 1 FROM sys_user_role sur WHERE sur.user_id = u.id AND sur.role_id = r.id
  );

INSERT INTO sys_user_role (user_id, role_id)
SELECT u.id, r.id
FROM sys_user u
JOIN sys_role r ON r.role_code = 'DOCTOR'
WHERE u.username = 'doctor_chen'
  AND NOT EXISTS (
      SELECT 1 FROM sys_user_role sur WHERE sur.user_id = u.id AND sur.role_id = r.id
  );

-- 3. 建立医生档案
INSERT INTO doctor (user_id, department_id, doctor_code, gender, title, specialty, introduction, outpatient_status, status)
SELECT u.id, d.id, 'DOC1001', 1, '主任医师', '高血压、糖尿病、慢病管理', '长期从事内科门诊工作。', 1, 1
FROM sys_user u
JOIN department d ON d.dept_code = 'IM'
WHERE u.username = 'doctor_zhang'
  AND NOT EXISTS (
      SELECT 1 FROM doctor doc WHERE doc.user_id = u.id OR doc.doctor_code = 'DOC1001'
  );

INSERT INTO doctor (user_id, department_id, doctor_code, gender, title, specialty, introduction, outpatient_status, status)
SELECT u.id, d.id, 'DOC1002', 1, '主治医师', '普外科、创伤处理、术后复诊', '负责外科常见病门诊诊疗。', 1, 1
FROM sys_user u
JOIN department d ON d.dept_code = 'SUR'
WHERE u.username = 'doctor_li'
  AND NOT EXISTS (
      SELECT 1 FROM doctor doc WHERE doc.user_id = u.id OR doc.doctor_code = 'DOC1002'
  );

INSERT INTO doctor (user_id, department_id, doctor_code, gender, title, specialty, introduction, outpatient_status, status)
SELECT u.id, d.id, 'DOC1003', 2, '住院医师', '儿童发热、咳嗽、基础儿科门诊', '负责儿科基础门诊接诊。', 1, 1
FROM sys_user u
JOIN department d ON d.dept_code = 'PED'
WHERE u.username = 'doctor_wang'
  AND NOT EXISTS (
      SELECT 1 FROM doctor doc WHERE doc.user_id = u.id OR doc.doctor_code = 'DOC1003'
  );

INSERT INTO doctor (user_id, department_id, doctor_code, gender, title, specialty, introduction, outpatient_status, status)
SELECT u.id, d.id, 'DOC1004', 2, '副主任医师', '妇科炎症、月经问题、门诊随访', '负责妇产科门诊接诊与复诊。', 1, 1
FROM sys_user u
JOIN department d ON d.dept_code = 'OBG'
WHERE u.username = 'doctor_chen'
  AND NOT EXISTS (
      SELECT 1 FROM doctor doc WHERE doc.user_id = u.id OR doc.doctor_code = 'DOC1004'
  );

-- 4. 验证
SELECT u.id, u.username, u.real_name, d.doctor_code, d.title, d.department_id
FROM sys_user u
JOIN doctor d ON u.id = d.user_id
WHERE u.username IN ('doctor_zhang', 'doctor_li', 'doctor_wang', 'doctor_chen')
ORDER BY d.doctor_code;
