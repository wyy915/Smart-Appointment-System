package com.smart.hospital.dao.trace.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 手术过程日志实体，对应表 surgery_procedure_log。
 */
@Data
public class SurgeryProcedureLogPO implements Serializable {

    private Long id;

    private Long sessionId;

    private Date logTime;

    private String stepCode;

    private String stepName;

    private String eventType;

    private Integer eventLevel;

    private String eventContent;

    private Long operatorId;

    private String relatedVersionType;

    private Long relatedVersionId;

    private Date createTime;

    private static final long serialVersionUID = 1L;
}
