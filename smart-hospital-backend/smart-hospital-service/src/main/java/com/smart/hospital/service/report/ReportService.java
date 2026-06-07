package com.smart.hospital.service.report;

import com.smart.hospital.dao.report.mapper.ReportMapper;
import com.smart.hospital.dao.report.pojo.DailyAppointmentStatPO;
import com.smart.hospital.dao.report.pojo.DepartmentRevenueStatPO;
import com.smart.hospital.dao.report.pojo.DoctorVisitStatPO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 统计报表服务。
 */
@Service
public class ReportService {

    @Autowired
    private ReportMapper reportMapper;

    public List<DailyAppointmentStatPO> queryDailyAppointmentStats(Date beginDate, Date endDate) {
        return reportMapper.queryDailyAppointmentStats(beginDate, endDate);
    }

    public List<DepartmentRevenueStatPO> queryDepartmentRevenueStats(Date beginDate, Date endDate, Long departmentId) {
        return reportMapper.queryDepartmentRevenueStats(beginDate, endDate, departmentId);
    }

    public List<DoctorVisitStatPO> queryDoctorVisitStats(Date beginDate, Date endDate, Long doctorId) {
        return reportMapper.queryDoctorVisitStats(beginDate, endDate, doctorId);
    }
}
