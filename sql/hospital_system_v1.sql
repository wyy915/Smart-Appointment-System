-- Smart Outpatient Hospital Management System
-- V1 minimal database design for a resume project
-- Database: MySQL 8.x / 5.7+
--
-- Covered modules:
-- 1. Login and role-based access
-- 2. Department management
-- 3. Doctor management
-- 4. Patient management
-- 5. Doctor schedule
-- 6. Appointment registration
-- 7. Outpatient billing
-- 8. Simplified medical record
-- 9. Report views
--
-- V1 simplification note:
-- Permission control is simplified to role-based control.
-- Therefore V1 only keeps sys_user / sys_role / sys_user_role,
-- and does not split a fine-grained permission table yet.

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

CREATE DATABASE IF NOT EXISTS hospital_resume_v1
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE hospital_resume_v1;

DROP VIEW IF EXISTS v_report_doctor_visit_stats;
DROP VIEW IF EXISTS v_report_department_revenue_stats;
DROP VIEW IF EXISTS v_report_daily_appointment_stats;

DROP TABLE IF EXISTS sys_operation_log;
DROP TABLE IF EXISTS medical_record;
DROP TABLE IF EXISTS payment_record;
DROP TABLE IF EXISTS charge_order;
DROP TABLE IF EXISTS appointment;
DROP TABLE IF EXISTS doctor_schedule;
DROP TABLE IF EXISTS patient;
DROP TABLE IF EXISTS doctor;
DROP TABLE IF EXISTS department;
DROP TABLE IF EXISTS sys_user_role;
DROP TABLE IF EXISTS sys_role;
DROP TABLE IF EXISTS sys_user;

