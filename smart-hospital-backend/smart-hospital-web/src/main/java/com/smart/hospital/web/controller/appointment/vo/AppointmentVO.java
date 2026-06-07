package com.smart.hospital.web.controller.appointment.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@ApiModel("预约展示对象")
public class AppointmentVO {

    @ApiModelProperty("预约ID")
    private Long id;

    @ApiModelProperty("预约单号")
    private String appointmentNo;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("排班ID")
    private Long scheduleId;

    @ApiModelProperty("医生ID")
    private Long doctorId;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("预约日期")
    private Date appointmentDate;

    @ApiModelProperty("时段")
    private Integer timeSlot;

    @ApiModelProperty("排队号")
    private Integer queueNo;

    @ApiModelProperty("挂号费")
    private BigDecimal registrationFee;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("症状描述")
    private String symptomDesc;

    @ApiModelProperty("取消原因")
    private String cancelReason;

    @ApiModelProperty("下单时间")
    private Date orderTime;

    @ApiModelProperty("支付时间")
    private Date payTime;

    @ApiModelProperty("就诊时间")
    private Date visitTime;

    @ApiModelProperty("完成时间")
    private Date finishTime;

    @ApiModelProperty("备注")
    private String remark;
}
