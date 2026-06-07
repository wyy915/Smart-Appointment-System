package com.smart.hospital.web.controller.doctor.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("医生列表查询入参")
public class DoctorQueryReqVO {

    @ApiModelProperty("关键字")
    private String keywords;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
