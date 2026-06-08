package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@ApiModel("手术会话列表查询入参")
public class SurgerySessionQueryReqVO {

    @ApiModelProperty("病例ID")
    private Long caseId;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("会话类型")
    private Integer sessionType;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("操作用户ID")
    private Long operatorId;

    @ApiModelProperty("手术医生ID")
    private Long surgeonId;

    @ApiModelProperty("开始时间起")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date beginStartTime;

    @ApiModelProperty("开始时间止")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endStartTime;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
