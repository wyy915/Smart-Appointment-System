package com.smart.hospital.web.controller.clinical.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("病例列表查询入参")
public class PatientCaseQueryReqVO {

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("主治医生ID")
    private Long attendingDoctorId;

    @ApiModelProperty("责任工程师用户ID")
    private Long responsibleEngineerId;

    @ApiModelProperty("病例状态")
    private Integer caseStatus;

    @ApiModelProperty("关键字")
    private String keywords;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
