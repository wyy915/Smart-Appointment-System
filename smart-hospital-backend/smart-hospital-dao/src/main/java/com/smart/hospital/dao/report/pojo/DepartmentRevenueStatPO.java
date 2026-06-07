package com.smart.hospital.dao.report.pojo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 科室收入统计查询对象，对应视图 v_report_department_revenue_stats。
 */
@Data
public class DepartmentRevenueStatPO implements Serializable {

    private Date statDate;

    private Long departmentId;

    private String deptName;

    private Integer paidOrderCount;

    private BigDecimal totalPaidAmount;

    private static final long serialVersionUID = 1L;
}
