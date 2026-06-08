package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("标定主记录展示对象")
public class CalibrationRecordVO {

    @ApiModelProperty("标定记录ID")
    private Long id;

    @ApiModelProperty("标定编号")
    private String calibrationNo;

    @ApiModelProperty("病例ID")
    private Long caseId;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("机器人设备编码")
    private String robotDeviceCode;

    @ApiModelProperty("标定类型")
    private Integer calibrationType;

    @ApiModelProperty("当前版本ID")
    private Long currentVersionId;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("操作人用户ID")
    private Long operatorId;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;
}
