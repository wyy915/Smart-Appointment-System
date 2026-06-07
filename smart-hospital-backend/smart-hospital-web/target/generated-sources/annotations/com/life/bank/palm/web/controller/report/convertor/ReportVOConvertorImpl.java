package com.life.bank.palm.web.controller.report.convertor;

import com.life.bank.palm.dao.report.pojo.DailyAppointmentStatPO;
import com.life.bank.palm.dao.report.pojo.DepartmentRevenueStatPO;
import com.life.bank.palm.dao.report.pojo.DoctorVisitStatPO;
import com.life.bank.palm.web.controller.report.vo.DailyAppointmentStatVO;
import com.life.bank.palm.web.controller.report.vo.DepartmentRevenueStatVO;
import com.life.bank.palm.web.controller.report.vo.DoctorVisitStatVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-06T13:33:38+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_471 (Oracle Corporation)"
)
public class ReportVOConvertorImpl implements ReportVOConvertor {

    @Override
    public DailyAppointmentStatVO toDailyVO(DailyAppointmentStatPO po) {
        if ( po == null ) {
            return null;
        }

        DailyAppointmentStatVO dailyAppointmentStatVO = new DailyAppointmentStatVO();

        dailyAppointmentStatVO.setStatDate( po.getStatDate() );
        dailyAppointmentStatVO.setTotalAppointmentCount( po.getTotalAppointmentCount() );
        dailyAppointmentStatVO.setPendingPaymentCount( po.getPendingPaymentCount() );
        dailyAppointmentStatVO.setWaitingVisitCount( po.getWaitingVisitCount() );
        dailyAppointmentStatVO.setCompletedCount( po.getCompletedCount() );
        dailyAppointmentStatVO.setCancelledCount( po.getCancelledCount() );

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

        departmentRevenueStatVO.setStatDate( po.getStatDate() );
        departmentRevenueStatVO.setDepartmentId( po.getDepartmentId() );
        departmentRevenueStatVO.setDeptName( po.getDeptName() );
        departmentRevenueStatVO.setPaidOrderCount( po.getPaidOrderCount() );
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

        doctorVisitStatVO.setStatDate( po.getStatDate() );
        doctorVisitStatVO.setDoctorId( po.getDoctorId() );
        doctorVisitStatVO.setDoctorName( po.getDoctorName() );
        doctorVisitStatVO.setDeptName( po.getDeptName() );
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
