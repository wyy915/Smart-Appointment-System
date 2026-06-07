package com.smart.hospital.dao.system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 操作日志实体，对应表 sys_operation_log。
 */
@Data
public class SysOperationLogPO implements Serializable {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 操作人用户 ID
     */
    private Long userId;

    /**
     * 模块名
     */
    private String moduleName;

    /**
     * 操作类型
     */
    private String operationType;

    /**
     * 业务单号
     */
    private String businessNo;

    /**
     * 请求方法
     */
    private String requestMethod;

    /**
     * 请求路径
     */
    private String requestUri;

    /**
     * 操作描述
     */
    private String operationDesc;

    /**
     * 操作状态：1-成功 0-失败
     */
    private Integer operationStatus;

    /**
     * 执行耗时（毫秒）
     */
    private Integer costTimeMs;

    /**
     * 创建时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}
