-- Surgical Robot Clinical Data Support Module
-- V1 database draft for structured data management and traceability
-- Database: MySQL 8.x / 5.7+
--
-- Core chain:
-- 1. User / role / permission base
-- 2. Patient profile and patient case
-- 3. Preoperative image records and files
-- 4. Calibration record and version history
-- 5. Surgical plan and version history
-- 6. Surgery session and procedure logs
-- 7. Device logs and audit trace
--
-- Optional workflow:
-- - department / doctor
-- - doctor_schedule / appointment
--
-- Notes:
-- 1. This draft keeps sys_user / sys_role / patient for maximum reuse.
-- 2. Billing tables are intentionally removed from the core design.
-- 3. Version tables use append-only history and should not be updated in place.

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

CREATE DATABASE IF NOT EXISTS surgical_robot_support_v1
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE surgical_robot_support_v1;

DROP TABLE IF EXISTS audit_trace_log;
DROP TABLE IF EXISTS device_operation_log;
DROP TABLE IF EXISTS surgery_procedure_log;
DROP TABLE IF EXISTS surgery_session;
DROP TABLE IF EXISTS attachment_manifest;
DROP TABLE IF EXISTS surgical_plan_version;
DROP TABLE IF EXISTS surgical_plan;
DROP TABLE IF EXISTS calibration_version;
DROP TABLE IF EXISTS calibration_record;
DROP TABLE IF EXISTS preop_image_file;
DROP TABLE IF EXISTS preop_image_record;
DROP TABLE IF EXISTS case_clinical_note;
DROP TABLE IF EXISTS patient_case;
DROP TABLE IF EXISTS appointment;
DROP TABLE IF EXISTS doctor_schedule;
DROP TABLE IF EXISTS patient;
DROP TABLE IF EXISTS doctor;
DROP TABLE IF EXISTS department;
DROP TABLE IF EXISTS sys_operation_log;
DROP TABLE IF EXISTS sys_user_role;
DROP TABLE IF EXISTS sys_role;
DROP TABLE IF EXISTS sys_user;

