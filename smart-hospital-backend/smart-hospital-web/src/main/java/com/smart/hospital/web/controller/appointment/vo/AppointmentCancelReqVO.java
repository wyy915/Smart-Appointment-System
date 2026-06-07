package com.smart.hospital.web.controller.appointment.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("预约取消入参")
public class AppointmentCancelReqVO {

    @ApiModelProperty("预约ID")
    private Long appointmentId;

    @ApiModelProperty("取消原因")
    private String cancelReason;
}