CREATE TABLE sys_user (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    username VARCHAR(50) NOT NULL COMMENT 'Login username',
    password VARCHAR(100) NOT NULL COMMENT 'Password hash, recommended BCrypt',
    real_name VARCHAR(50) NOT NULL COMMENT 'Real name',
    phone VARCHAR(20) DEFAULT NULL COMMENT 'Phone number',
    email VARCHAR(100) DEFAULT NULL COMMENT 'Email',
    user_type TINYINT NOT NULL DEFAULT 1 COMMENT '1-admin 2-doctor 3-nurse 4-cashier 5-patient',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-enabled 0-disabled',
    last_login_time DATETIME DEFAULT NULL COMMENT 'Last login time',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_sys_user_username (username),
    UNIQUE KEY uk_sys_user_phone (phone)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='System user table';

CREATE TABLE sys_role (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    role_code VARCHAR(50) NOT NULL COMMENT 'Role code',
    role_name VARCHAR(50) NOT NULL COMMENT 'Role name',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-enabled 0-disabled',
    sort_num INT NOT NULL DEFAULT 0 COMMENT 'Sort number',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_sys_role_code (role_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Role table';

CREATE TABLE sys_user_role (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    user_id BIGINT UNSIGNED NOT NULL COMMENT 'User id',
    role_id BIGINT UNSIGNED NOT NULL COMMENT 'Role id',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_sys_user_role_user_role (user_id, role_id),
    KEY idx_sys_user_role_role_id (role_id),
    CONSTRAINT fk_sys_user_role_user FOREIGN KEY (user_id) REFERENCES sys_user (id),
    CONSTRAINT fk_sys_user_role_role FOREIGN KEY (role_id) REFERENCES sys_role (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='User-role relation table';

CREATE TABLE department (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    dept_code VARCHAR(30) NOT NULL COMMENT 'Department code',
    dept_name VARCHAR(50) NOT NULL COMMENT 'Department name',
    dept_type TINYINT NOT NULL DEFAULT 1 COMMENT '1-outpatient 2-medical-tech 3-admin',
    phone VARCHAR(20) DEFAULT NULL COMMENT 'Department contact phone',
    location VARCHAR(100) DEFAULT NULL COMMENT 'Department location',
    description VARCHAR(255) DEFAULT NULL COMMENT 'Department description',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-enabled 0-disabled',
    sort_num INT NOT NULL DEFAULT 0 COMMENT 'Sort number',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_department_code (dept_code),
    UNIQUE KEY uk_department_name (dept_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Department table';

CREATE TABLE doctor (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    user_id BIGINT UNSIGNED NOT NULL COMMENT 'Linked system user id',
    department_id BIGINT UNSIGNED NOT NULL COMMENT 'Department id',
    doctor_code VARCHAR(30) NOT NULL COMMENT 'Doctor code / employee no',
    gender TINYINT DEFAULT NULL COMMENT '1-male 2-female',
    title VARCHAR(50) NOT NULL COMMENT 'Professional title',
    specialty VARCHAR(255) DEFAULT NULL COMMENT 'Specialty',
    introduction TEXT COMMENT 'Introduction',
    outpatient_status TINYINT NOT NULL DEFAULT 1 COMMENT '1-available 0-unavailable',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-active 0-inactive',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_doctor_user_id (user_id),
    UNIQUE KEY uk_doctor_code (doctor_code),
    KEY idx_doctor_department_id (department_id),
    CONSTRAINT fk_doctor_user FOREIGN KEY (user_id) REFERENCES sys_user (id),
    CONSTRAINT fk_doctor_department FOREIGN KEY (department_id) REFERENCES department (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Doctor profile table';

CREATE TABLE patient (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    user_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Linked system user id, nullable for offline patient',
    patient_no VARCHAR(30) NOT NULL COMMENT 'Patient number / medical card no',
    patient_name VARCHAR(50) NOT NULL COMMENT 'Patient name',
    gender TINYINT DEFAULT NULL COMMENT '1-male 2-female',
    birth_date DATE DEFAULT NULL COMMENT 'Birth date',
    id_card VARCHAR(18) DEFAULT NULL COMMENT 'ID card number',
    phone VARCHAR(20) DEFAULT NULL COMMENT 'Phone number',
    address VARCHAR(255) DEFAULT NULL COMMENT 'Address',
    blood_type VARCHAR(10) DEFAULT NULL COMMENT 'Blood type',
    emergency_contact VARCHAR(50) DEFAULT NULL COMMENT 'Emergency contact',
    emergency_phone VARCHAR(20) DEFAULT NULL COMMENT 'Emergency contact phone',
    allergy_history VARCHAR(255) DEFAULT NULL COMMENT 'Allergy history',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-active 0-inactive',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_patient_no (patient_no),
    UNIQUE KEY uk_patient_user_id (user_id),
    UNIQUE KEY uk_patient_id_card (id_card),
    KEY idx_patient_phone (phone),
    CONSTRAINT fk_patient_user FOREIGN KEY (user_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Patient profile table';

CREATE TABLE doctor_schedule (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    doctor_id BIGINT UNSIGNED NOT NULL COMMENT 'Doctor id',
    department_id BIGINT UNSIGNED NOT NULL COMMENT 'Department id',
    schedule_date DATE NOT NULL COMMENT 'Schedule date',
    time_slot TINYINT NOT NULL COMMENT '1-morning 2-afternoon 3-evening',
    start_time TIME NOT NULL COMMENT 'Start time',
    end_time TIME NOT NULL COMMENT 'End time',
    source_total INT NOT NULL DEFAULT 20 COMMENT 'Total appointment slots',
    source_used INT NOT NULL DEFAULT 0 COMMENT 'Used appointment slots',
    registration_fee DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT 'Registration fee',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-open 0-closed',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_doctor_schedule_unique (doctor_id, schedule_date, time_slot),
    KEY idx_doctor_schedule_department_date (department_id, schedule_date),
    CONSTRAINT fk_doctor_schedule_doctor FOREIGN KEY (doctor_id) REFERENCES doctor (id),
    CONSTRAINT fk_doctor_schedule_department FOREIGN KEY (department_id) REFERENCES department (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Doctor schedule table';

CREATE TABLE appointment (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    appointment_no VARCHAR(32) NOT NULL COMMENT 'Appointment number',
    patient_id BIGINT UNSIGNED NOT NULL COMMENT 'Patient id',
    schedule_id BIGINT UNSIGNED NOT NULL COMMENT 'Doctor schedule id',
    doctor_id BIGINT UNSIGNED NOT NULL COMMENT 'Doctor id',
    department_id BIGINT UNSIGNED NOT NULL COMMENT 'Department id',
    appointment_date DATE NOT NULL COMMENT 'Appointment date',
    time_slot TINYINT NOT NULL COMMENT '1-morning 2-afternoon 3-evening',
    queue_no INT DEFAULT NULL COMMENT 'Queue number',
    registration_fee DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT 'Registration fee snapshot',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-pending-payment 2-waiting-visit 3-completed 4-cancelled',
    symptom_desc VARCHAR(255) DEFAULT NULL COMMENT 'Symptom description',
    cancel_reason VARCHAR(255) DEFAULT NULL COMMENT 'Cancel reason',
    order_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Appointment creation time',
    pay_time DATETIME DEFAULT NULL COMMENT 'Registration fee pay time',
    visit_time DATETIME DEFAULT NULL COMMENT 'Actual visit time',
    finish_time DATETIME DEFAULT NULL COMMENT 'Completion time',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_appointment_no (appointment_no),
    KEY idx_appointment_patient_date (patient_id, appointment_date),
    KEY idx_appointment_doctor_date (doctor_id, appointment_date),
    KEY idx_appointment_schedule_status (schedule_id, status),
    CONSTRAINT fk_appointment_patient FOREIGN KEY (patient_id) REFERENCES patient (id),
    CONSTRAINT fk_appointment_schedule FOREIGN KEY (schedule_id) REFERENCES doctor_schedule (id),
    CONSTRAINT fk_appointment_doctor FOREIGN KEY (doctor_id) REFERENCES doctor (id),
    CONSTRAINT fk_appointment_department FOREIGN KEY (department_id) REFERENCES department (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Patient appointment table';

CREATE TABLE charge_order (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    order_no VARCHAR(32) NOT NULL COMMENT 'Charge order number',
    appointment_id BIGINT UNSIGNED NOT NULL COMMENT 'Appointment id',
    patient_id BIGINT UNSIGNED NOT NULL COMMENT 'Patient id',
    doctor_id BIGINT UNSIGNED NOT NULL COMMENT 'Doctor id',
    department_id BIGINT UNSIGNED NOT NULL COMMENT 'Department id',
    charge_type TINYINT NOT NULL DEFAULT 1 COMMENT '1-registration 2-outpatient 3-drug 4-other',
    order_amount DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT 'Original amount',
    discount_amount DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT 'Discount amount',
    payable_amount DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT 'Amount payable',
    paid_amount DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT 'Amount actually paid',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-pending-payment 2-paid 3-closed',
    cashier_user_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Cashier user id',
    pay_time DATETIME DEFAULT NULL COMMENT 'Pay time',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_charge_order_no (order_no),
    KEY idx_charge_order_appointment_id (appointment_id),
    KEY idx_charge_order_patient_id (patient_id),
    KEY idx_charge_order_department_status (department_id, status),
    CONSTRAINT fk_charge_order_appointment FOREIGN KEY (appointment_id) REFERENCES appointment (id),
    CONSTRAINT fk_charge_order_patient FOREIGN KEY (patient_id) REFERENCES patient (id),
    CONSTRAINT fk_charge_order_doctor FOREIGN KEY (doctor_id) REFERENCES doctor (id),
    CONSTRAINT fk_charge_order_department FOREIGN KEY (department_id) REFERENCES department (id),
    CONSTRAINT fk_charge_order_cashier_user FOREIGN KEY (cashier_user_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Outpatient charge order table';

CREATE TABLE payment_record (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    payment_no VARCHAR(32) NOT NULL COMMENT 'Payment number',
    charge_order_id BIGINT UNSIGNED NOT NULL COMMENT 'Charge order id',
    appointment_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Appointment id',
    patient_id BIGINT UNSIGNED NOT NULL COMMENT 'Patient id',
    pay_method TINYINT NOT NULL COMMENT '1-cash 2-wechat 3-alipay 4-bank-card',
    pay_amount DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT 'Payment amount',
    payment_status TINYINT NOT NULL DEFAULT 1 COMMENT '1-success 2-failed',
    transaction_no VARCHAR(64) DEFAULT NULL COMMENT 'Third-party transaction number',
    cashier_user_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Cashier user id',
    pay_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Payment time',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_payment_record_no (payment_no),
    KEY idx_payment_record_charge_order_id (charge_order_id),
    KEY idx_payment_record_pay_time (pay_time),
    KEY idx_payment_record_patient_id (patient_id),
    CONSTRAINT fk_payment_record_charge_order FOREIGN KEY (charge_order_id) REFERENCES charge_order (id),
    CONSTRAINT fk_payment_record_appointment FOREIGN KEY (appointment_id) REFERENCES appointment (id),
    CONSTRAINT fk_payment_record_patient FOREIGN KEY (patient_id) REFERENCES patient (id),
    CONSTRAINT fk_payment_record_cashier_user FOREIGN KEY (cashier_user_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Payment record table';

CREATE TABLE medical_record (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    record_no VARCHAR(32) NOT NULL COMMENT 'Medical record number',
    appointment_id BIGINT UNSIGNED NOT NULL COMMENT 'Appointment id',
    patient_id BIGINT UNSIGNED NOT NULL COMMENT 'Patient id',
    doctor_id BIGINT UNSIGNED NOT NULL COMMENT 'Doctor id',
    department_id BIGINT UNSIGNED NOT NULL COMMENT 'Department id',
    chief_complaint VARCHAR(500) DEFAULT NULL COMMENT 'Chief complaint',
    present_illness VARCHAR(1000) DEFAULT NULL COMMENT 'History of present illness',
    past_history VARCHAR(1000) DEFAULT NULL COMMENT 'Past history',
    allergy_history VARCHAR(500) DEFAULT NULL COMMENT 'Allergy history',
    physical_exam VARCHAR(1000) DEFAULT NULL COMMENT 'Physical examination',
    preliminary_diagnosis VARCHAR(500) NOT NULL COMMENT 'Preliminary diagnosis',
    treatment_advice VARCHAR(1000) DEFAULT NULL COMMENT 'Treatment advice',
    visit_time DATETIME NOT NULL COMMENT 'Visit time',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-valid 0-invalid',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_medical_record_no (record_no),
    UNIQUE KEY uk_medical_record_appointment_id (appointment_id),
    KEY idx_medical_record_patient_id (patient_id),
    KEY idx_medical_record_doctor_visit_time (doctor_id, visit_time),
    CONSTRAINT fk_medical_record_appointment FOREIGN KEY (appointment_id) REFERENCES appointment (id),
    CONSTRAINT fk_medical_record_patient FOREIGN KEY (patient_id) REFERENCES patient (id),
    CONSTRAINT fk_medical_record_doctor FOREIGN KEY (doctor_id) REFERENCES doctor (id),
    CONSTRAINT fk_medical_record_department FOREIGN KEY (department_id) REFERENCES department (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Simplified medical record table';

CREATE TABLE sys_operation_log (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    user_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Operator user id',
    module_name VARCHAR(50) NOT NULL COMMENT 'Module name',
    operation_type VARCHAR(50) NOT NULL COMMENT 'Operation type',
    business_no VARCHAR(50) DEFAULT NULL COMMENT 'Business number',
    request_method VARCHAR(10) DEFAULT NULL COMMENT 'HTTP method',
    request_uri VARCHAR(255) DEFAULT NULL COMMENT 'Request uri',
    operation_desc VARCHAR(255) DEFAULT NULL COMMENT 'Operation description',
    operation_status TINYINT NOT NULL DEFAULT 1 COMMENT '1-success 0-failed',
    cost_time_ms INT DEFAULT NULL COMMENT 'Execution time in milliseconds',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    PRIMARY KEY (id),
    KEY idx_sys_operation_log_user_time (user_id, create_time),
    CONSTRAINT fk_sys_operation_log_user FOREIGN KEY (user_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Operation log table';

INSERT INTO sys_role (role_code, role_name, status, sort_num, remark) VALUES
('ADMIN', 'System Administrator', 1, 1, 'Full management permission'),
('DOCTOR', 'Doctor', 1, 2, 'Doctor permission'),
('NURSE', 'Nurse', 1, 3, 'Nurse permission'),
('CASHIER', 'Cashier', 1, 4, 'Billing permission'),
('PATIENT', 'Patient', 1, 5, 'Patient self-service permission');

INSERT INTO department (dept_code, dept_name, dept_type, phone, location, description, status, sort_num) VALUES
('IM', 'Internal Medicine', 1, '021-10000001', 'Building A / Floor 2', 'General internal medicine outpatient', 1, 1),
('SUR', 'Surgery', 1, '021-10000002', 'Building A / Floor 3', 'General surgery outpatient', 1, 2),
('PED', 'Pediatrics', 1, '021-10000003', 'Building B / Floor 2', 'Pediatric outpatient', 1, 3),
('OBG', 'Obstetrics and Gynecology', 1, '021-10000004', 'Building B / Floor 3', 'Obstetrics and gynecology outpatient', 1, 4);

CREATE VIEW v_report_daily_appointment_stats AS
SELECT
    a.appointment_date AS stat_date,
    COUNT(*) AS total_appointment_count,
    SUM(CASE WHEN a.status = 1 THEN 1 ELSE 0 END) AS pending_payment_count,
    SUM(CASE WHEN a.status = 2 THEN 1 ELSE 0 END) AS waiting_visit_count,
    SUM(CASE WHEN a.status = 3 THEN 1 ELSE 0 END) AS completed_count,
    SUM(CASE WHEN a.status = 4 THEN 1 ELSE 0 END) AS cancelled_count
FROM appointment a
GROUP BY a.appointment_date;

CREATE VIEW v_report_department_revenue_stats AS
SELECT
    DATE(pr.pay_time) AS stat_date,
    co.department_id,
    d.dept_name,
    COUNT(DISTINCT co.id) AS paid_order_count,
    SUM(pr.pay_amount) AS total_paid_amount
FROM payment_record pr
INNER JOIN charge_order co ON pr.charge_order_id = co.id
INNER JOIN department d ON co.department_id = d.id
WHERE pr.payment_status = 1
GROUP BY DATE(pr.pay_time), co.department_id, d.dept_name;

CREATE VIEW v_report_doctor_visit_stats AS
SELECT
    DATE(mr.visit_time) AS stat_date,
    mr.doctor_id,
    su.real_name AS doctor_name,
    d.dept_name,
    COUNT(*) AS visit_count
FROM medical_record mr
INNER JOIN doctor doc ON mr.doctor_id = doc.id
INNER JOIN sys_user su ON doc.user_id = su.id
INNER JOIN department d ON mr.department_id = d.id
WHERE mr.status = 1
GROUP BY DATE(mr.visit_time), mr.doctor_id, su.real_name, d.dept_name;

SET FOREIGN_KEY_CHECKS = 1;

-- Suggested follow-up:
-- 1. Create an admin account manually after deciding the BCrypt password format.
-- 2. Use appointment.status + charge_order.status to drive the main outpatient flow.
-- 3. Report pages can query the three views directly in V1.
