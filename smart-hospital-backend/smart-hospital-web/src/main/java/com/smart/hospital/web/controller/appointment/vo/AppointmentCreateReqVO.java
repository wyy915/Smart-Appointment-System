package com.smart.hospital.web.controller.appointment.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("预约创建入参")
public class AppointmentCreateReqVO {

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("排班ID")
    private Long scheduleId;

    @ApiModelProperty("症状描述")
    private String symptomDesc;

    @ApiModelProperty("备注")
    private String remark;
}
