package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("手术方案版本新增入参")
public class SurgicalPlanVersionCreateReqVO {

    @ApiModelProperty("方案ID")
    private Long planId;

    @ApiModelProperty("来源版本ID")
    private Long sourceVersionId;

    @ApiModelProperty("方案摘要")
    private String planSummary;

    @ApiModelProperty("方案内容")
    private String planContent;

    @ApiModelProperty("方案哈希")
    private String planHash;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("创建人用户ID")
    private Long createdBy;

    @ApiModelProperty("备注")
    private String remark;
}
