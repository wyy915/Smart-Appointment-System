package com.smart.hospital.dao.surgery.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 手术方案版本实体，对应表 surgical_plan_version。
 */
@Data
public class SurgicalPlanVersionPO implements Serializable {

    private Long id;

    private Long planId;

    private Integer versionNo;

    private Long sourceVersionId;

    private String planSummary;

    private String planContent;

    private String planHash;

    private Integer status;

    private Integer isCurrent;

    private Long createdBy;

    private Long reviewedBy;

    private Long publishedBy;

    private Date publishedTime;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
