package com.life.bank.palm.web.controller.appointment.convertor;

import com.life.bank.palm.dao.hospital.pojo.AppointmentPO;
import com.life.bank.palm.web.controller.appointment.vo.AppointmentCreateReqVO;
import com.life.bank.palm.web.controller.appointment.vo.AppointmentVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-06T13:33:38+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_471 (Oracle Corporation)"
)
public class AppointmentVOConvertorImpl implements AppointmentVOConvertor {

    @Override
    public AppointmentPO reqToPO(AppointmentCreateReqVO vo) {
        if ( vo == null ) {
            return null;
        }

        AppointmentPO appointmentPO = new AppointmentPO();

        appointmentPO.setPatientId( vo.getPatientId() );
        appointmentPO.setScheduleId( vo.getScheduleId() );
        appointmentPO.setSymptomDesc( vo.getSymptomDesc() );
        appointmentPO.setRemark( vo.getRemark() );

        return appointmentPO;
    }

    @Override
    public AppointmentVO toVO(AppointmentPO po) {
        if ( po == null ) {
            return null;
        }

        AppointmentVO appointmentVO = new AppointmentVO();

        appointmentVO.setId( po.getId() );
        appointmentVO.setAppointmentNo( po.getAppointmentNo() );
        appointmentVO.setPatientId( po.getPatientId() );
        appointmentVO.setScheduleId( po.getScheduleId() );
        appointmentVO.setDoctorId( po.getDoctorId() );
        appointmentVO.setDepartmentId( po.getDepartmentId() );
        appointmentVO.setAppointmentDate( po.getAppointmentDate() );
        appointmentVO.setTimeSlot( po.getTimeSlot() );
        appointmentVO.setQueueNo( po.getQueueNo() );
        appointmentVO.setRegistrationFee( po.getRegistrationFee() );
        appointmentVO.setStatus( po.getStatus() );
        appointmentVO.setSymptomDesc( po.getSymptomDesc() );
        appointmentVO.setCancelReason( po.getCancelReason() );
        appointmentVO.setOrderTime( po.getOrderTime() );
        appointmentVO.setPayTime( po.getPayTime() );
        appointmentVO.setVisitTime( po.getVisitTime() );
        appointmentVO.setFinishTime( po.getFinishTime() );
        appointmentVO.setRemark( po.getRemark() );

        return appointmentVO;
    }

    @Override
    public List<AppointmentVO> toVOS(List<AppointmentPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<AppointmentVO> list = new ArrayList<AppointmentVO>( pos.size() );
        for ( AppointmentPO appointmentPO : pos ) {
            list.add( toVO( appointmentPO ) );
        }

        return list;
    }
}
