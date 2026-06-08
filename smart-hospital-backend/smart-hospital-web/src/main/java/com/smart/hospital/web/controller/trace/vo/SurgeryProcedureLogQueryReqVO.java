package com.smart.hospital.web.controller.trace.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@ApiModel("手术过程日志列表查询入参")
public class SurgeryProcedureLogQueryReqVO {

    @ApiModelProperty("会话ID")
    private Long sessionId;

    @ApiModelProperty("事件类型")
    private String eventType;

    @ApiModelProperty("事件级别")
    private Integer eventLevel;

    @ApiModelProperty("操作用户ID")
    private Long operatorId;

    @ApiModelProperty("开始日志时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date beginLogTime;

    @ApiModelProperty("结束日志时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endLogTime;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
