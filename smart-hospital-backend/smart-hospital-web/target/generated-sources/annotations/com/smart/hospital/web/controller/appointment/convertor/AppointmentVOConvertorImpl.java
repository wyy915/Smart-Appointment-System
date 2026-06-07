package com.smart.hospital.web.controller.appointment.convertor;

import com.smart.hospital.dao.hospital.pojo.AppointmentPO;
import com.smart.hospital.web.controller.appointment.vo.AppointmentCreateReqVO;
import com.smart.hospital.web.controller.appointment.vo.AppointmentVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T14:34:13+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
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

        appointmentVO.setAppointmentDate( po.getAppointmentDate() );
        appointmentVO.setAppointmentNo( po.getAppointmentNo() );
        appointmentVO.setCancelReason( po.getCancelReason() );
        appointmentVO.setDepartmentId( po.getDepartmentId() );
        appointmentVO.setDoctorId( po.getDoctorId() );
        appointmentVO.setFinishTime( po.getFinishTime() );
        appointmentVO.setId( po.getId() );
        appointmentVO.setOrderTime( po.getOrderTime() );
        appointmentVO.setPatientId( po.getPatientId() );
        appointmentVO.setPayTime( po.getPayTime() );
        appointmentVO.setQueueNo( po.getQueueNo() );
        appointmentVO.setRegistrationFee( po.getRegistrationFee() );
        appointmentVO.setRemark( po.getRemark() );
        appointmentVO.setScheduleId( po.getScheduleId() );
        appointmentVO.setStatus( po.getStatus() );
        appointmentVO.setSymptomDesc( po.getSymptomDesc() );
        appointmentVO.setTimeSlot( po.getTimeSlot() );
        appointmentVO.setVisitTime( po.getVisitTime() );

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
