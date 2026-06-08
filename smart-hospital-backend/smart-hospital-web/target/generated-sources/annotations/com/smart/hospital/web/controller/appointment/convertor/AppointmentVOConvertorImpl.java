package com.smart.hospital.web.controller.appointment.convertor;

import com.smart.hospital.dao.hospital.pojo.AppointmentPO;
import com.smart.hospital.web.controller.appointment.vo.AppointmentCreateReqVO;
import com.smart.hospital.web.controller.appointment.vo.AppointmentVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T18:06:53+0800",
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
