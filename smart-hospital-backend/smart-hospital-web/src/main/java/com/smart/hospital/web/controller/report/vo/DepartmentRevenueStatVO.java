package com.smart.hospital.web.controller.report.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@ApiModel("科室收入统计展示对象")
public class DepartmentRevenueStatVO {

    @ApiModelProperty("统计日期")
    private Date statDate;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("科室名称")
    private String deptName;

    @ApiModelProperty("已支付订单数")
    private Integer paidOrderCount;

    @ApiModelProperty("总收入")
    private BigDecimal totalPaidAmount;
}
