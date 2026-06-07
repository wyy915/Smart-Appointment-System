package com.smart.hospital.web.controller.report.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("每日预约统计展示对象")
public class DailyAppointmentStatVO {

    @ApiModelProperty("统计日期")
    private Date statDate;

    @ApiModelProperty("总预约数")
    private Integer totalAppointmentCount;

    @ApiModelProperty("待支付数")
    private Integer pendingPaymentCount;

    @ApiModelProperty("待就诊数")
    private Integer waitingVisitCount;

    @ApiModelProperty("已完成数")
    private Integer completedCount;

    @ApiModelProperty("已取消数")
    private Integer cancelledCount;
}
