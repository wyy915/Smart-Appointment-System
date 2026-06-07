package com.smart.hospital.dao.hospital.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 病历实体，对应表 medical_record。
 */
@Data
public class MedicalRecordPO implements Serializable {

    private Long id;

    private String recordNo;

    private Long appointmentId;

    private Long patientId;

    private Long doctorId;

    private Long departmentId;

    private String chiefComplaint;

    private String presentIllness;

    private String pastHistory;

    private String allergyHistory;

    private String physicalExam;

    private String preliminaryDiagnosis;

    private String treatmentAdvice;

    private Date visitTime;

    private Integer status;

    private Date createTime;

    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
