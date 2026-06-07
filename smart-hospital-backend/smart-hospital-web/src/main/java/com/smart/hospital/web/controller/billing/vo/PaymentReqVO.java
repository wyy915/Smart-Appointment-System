package com.smart.hospital.web.controller.billing.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("收费支付入参")
public class PaymentReqVO {

    @ApiModelProperty("收费单ID")
    private Long chargeOrderId;

    @ApiModelProperty("支付方式")
    private Integer payMethod;

    @ApiModelProperty("收费员用户ID")
    private Long cashierUserId;

    @ApiModelProperty("交易流水号")
    private String transactionNo;

    @ApiModelProperty("备注")
    private String remark;
}
