package com.smart.hospital.dao.report.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 每日预约统计查询对象，对应视图 v_report_daily_appointment_stats。
 */
@Data
public class DailyAppointmentStatPO implements Serializable {

    private Date statDate;

    private Integer totalAppointmentCount;

    private Integer pendingPaymentCount;

    private Integer waitingVisitCount;

    private Integer completedCount;

    private Integer cancelledCount;

    private static final long serialVersionUID = 1L;
}
