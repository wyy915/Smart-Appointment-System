package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("标定版本发布入参")
public class CalibrationVersionPublishReqVO {

    @ApiModelProperty("标定版本ID")
    private Long versionId;

    @ApiModelProperty("发布人用户ID")
    private Long publishedBy;
}
