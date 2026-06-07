package com.smart.hospital.web.controller.schedule.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@ApiModel("排班查询入参")
public class DoctorScheduleQueryReqVO {

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("医生ID")
    private Long doctorId;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("开始日期")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date beginScheduleDate;

    @ApiModelProperty("结束日期")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endScheduleDate;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
