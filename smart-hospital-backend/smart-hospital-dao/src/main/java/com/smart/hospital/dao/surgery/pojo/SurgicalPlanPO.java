package com.smart.hospital.dao.surgery.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 手术方案主记录实体，对应表 surgical_plan。
 */
@Data
public class SurgicalPlanPO implements Serializable {

    private Long id;

    private String planNo;

    private Long caseId;

    private Long patientId;

    private String planName;

    private Integer planType;

    private Long currentVersionId;

    private Integer status;

    private Long ownerUserId;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
