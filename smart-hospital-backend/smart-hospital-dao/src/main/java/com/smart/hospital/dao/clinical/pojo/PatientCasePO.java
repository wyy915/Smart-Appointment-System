package com.smart.hospital.dao.clinical.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 患者病例主线实体，对应表 patient_case。
 */
@Data
public class PatientCasePO implements Serializable {

    private Long id;

    private String caseNo;

    private Long patientId;

    private Long departmentId;

    private Long attendingDoctorId;

    private Long responsibleEngineerId;

    private Integer caseType;

    private String chiefComplaint;

    private String preliminaryDiagnosis;

    private String plannedSurgeryName;

    private Integer caseStatus;

    private Long currentPlanVersionId;

    private Long currentCalibrationVersionId;

    private Date plannedSurgeryTime;

    private Date actualSurgeryTime;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
