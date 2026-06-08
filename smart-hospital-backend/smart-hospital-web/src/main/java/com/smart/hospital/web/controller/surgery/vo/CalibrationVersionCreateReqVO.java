package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("标定版本新增入参")
public class CalibrationVersionCreateReqVO {

    @ApiModelProperty("标定记录ID")
    private Long calibrationRecordId;

    @ApiModelProperty("来源版本ID")
    private Long sourceVersionId;

    @ApiModelProperty("标定参数快照")
    private String parameterSnapshot;

    @ApiModelProperty("参数哈希")
    private String parameterHash;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("创建人用户ID")
    private Long createdBy;

    @ApiModelProperty("备注")
    private String remark;
}
