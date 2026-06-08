package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("手术会话展示对象")
public class SurgerySessionVO {

    @ApiModelProperty("会话ID")
    private Long id;

    @ApiModelProperty("会话编号")
    private String sessionNo;

    @ApiModelProperty("病例ID")
    private Long caseId;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("方案版本ID")
    private Long planVersionId;

    @ApiModelProperty("标定版本ID")
    private Long calibrationVersionId;

    @ApiModelProperty("会话类型")
    private Integer sessionType;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("开始时间")
    private Date startTime;

    @ApiModelProperty("结束时间")
    private Date endTime;

    @ApiModelProperty("操作用户ID")
    private Long operatorId;

    @ApiModelProperty("手术医生ID")
    private Long surgeonId;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;
}
