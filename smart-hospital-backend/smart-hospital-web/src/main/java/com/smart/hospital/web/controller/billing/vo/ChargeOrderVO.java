package com.smart.hospital.web.controller.billing.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@ApiModel("收费单展示对象")
public class ChargeOrderVO {

    @ApiModelProperty("收费单ID")
    private Long id;

    @ApiModelProperty("收费单号")
    private String orderNo;

    @ApiModelProperty("预约ID")
    private Long appointmentId;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("医生ID")
    private Long doctorId;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("收费类型")
    private Integer chargeType;

    @ApiModelProperty("原始金额")
    private BigDecimal orderAmount;

    @ApiModelProperty("优惠金额")
    private BigDecimal discountAmount;

    @ApiModelProperty("应付金额")
    private BigDecimal payableAmount;

    @ApiModelProperty("实付金额")
    private BigDecimal paidAmount;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("收费员ID")
    private Long cashierUserId;

    @ApiModelProperty("支付时间")
    private Date payTime;

    @ApiModelProperty("备注")
    private String remark;
}
