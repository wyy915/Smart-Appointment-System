package com.smart.hospital.web.controller.trace.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("审计日志展示对象")
public class AuditTraceLogVO {

    @ApiModelProperty("审计日志ID")
    private Long id;

    @ApiModelProperty("业务类型")
    private String businessType;

    @ApiModelProperty("业务ID")
    private Long businessId;

    @ApiModelProperty("版本类型")
    private String versionType;

    @ApiModelProperty("版本ID")
    private Long versionId;

    @ApiModelProperty("动作类型")
    private String actionType;

    @ApiModelProperty("动作说明")
    private String actionDesc;

    @ApiModelProperty("操作用户ID")
    private Long operatorUserId;

    @ApiModelProperty("角色编码快照")
    private String operatorRoleCode;

    @ApiModelProperty("请求URI")
    private String requestUri;

    @ApiModelProperty("追踪ID")
    private String traceId;

    @ApiModelProperty("变更前快照")
    private String beforeSnapshot;

    @ApiModelProperty("变更后快照")
    private String afterSnapshot;

    @ApiModelProperty("创建时间")
    private Date createTime;
}
