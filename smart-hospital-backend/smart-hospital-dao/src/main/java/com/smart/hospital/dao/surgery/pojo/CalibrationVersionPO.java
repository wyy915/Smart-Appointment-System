package com.smart.hospital.dao.surgery.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 标定版本实体，对应表 calibration_version。
 */
@Data
public class CalibrationVersionPO implements Serializable {

    private Long id;

    private Long calibrationRecordId;

    private Integer versionNo;

    private Long sourceVersionId;

    private String parameterSnapshot;

    private String parameterHash;

    private Integer status;

    private Integer isCurrent;

    private Long createdBy;

    private Long publishedBy;

    private Date publishedTime;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
