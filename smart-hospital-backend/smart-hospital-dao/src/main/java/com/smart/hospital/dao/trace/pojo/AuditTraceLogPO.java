package com.smart.hospital.dao.trace.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 审计追溯日志实体，对应表 audit_trace_log。
 */
@Data
public class AuditTraceLogPO implements Serializable {

    private Long id;

    private String businessType;

    private Long businessId;

    private String versionType;

    private Long versionId;

    private String actionType;

    private String actionDesc;

    private Long operatorUserId;

    private String operatorRoleCode;

    private String requestUri;

    private String traceId;

    private String beforeSnapshot;

    private String afterSnapshot;

    private Date createTime;

    private static final long serialVersionUID = 1L;
}
