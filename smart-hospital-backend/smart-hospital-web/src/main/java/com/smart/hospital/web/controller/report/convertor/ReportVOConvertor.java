package com.smart.hospital.web.controller.report.convertor;

import com.smart.hospital.dao.report.pojo.DailyAppointmentStatPO;
import com.smart.hospital.dao.report.pojo.DepartmentRevenueStatPO;
import com.smart.hospital.dao.report.pojo.DoctorVisitStatPO;
import com.smart.hospital.web.controller.report.vo.DailyAppointmentStatVO;
import com.smart.hospital.web.controller.report.vo.DepartmentRevenueStatVO;
import com.smart.hospital.web.controller.report.vo.DoctorVisitStatVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ReportVOConvertor {

    ReportVOConvertor INSTANCE = Mappers.getMapper(ReportVOConvertor.class);

    DailyAppointmentStatVO toDailyVO(DailyAppointmentStatPO po);

    List<DailyAppointmentStatVO> toDailyVOS(List<DailyAppointmentStatPO> pos);

    DepartmentRevenueStatVO toDepartmentVO(DepartmentRevenueStatPO po);

    List<DepartmentRevenueStatVO> toDepartmentVOS(List<DepartmentRevenueStatPO> pos);

    DoctorVisitStatVO toDoctorVO(DoctorVisitStatPO po);

    List<DoctorVisitStatVO> toDoctorVOS(List<DoctorVisitStatPO> pos);
}
