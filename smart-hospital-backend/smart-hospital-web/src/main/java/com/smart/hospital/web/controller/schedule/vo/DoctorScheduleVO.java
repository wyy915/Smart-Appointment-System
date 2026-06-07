package com.smart.hospital.web.controller.schedule.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@ApiModel("排班展示对象")
public class DoctorScheduleVO {

    @ApiModelProperty("排班ID")
    private Long id;

    @ApiModelProperty("医生ID")
    private Long doctorId;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("排班日期")
    private Date scheduleDate;

    @ApiModelProperty("时段")
    private Integer timeSlot;

    @ApiModelProperty("开始时间")
    private String startTime;

    @ApiModelProperty("结束时间")
    private String endTime;

    @ApiModelProperty("总号源")
    private Integer sourceTotal;

    @ApiModelProperty("已用号源")
    private Integer sourceUsed;

    @ApiModelProperty("挂号费")
    private BigDecimal registrationFee;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;
}
