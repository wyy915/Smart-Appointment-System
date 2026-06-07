package com.smart.hospital.web.controller.report.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("医生接诊统计展示对象")
public class DoctorVisitStatVO {

    @ApiModelProperty("统计日期")
    private Date statDate;

    @ApiModelProperty("医生ID")
    private Long doctorId;

    @ApiModelProperty("医生姓名")
    private String doctorName;

    @ApiModelProperty("科室名称")
    private String deptName;

    @ApiModelProperty("接诊数量")
    private Integer visitCount;
}
