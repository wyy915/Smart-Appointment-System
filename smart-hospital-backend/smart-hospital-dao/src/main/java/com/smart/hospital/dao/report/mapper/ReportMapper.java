package com.smart.hospital.dao.report.mapper;

import com.smart.hospital.dao.report.pojo.DailyAppointmentStatPO;
import com.smart.hospital.dao.report.pojo.DepartmentRevenueStatPO;
import com.smart.hospital.dao.report.pojo.DoctorVisitStatPO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 报表查询 Mapper。
 */
public interface ReportMapper {

    List<DailyAppointmentStatPO> queryDailyAppointmentStats(@Param("beginDate") Date beginDate,
                                                            @Param("endDate") Date endDate);

    List<DepartmentRevenueStatPO> queryDepartmentRevenueStats(@Param("beginDate") Date beginDate,
                                                              @Param("endDate") Date endDate,
                                                              @Param("departmentId") Long departmentId);

    List<DoctorVisitStatPO> queryDoctorVisitStats(@Param("beginDate") Date beginDate,
                                                  @Param("endDate") Date endDate,
                                                  @Param("doctorId") Long doctorId);
}
