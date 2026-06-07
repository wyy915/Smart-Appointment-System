package com.smart.hospital.web.controller.record.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("病历查询入参")
public class MedicalRecordQueryReqVO {

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("医生ID")
    private Long doctorId;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("关键字")
    private String keywords;
}
