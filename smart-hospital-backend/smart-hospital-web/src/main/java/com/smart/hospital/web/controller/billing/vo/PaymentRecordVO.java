package com.smart.hospital.web.controller.billing.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@ApiModel("支付记录展示对象")
public class PaymentRecordVO {

    @ApiModelProperty("支付记录ID")
    private Long id;

    @ApiModelProperty("支付流水号")
    private String paymentNo;

    @ApiModelProperty("收费单ID")
    private Long chargeOrderId;

    @ApiModelProperty("预约ID")
    private Long appointmentId;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("支付方式")
    private Integer payMethod;

    @ApiModelProperty("支付金额")
    private BigDecimal payAmount;

    @ApiModelProperty("支付状态")
    private Integer paymentStatus;

    @ApiModelProperty("交易流水号")
    private String transactionNo;

    @ApiModelProperty("收费员ID")
    private Long cashierUserId;

    @ApiModelProperty("支付时间")
    private Date payTime;

    @ApiModelProperty("备注")
    private String remark;
}
