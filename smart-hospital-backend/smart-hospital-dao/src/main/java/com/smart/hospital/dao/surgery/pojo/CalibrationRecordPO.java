package com.smart.hospital.dao.surgery.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 标定主记录实体，对应表 calibration_record。
 */
@Data
public class CalibrationRecordPO implements Serializable {

    private Long id;

    private String calibrationNo;

    private Long caseId;

    private Long patientId;

    private String robotDeviceCode;

    private Integer calibrationType;

    private Long currentVersionId;

    private Integer status;

    private Long operatorId;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
