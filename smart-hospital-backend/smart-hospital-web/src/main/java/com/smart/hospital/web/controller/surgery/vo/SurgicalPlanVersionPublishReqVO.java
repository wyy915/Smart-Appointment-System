package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("手术方案版本发布入参")
public class SurgicalPlanVersionPublishReqVO {

    @ApiModelProperty("方案版本ID")
    private Long versionId;

    @ApiModelProperty("审核人用户ID")
    private Long reviewedBy;

    @ApiModelProperty("发布人用户ID")
    private Long publishedBy;
}