CREATE TABLE sys_user (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    username VARCHAR(50) NOT NULL COMMENT 'Login username',
    password VARCHAR(100) NOT NULL COMMENT 'Password hash, recommended BCrypt',
    display_name VARCHAR(50) DEFAULT NULL COMMENT 'Display name',
    real_name VARCHAR(50) NOT NULL COMMENT 'Real name',
    phone VARCHAR(20) DEFAULT NULL COMMENT 'Phone number',
    email VARCHAR(100) DEFAULT NULL COMMENT 'Email',
    operator_type TINYINT NOT NULL DEFAULT 1 COMMENT '1-admin 2-surgeon 3-clinical-engineer 4-operator 5-test-engineer 6-viewer',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-enabled 0-disabled',
    last_login_time DATETIME DEFAULT NULL COMMENT 'Last login time',
    last_active_time DATETIME DEFAULT NULL COMMENT 'Last active time',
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
    dept_type TINYINT NOT NULL DEFAULT 1 COMMENT '1-clinical 2-engineering 3-operation 4-admin',
    phone VARCHAR(20) DEFAULT NULL COMMENT 'Department contact phone',
    location VARCHAR(100) DEFAULT NULL COMMENT 'Department location',
    description VARCHAR(255) DEFAULT NULL COMMENT 'Department description',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-enabled 0-disabled',
    sort_num INT NOT NULL DEFAULT 0 COMMENT 'Sort order',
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
    doctor_code VARCHAR(30) NOT NULL COMMENT 'Doctor code',
    gender TINYINT DEFAULT NULL COMMENT '1-male 2-female',
    title VARCHAR(50) NOT NULL COMMENT 'Professional title',
    specialty VARCHAR(255) DEFAULT NULL COMMENT 'Specialty',
    introduction TEXT COMMENT 'Introduction',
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
    patient_no VARCHAR(30) NOT NULL COMMENT 'Patient number',
    mrn VARCHAR(30) DEFAULT NULL COMMENT 'Medical record number',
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
    source_system VARCHAR(50) DEFAULT NULL COMMENT 'Source system',
    archive_status TINYINT NOT NULL DEFAULT 1 COMMENT '1-active 0-archived',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-active 0-inactive',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_patient_no (patient_no),
    UNIQUE KEY uk_patient_user_id (user_id),
    UNIQUE KEY uk_patient_id_card (id_card),
    UNIQUE KEY uk_patient_mrn (mrn),
    KEY idx_patient_phone (phone),
    CONSTRAINT fk_patient_user FOREIGN KEY (user_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Patient profile table';

CREATE TABLE patient_case (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    case_no VARCHAR(32) NOT NULL COMMENT 'Case number',
    patient_id BIGINT UNSIGNED NOT NULL COMMENT 'Patient id',
    department_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Department id',
    attending_doctor_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Attending doctor id',
    responsible_engineer_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Responsible engineer user id',
    case_type TINYINT NOT NULL DEFAULT 1 COMMENT '1-surgery 2-preop-planning 3-follow-up',
    chief_complaint VARCHAR(500) DEFAULT NULL COMMENT 'Chief complaint',
    preliminary_diagnosis VARCHAR(500) DEFAULT NULL COMMENT 'Preliminary diagnosis',
    planned_surgery_name VARCHAR(200) DEFAULT NULL COMMENT 'Planned surgery name',
    case_status TINYINT NOT NULL DEFAULT 1 COMMENT '1-created 2-images-ready 3-calibrated 4-plan-ready 5-in-progress 6-completed 7-cancelled',
    current_plan_version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Current published plan version id',
    current_calibration_version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Current published calibration version id',
    planned_surgery_time DATETIME DEFAULT NULL COMMENT 'Planned surgery time',
    actual_surgery_time DATETIME DEFAULT NULL COMMENT 'Actual surgery time',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_patient_case_no (case_no),
    KEY idx_patient_case_patient_id (patient_id),
    KEY idx_patient_case_status (case_status),
    CONSTRAINT fk_patient_case_patient FOREIGN KEY (patient_id) REFERENCES patient (id),
    CONSTRAINT fk_patient_case_department FOREIGN KEY (department_id) REFERENCES department (id),
    CONSTRAINT fk_patient_case_doctor FOREIGN KEY (attending_doctor_id) REFERENCES doctor (id),
    CONSTRAINT fk_patient_case_engineer FOREIGN KEY (responsible_engineer_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Patient case main table';

CREATE TABLE case_clinical_note (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    case_id BIGINT UNSIGNED NOT NULL COMMENT 'Case id',
    note_type TINYINT NOT NULL DEFAULT 1 COMMENT '1-preop-note 2-postop-note 3-case-summary 4-discussion',
    note_title VARCHAR(200) DEFAULT NULL COMMENT 'Note title',
    note_content MEDIUMTEXT NOT NULL COMMENT 'Structured or free text note content',
    version_no INT NOT NULL DEFAULT 1 COMMENT 'Note version number',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-valid 0-invalid',
    created_by BIGINT UNSIGNED DEFAULT NULL COMMENT 'Creator user id',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    KEY idx_case_clinical_note_case_id (case_id),
    CONSTRAINT fk_case_clinical_note_case FOREIGN KEY (case_id) REFERENCES patient_case (id),
    CONSTRAINT fk_case_clinical_note_user FOREIGN KEY (created_by) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Clinical notes under patient case';

CREATE TABLE preop_image_record (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    image_record_no VARCHAR(32) NOT NULL COMMENT 'Image record number',
    case_id BIGINT UNSIGNED NOT NULL COMMENT 'Case id',
    patient_id BIGINT UNSIGNED NOT NULL COMMENT 'Patient id',
    modality VARCHAR(20) NOT NULL COMMENT 'CT MRI XR US etc',
    body_part VARCHAR(50) DEFAULT NULL COMMENT 'Body part',
    acquisition_time DATETIME DEFAULT NULL COMMENT 'Acquisition time',
    source_hospital VARCHAR(100) DEFAULT NULL COMMENT 'Source hospital',
    study_uid VARCHAR(100) DEFAULT NULL COMMENT 'Study UID',
    series_uid VARCHAR(100) DEFAULT NULL COMMENT 'Series UID',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-active 0-invalid',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_preop_image_record_no (image_record_no),
    KEY idx_preop_image_record_case_id (case_id),
    KEY idx_preop_image_record_patient_id (patient_id),
    CONSTRAINT fk_preop_image_record_case FOREIGN KEY (case_id) REFERENCES patient_case (id),
    CONSTRAINT fk_preop_image_record_patient FOREIGN KEY (patient_id) REFERENCES patient (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Preoperative image record table';

CREATE TABLE preop_image_file (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    image_record_id BIGINT UNSIGNED NOT NULL COMMENT 'Image record id',
    file_name VARCHAR(255) NOT NULL COMMENT 'File name',
    file_type VARCHAR(50) NOT NULL COMMENT 'dicom nifti zip preview etc',
    storage_uri VARCHAR(500) NOT NULL COMMENT 'Storage URI',
    storage_bucket VARCHAR(100) DEFAULT NULL COMMENT 'Storage bucket or root',
    file_size BIGINT UNSIGNED DEFAULT NULL COMMENT 'File size in bytes',
    sha256 CHAR(64) DEFAULT NULL COMMENT 'File hash',
    mime_type VARCHAR(100) DEFAULT NULL COMMENT 'MIME type',
    slice_count INT DEFAULT NULL COMMENT 'Slice count if imaging data',
    uploaded_by BIGINT UNSIGNED DEFAULT NULL COMMENT 'Uploader user id',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    PRIMARY KEY (id),
    KEY idx_preop_image_file_record_id (image_record_id),
    KEY idx_preop_image_file_hash (sha256),
    CONSTRAINT fk_preop_image_file_record FOREIGN KEY (image_record_id) REFERENCES preop_image_record (id),
    CONSTRAINT fk_preop_image_file_user FOREIGN KEY (uploaded_by) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Files under image record';

CREATE TABLE calibration_record (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    calibration_no VARCHAR(32) NOT NULL COMMENT 'Calibration record number',
    case_id BIGINT UNSIGNED NOT NULL COMMENT 'Case id',
    patient_id BIGINT UNSIGNED NOT NULL COMMENT 'Patient id',
    robot_device_code VARCHAR(50) DEFAULT NULL COMMENT 'Robot device code',
    calibration_type TINYINT NOT NULL DEFAULT 1 COMMENT '1-registration 2-tool-calibration 3-tracker-calibration',
    current_version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Current published version id',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-draft 2-published 3-archived',
    operator_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Operator user id',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_calibration_no (calibration_no),
    KEY idx_calibration_record_case_id (case_id),
    KEY idx_calibration_record_patient_id (patient_id),
    CONSTRAINT fk_calibration_record_case FOREIGN KEY (case_id) REFERENCES patient_case (id),
    CONSTRAINT fk_calibration_record_patient FOREIGN KEY (patient_id) REFERENCES patient (id),
    CONSTRAINT fk_calibration_record_user FOREIGN KEY (operator_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Calibration main record';

CREATE TABLE calibration_version (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    calibration_record_id BIGINT UNSIGNED NOT NULL COMMENT 'Calibration record id',
    version_no INT NOT NULL COMMENT 'Version number',
    source_version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Source version id',
    parameter_snapshot JSON NOT NULL COMMENT 'Calibration parameter snapshot',
    parameter_hash CHAR(64) DEFAULT NULL COMMENT 'Parameter hash',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-draft 2-published 3-deprecated',
    is_current TINYINT NOT NULL DEFAULT 0 COMMENT '1-current 0-history',
    created_by BIGINT UNSIGNED DEFAULT NULL COMMENT 'Creator user id',
    published_by BIGINT UNSIGNED DEFAULT NULL COMMENT 'Publisher user id',
    published_time DATETIME DEFAULT NULL COMMENT 'Published time',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_calibration_version_unique (calibration_record_id, version_no),
    KEY idx_calibration_version_current (calibration_record_id, is_current),
    CONSTRAINT fk_calibration_version_record FOREIGN KEY (calibration_record_id) REFERENCES calibration_record (id),
    CONSTRAINT fk_calibration_version_source FOREIGN KEY (source_version_id) REFERENCES calibration_version (id),
    CONSTRAINT fk_calibration_version_created_by FOREIGN KEY (created_by) REFERENCES sys_user (id),
    CONSTRAINT fk_calibration_version_published_by FOREIGN KEY (published_by) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Calibration version history';

CREATE TABLE surgical_plan (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    plan_no VARCHAR(32) NOT NULL COMMENT 'Plan number',
    case_id BIGINT UNSIGNED NOT NULL COMMENT 'Case id',
    patient_id BIGINT UNSIGNED NOT NULL COMMENT 'Patient id',
    plan_name VARCHAR(200) NOT NULL COMMENT 'Plan name',
    plan_type TINYINT NOT NULL DEFAULT 1 COMMENT '1-primary-plan 2-revision-plan',
    current_version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Current published version id',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-draft 2-published 3-archived',
    owner_user_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Owner user id',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_surgical_plan_no (plan_no),
    KEY idx_surgical_plan_case_id (case_id),
    KEY idx_surgical_plan_patient_id (patient_id),
    CONSTRAINT fk_surgical_plan_case FOREIGN KEY (case_id) REFERENCES patient_case (id),
    CONSTRAINT fk_surgical_plan_patient FOREIGN KEY (patient_id) REFERENCES patient (id),
    CONSTRAINT fk_surgical_plan_owner FOREIGN KEY (owner_user_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Surgical plan main table';

CREATE TABLE surgical_plan_version (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    plan_id BIGINT UNSIGNED NOT NULL COMMENT 'Plan id',
    version_no INT NOT NULL COMMENT 'Version number',
    source_version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Source version id',
    plan_summary VARCHAR(500) DEFAULT NULL COMMENT 'Plan summary',
    plan_content JSON NOT NULL COMMENT 'Structured plan content',
    plan_hash CHAR(64) DEFAULT NULL COMMENT 'Plan hash',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-draft 2-reviewed 3-published 4-deprecated',
    is_current TINYINT NOT NULL DEFAULT 0 COMMENT '1-current 0-history',
    created_by BIGINT UNSIGNED DEFAULT NULL COMMENT 'Creator user id',
    reviewed_by BIGINT UNSIGNED DEFAULT NULL COMMENT 'Reviewer user id',
    published_by BIGINT UNSIGNED DEFAULT NULL COMMENT 'Publisher user id',
    published_time DATETIME DEFAULT NULL COMMENT 'Published time',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_surgical_plan_version_unique (plan_id, version_no),
    KEY idx_surgical_plan_version_current (plan_id, is_current),
    CONSTRAINT fk_surgical_plan_version_plan FOREIGN KEY (plan_id) REFERENCES surgical_plan (id),
    CONSTRAINT fk_surgical_plan_version_source FOREIGN KEY (source_version_id) REFERENCES surgical_plan_version (id),
    CONSTRAINT fk_surgical_plan_version_created_by FOREIGN KEY (created_by) REFERENCES sys_user (id),
    CONSTRAINT fk_surgical_plan_version_reviewed_by FOREIGN KEY (reviewed_by) REFERENCES sys_user (id),
    CONSTRAINT fk_surgical_plan_version_published_by FOREIGN KEY (published_by) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Surgical plan version history';

CREATE TABLE attachment_manifest (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    business_type VARCHAR(50) NOT NULL COMMENT 'Business type such as image calibration plan log',
    business_id BIGINT UNSIGNED NOT NULL COMMENT 'Business entity id',
    version_type VARCHAR(50) DEFAULT NULL COMMENT 'Version type such as calibration_version plan_version',
    version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Version id',
    file_name VARCHAR(255) NOT NULL COMMENT 'File name',
    file_type VARCHAR(50) NOT NULL COMMENT 'File type',
    storage_uri VARCHAR(500) NOT NULL COMMENT 'Storage URI',
    storage_bucket VARCHAR(100) DEFAULT NULL COMMENT 'Storage bucket or root',
    sha256 CHAR(64) DEFAULT NULL COMMENT 'File hash',
    file_size BIGINT UNSIGNED DEFAULT NULL COMMENT 'File size in bytes',
    uploaded_by BIGINT UNSIGNED DEFAULT NULL COMMENT 'Uploader user id',
    visibility TINYINT NOT NULL DEFAULT 1 COMMENT '1-internal 2-clinical 3-public-to-team',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    PRIMARY KEY (id),
    KEY idx_attachment_business (business_type, business_id),
    KEY idx_attachment_version (version_type, version_id),
    CONSTRAINT fk_attachment_manifest_user FOREIGN KEY (uploaded_by) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Generic attachment registry';

CREATE TABLE surgery_session (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    session_no VARCHAR(32) NOT NULL COMMENT 'Session number',
    case_id BIGINT UNSIGNED NOT NULL COMMENT 'Case id',
    patient_id BIGINT UNSIGNED NOT NULL COMMENT 'Patient id',
    plan_version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Bound plan version id',
    calibration_version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Bound calibration version id',
    session_type TINYINT NOT NULL DEFAULT 1 COMMENT '1-preop-prep 2-intraop 3-postop-review',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-created 2-running 3-paused 4-finished 5-cancelled',
    start_time DATETIME DEFAULT NULL COMMENT 'Start time',
    end_time DATETIME DEFAULT NULL COMMENT 'End time',
    operator_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Operator user id',
    surgeon_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Surgeon doctor id',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_surgery_session_no (session_no),
    KEY idx_surgery_session_case_id (case_id),
    CONSTRAINT fk_surgery_session_case FOREIGN KEY (case_id) REFERENCES patient_case (id),
    CONSTRAINT fk_surgery_session_patient FOREIGN KEY (patient_id) REFERENCES patient (id),
    CONSTRAINT fk_surgery_session_plan_version FOREIGN KEY (plan_version_id) REFERENCES surgical_plan_version (id),
    CONSTRAINT fk_surgery_session_calibration_version FOREIGN KEY (calibration_version_id) REFERENCES calibration_version (id),
    CONSTRAINT fk_surgery_session_operator FOREIGN KEY (operator_id) REFERENCES sys_user (id),
    CONSTRAINT fk_surgery_session_surgeon FOREIGN KEY (surgeon_id) REFERENCES doctor (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Surgery session table';

CREATE TABLE surgery_procedure_log (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    session_id BIGINT UNSIGNED NOT NULL COMMENT 'Session id',
    log_time DATETIME NOT NULL COMMENT 'Log time',
    step_code VARCHAR(50) DEFAULT NULL COMMENT 'Step code',
    step_name VARCHAR(100) DEFAULT NULL COMMENT 'Step name',
    event_type VARCHAR(50) NOT NULL COMMENT 'Event type',
    event_level TINYINT NOT NULL DEFAULT 1 COMMENT '1-info 2-warning 3-error',
    event_content TEXT NOT NULL COMMENT 'Event content',
    operator_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Operator user id',
    related_version_type VARCHAR(50) DEFAULT NULL COMMENT 'Related version type',
    related_version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Related version id',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    PRIMARY KEY (id),
    KEY idx_surgery_procedure_log_session_id (session_id),
    KEY idx_surgery_procedure_log_time (log_time),
    CONSTRAINT fk_surgery_procedure_log_session FOREIGN KEY (session_id) REFERENCES surgery_session (id),
    CONSTRAINT fk_surgery_procedure_log_user FOREIGN KEY (operator_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Procedure log during surgery session';

CREATE TABLE device_operation_log (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    session_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Session id',
    device_code VARCHAR(50) NOT NULL COMMENT 'Device code',
    log_time DATETIME NOT NULL COMMENT 'Log time',
    operation_type VARCHAR(50) NOT NULL COMMENT 'Operation type',
    operation_result TINYINT NOT NULL DEFAULT 1 COMMENT '1-success 0-failure',
    error_code VARCHAR(50) DEFAULT NULL COMMENT 'Error code',
    error_message VARCHAR(255) DEFAULT NULL COMMENT 'Error message',
    raw_payload JSON DEFAULT NULL COMMENT 'Raw payload',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    PRIMARY KEY (id),
    KEY idx_device_operation_log_session_id (session_id),
    KEY idx_device_operation_log_device_time (device_code, log_time),
    CONSTRAINT fk_device_operation_log_session FOREIGN KEY (session_id) REFERENCES surgery_session (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Device operation log table';

CREATE TABLE audit_trace_log (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    business_type VARCHAR(50) NOT NULL COMMENT 'Business type',
    business_id BIGINT UNSIGNED NOT NULL COMMENT 'Business id',
    version_type VARCHAR(50) DEFAULT NULL COMMENT 'Version type',
    version_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Version id',
    action_type VARCHAR(50) NOT NULL COMMENT 'Action type',
    action_desc VARCHAR(255) DEFAULT NULL COMMENT 'Action description',
    operator_user_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Operator user id',
    operator_role_code VARCHAR(50) DEFAULT NULL COMMENT 'Operator role code snapshot',
    request_uri VARCHAR(255) DEFAULT NULL COMMENT 'Request URI',
    trace_id VARCHAR(64) DEFAULT NULL COMMENT 'Trace id',
    before_snapshot JSON DEFAULT NULL COMMENT 'Before snapshot',
    after_snapshot JSON DEFAULT NULL COMMENT 'After snapshot',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    PRIMARY KEY (id),
    KEY idx_audit_trace_business (business_type, business_id),
    KEY idx_audit_trace_operator_time (operator_user_id, create_time),
    CONSTRAINT fk_audit_trace_log_user FOREIGN KEY (operator_user_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Audit trace log table';

CREATE TABLE sys_operation_log (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    user_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Operator user id',
    module_name VARCHAR(50) NOT NULL COMMENT 'Module name',
    operation_type VARCHAR(50) NOT NULL COMMENT 'Operation type',
    business_no VARCHAR(50) DEFAULT NULL COMMENT 'Business number',
    request_method VARCHAR(10) DEFAULT NULL COMMENT 'HTTP method',
    request_uri VARCHAR(255) DEFAULT NULL COMMENT 'Request URI',
    operation_desc VARCHAR(255) DEFAULT NULL COMMENT 'Operation description',
    operation_status TINYINT NOT NULL DEFAULT 1 COMMENT '1-success 0-failed',
    cost_time_ms INT DEFAULT NULL COMMENT 'Execution time in milliseconds',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    PRIMARY KEY (id),
    KEY idx_sys_operation_log_user_time (user_id, create_time),
    CONSTRAINT fk_sys_operation_log_user FOREIGN KEY (user_id) REFERENCES sys_user (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='System operation log table';

-- Optional workflow tables for internal end-to-end scenario testing

CREATE TABLE doctor_schedule (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    doctor_id BIGINT UNSIGNED NOT NULL COMMENT 'Doctor id',
    department_id BIGINT UNSIGNED NOT NULL COMMENT 'Department id',
    schedule_date DATE NOT NULL COMMENT 'Schedule date',
    time_slot TINYINT NOT NULL COMMENT '1-morning 2-afternoon 3-evening',
    start_time TIME NOT NULL COMMENT 'Start time',
    end_time TIME NOT NULL COMMENT 'End time',
    source_total INT NOT NULL DEFAULT 20 COMMENT 'Total workflow slots',
    source_used INT NOT NULL DEFAULT 0 COMMENT 'Used workflow slots',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-open 0-closed',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_doctor_schedule_unique (doctor_id, schedule_date, time_slot),
    KEY idx_doctor_schedule_department_date (department_id, schedule_date),
    CONSTRAINT fk_doctor_schedule_doctor FOREIGN KEY (doctor_id) REFERENCES doctor (id),
    CONSTRAINT fk_doctor_schedule_department FOREIGN KEY (department_id) REFERENCES department (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Optional workflow schedule table';

CREATE TABLE appointment (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Primary key',
    appointment_no VARCHAR(32) NOT NULL COMMENT 'Appointment number',
    patient_id BIGINT UNSIGNED NOT NULL COMMENT 'Patient id',
    case_id BIGINT UNSIGNED DEFAULT NULL COMMENT 'Linked case id',
    schedule_id BIGINT UNSIGNED NOT NULL COMMENT 'Schedule id',
    doctor_id BIGINT UNSIGNED NOT NULL COMMENT 'Doctor id',
    department_id BIGINT UNSIGNED NOT NULL COMMENT 'Department id',
    appointment_date DATE NOT NULL COMMENT 'Appointment date',
    time_slot TINYINT NOT NULL COMMENT '1-morning 2-afternoon 3-evening',
    queue_no INT DEFAULT NULL COMMENT 'Queue number',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1-created 2-confirmed 3-completed 4-cancelled',
    symptom_desc VARCHAR(255) DEFAULT NULL COMMENT 'Symptom description',
    cancel_reason VARCHAR(255) DEFAULT NULL COMMENT 'Cancel reason',
    order_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Creation time',
    visit_time DATETIME DEFAULT NULL COMMENT 'Visit time',
    finish_time DATETIME DEFAULT NULL COMMENT 'Finish time',
    remark VARCHAR(255) DEFAULT NULL COMMENT 'Remark',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Create time',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Update time',
    PRIMARY KEY (id),
    UNIQUE KEY uk_appointment_no (appointment_no),
    KEY idx_appointment_patient_date (patient_id, appointment_date),
    KEY idx_appointment_doctor_date (doctor_id, appointment_date),
    CONSTRAINT fk_appointment_patient FOREIGN KEY (patient_id) REFERENCES patient (id),
    CONSTRAINT fk_appointment_case FOREIGN KEY (case_id) REFERENCES patient_case (id),
    CONSTRAINT fk_appointment_schedule FOREIGN KEY (schedule_id) REFERENCES doctor_schedule (id),
    CONSTRAINT fk_appointment_doctor FOREIGN KEY (doctor_id) REFERENCES doctor (id),
    CONSTRAINT fk_appointment_department FOREIGN KEY (department_id) REFERENCES department (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Optional workflow appointment table';

INSERT INTO sys_role (role_code, role_name, status, sort_num, remark) VALUES
('ADMIN', 'System Administrator', 1, 1, 'Full management permission'),
('SURGEON', 'Surgeon', 1, 2, 'Clinical surgeon permission'),
('CLINICAL_ENGINEER', 'Clinical Engineer', 1, 3, 'Calibration and plan support'),
('OPERATOR', 'Operator', 1, 4, 'Workflow and file upload permission'),
('TEST_ENGINEER', 'Test Engineer', 1, 5, 'Testing and trace review'),
('VIEWER', 'Viewer', 1, 6, 'Read-only permission');

SET FOREIGN_KEY_CHECKS = 1;

