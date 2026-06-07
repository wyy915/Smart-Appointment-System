package com.smart.hospital.web.controller.billing.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@ApiModel("支付记录查询入参")
public class PaymentRecordQueryReqVO {

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("预约ID")
    private Long appointmentId;

    @ApiModelProperty("支付状态")
    private Integer paymentStatus;

    @ApiModelProperty("支付方式")
    private Integer payMethod;

    @ApiModelProperty("开始支付时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date beginPayTime;

    @ApiModelProperty("结束支付时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endPayTime;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
