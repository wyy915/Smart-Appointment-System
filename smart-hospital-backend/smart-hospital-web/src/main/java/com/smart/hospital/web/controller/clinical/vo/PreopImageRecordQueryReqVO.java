package com.smart.hospital.web.controller.clinical.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("术前影像记录列表查询入参")
public class PreopImageRecordQueryReqVO {

    @ApiModelProperty("病例ID")
    private Long caseId;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("影像类型")
    private String modality;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("关键字")
    private String keywords;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
