package com.smart.hospital.web.controller.appointment.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@ApiModel("预约查询入参")
public class AppointmentQueryReqVO {

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("医生ID")
    private Long doctorId;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("开始预约日期")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date beginAppointmentDate;

    @ApiModelProperty("结束预约日期")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endAppointmentDate;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
