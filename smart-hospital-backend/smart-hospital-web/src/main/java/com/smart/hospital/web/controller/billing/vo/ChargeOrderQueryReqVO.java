package com.smart.hospital.web.controller.billing.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@ApiModel("收费单查询入参")
public class ChargeOrderQueryReqVO {

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("医生ID")
    private Long doctorId;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("收费类型")
    private Integer chargeType;

    @ApiModelProperty("开始创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date beginCreateTime;

    @ApiModelProperty("结束创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endCreateTime;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
