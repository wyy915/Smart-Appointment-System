package com.smart.hospital.dao.report.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 医生接诊统计查询对象，对应视图 v_report_doctor_visit_stats。
 */
@Data
public class DoctorVisitStatPO implements Serializable {

    private Date statDate;

    private Long doctorId;

    private String doctorName;

    private String deptName;

    private Integer visitCount;

    private static final long serialVersionUID = 1L;
}
