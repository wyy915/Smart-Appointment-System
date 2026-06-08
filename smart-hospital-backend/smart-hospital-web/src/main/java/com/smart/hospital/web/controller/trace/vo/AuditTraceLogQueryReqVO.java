package com.smart.hospital.web.controller.trace.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@ApiModel("审计日志列表查询入参")
public class AuditTraceLogQueryReqVO {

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

    @ApiModelProperty("操作用户ID")
    private Long operatorUserId;

    @ApiModelProperty("开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date beginCreateTime;

    @ApiModelProperty("结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endCreateTime;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
