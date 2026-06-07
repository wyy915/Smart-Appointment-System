package com.life.bank.palm.web.controller.schedule.convertor;

import com.life.bank.palm.dao.hospital.pojo.DoctorSchedulePO;
import com.life.bank.palm.web.controller.schedule.vo.DoctorScheduleReqVO;
import com.life.bank.palm.web.controller.schedule.vo.DoctorScheduleVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-06T13:33:38+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_471 (Oracle Corporation)"
)
public class DoctorScheduleVOConvertorImpl implements DoctorScheduleVOConvertor {

    @Override
    public DoctorSchedulePO reqToPO(DoctorScheduleReqVO vo) {
        if ( vo == null ) {
            return null;
        }

        DoctorSchedulePO doctorSchedulePO = new DoctorSchedulePO();

        doctorSchedulePO.setId( vo.getId() );
        doctorSchedulePO.setDoctorId( vo.getDoctorId() );
        doctorSchedulePO.setDepartmentId( vo.getDepartmentId() );
        doctorSchedulePO.setScheduleDate( vo.getScheduleDate() );
        doctorSchedulePO.setTimeSlot( vo.getTimeSlot() );
        doctorSchedulePO.setStartTime( vo.getStartTime() );
        doctorSchedulePO.setEndTime( vo.getEndTime() );
        doctorSchedulePO.setSourceTotal( vo.getSourceTotal() );
        doctorSchedulePO.setSourceUsed( vo.getSourceUsed() );
        doctorSchedulePO.setRegistrationFee( vo.getRegistrationFee() );
        doctorSchedulePO.setStatus( vo.getStatus() );
        doctorSchedulePO.setRemark( vo.getRemark() );

        return doctorSchedulePO;
    }

    @Override
    public DoctorScheduleVO toVO(DoctorSchedulePO po) {
        if ( po == null ) {
            return null;
        }

        DoctorScheduleVO doctorScheduleVO = new DoctorScheduleVO();

        doctorScheduleVO.setId( po.getId() );
        doctorScheduleVO.setDoctorId( po.getDoctorId() );
        doctorScheduleVO.setDepartmentId( po.getDepartmentId() );
        doctorScheduleVO.setScheduleDate( po.getScheduleDate() );
        doctorScheduleVO.setTimeSlot( po.getTimeSlot() );
        doctorScheduleVO.setStartTime( po.getStartTime() );
        doctorScheduleVO.setEndTime( po.getEndTime() );
        doctorScheduleVO.setSourceTotal( po.getSourceTotal() );
        doctorScheduleVO.setSourceUsed( po.getSourceUsed() );
        doctorScheduleVO.setRegistrationFee( po.getRegistrationFee() );
        doctorScheduleVO.setStatus( po.getStatus() );
        doctorScheduleVO.setRemark( po.getRemark() );
        doctorScheduleVO.setCreateTime( po.getCreateTime() );
        doctorScheduleVO.setUpdateTime( po.getUpdateTime() );

        return doctorScheduleVO;
    }

    @Override
    public List<DoctorScheduleVO> toVOS(List<DoctorSchedulePO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<DoctorScheduleVO> list = new ArrayList<DoctorScheduleVO>( pos.size() );
        for ( DoctorSchedulePO doctorSchedulePO : pos ) {
            list.add( toVO( doctorSchedulePO ) );
        }

        return list;
    }
}
