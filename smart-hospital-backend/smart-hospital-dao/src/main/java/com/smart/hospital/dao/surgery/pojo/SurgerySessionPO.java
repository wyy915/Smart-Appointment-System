package com.smart.hospital.dao.surgery.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 手术执行会话实体，对应表 surgery_session。
 */
@Data
public class SurgerySessionPO implements Serializable {

    private Long id;

    private String sessionNo;

    private Long caseId;

    private Long patientId;

    private Long planVersionId;

    private Long calibrationVersionId;

    private Integer sessionType;

    private Integer status;

    private Date startTime;

    private Date endTime;

    private Long operatorId;

    private Long surgeonId;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
