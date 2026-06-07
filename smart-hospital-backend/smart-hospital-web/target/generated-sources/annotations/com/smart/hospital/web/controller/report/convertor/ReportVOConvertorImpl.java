package com.smart.hospital.web.controller.report.convertor;

import com.smart.hospital.dao.report.pojo.DailyAppointmentStatPO;
import com.smart.hospital.dao.report.pojo.DepartmentRevenueStatPO;
import com.smart.hospital.dao.report.pojo.DoctorVisitStatPO;
import com.smart.hospital.web.controller.report.vo.DailyAppointmentStatVO;
import com.smart.hospital.web.controller.report.vo.DepartmentRevenueStatVO;
import com.smart.hospital.web.controller.report.vo.DoctorVisitStatVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T14:34:13+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class ReportVOConvertorImpl implements ReportVOConvertor {

    @Override
    public DailyAppointmentStatVO toDailyVO(DailyAppointmentStatPO po) {
        if ( po == null ) {
            return null;
        }

        DailyAppointmentStatVO dailyAppointmentStatVO = new DailyAppointmentStatVO();

        dailyAppointmentStatVO.setCancelledCount( po.getCancelledCount() );
        dailyAppointmentStatVO.setCompletedCount( po.getCompletedCount() );
        dailyAppointmentStatVO.setPendingPaymentCount( po.getPendingPaymentCount() );
        dailyAppointmentStatVO.setStatDate( po.getStatDate() );
        dailyAppointmentStatVO.setTotalAppointmentCount( po.getTotalAppointmentCount() );
        dailyAppointmentStatVO.setWaitingVisitCount( po.getWaitingVisitCount() );

        return dailyAppointmentStatVO;
    }

    @Override
    public List<DailyAppointmentStatVO> toDailyVOS(List<DailyAppointmentStatPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<DailyAppointmentStatVO> list = new ArrayList<DailyAppointmentStatVO>( pos.size() );
        for ( DailyAppointmentStatPO dailyAppointmentStatPO : pos ) {
            list.add( toDailyVO( dailyAppointmentStatPO ) );
        }

        return list;
    }

    @Override
    public DepartmentRevenueStatVO toDepartmentVO(DepartmentRevenueStatPO po) {
        if ( po == null ) {
            return null;
        }

        DepartmentRevenueStatVO departmentRevenueStatVO = new DepartmentRevenueStatVO();

        departmentRevenueStatVO.setDepartmentId( po.getDepartmentId() );
        departmentRevenueStatVO.setDeptName( po.getDeptName() );
        departmentRevenueStatVO.setPaidOrderCount( po.getPaidOrderCount() );
        departmentRevenueStatVO.setStatDate( po.getStatDate() );
        departmentRevenueStatVO.setTotalPaidAmount( po.getTotalPaidAmount() );

        return departmentRevenueStatVO;
    }

    @Override
    public List<DepartmentRevenueStatVO> toDepartmentVOS(List<DepartmentRevenueStatPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<DepartmentRevenueStatVO> list = new ArrayList<DepartmentRevenueStatVO>( pos.size() );
        for ( DepartmentRevenueStatPO departmentRevenueStatPO : pos ) {
            list.add( toDepartmentVO( departmentRevenueStatPO ) );
        }

        return list;
    }

    @Override
    public DoctorVisitStatVO toDoctorVO(DoctorVisitStatPO po) {
        if ( po == null ) {
            return null;
        }

        DoctorVisitStatVO doctorVisitStatVO = new DoctorVisitStatVO();

        doctorVisitStatVO.setDeptName( po.getDeptName() );
        doctorVisitStatVO.setDoctorId( po.getDoctorId() );
        doctorVisitStatVO.setDoctorName( po.getDoctorName() );
        doctorVisitStatVO.setStatDate( po.getStatDate() );
        doctorVisitStatVO.setVisitCount( po.getVisitCount() );

        return doctorVisitStatVO;
    }

    @Override
    public List<DoctorVisitStatVO> toDoctorVOS(List<DoctorVisitStatPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<DoctorVisitStatVO> list = new ArrayList<DoctorVisitStatVO>( pos.size() );
        for ( DoctorVisitStatPO doctorVisitStatPO : pos ) {
            list.add( toDoctorVO( doctorVisitStatPO ) );
        }

        return list;
    }
}
