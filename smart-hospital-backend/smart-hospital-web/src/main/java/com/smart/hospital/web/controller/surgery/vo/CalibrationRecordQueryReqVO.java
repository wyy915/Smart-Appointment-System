package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("标定主记录列表查询入参")
public class CalibrationRecordQueryReqVO {

    @ApiModelProperty("病例ID")
    private Long caseId;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("标定类型")
    private Integer calibrationType;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
