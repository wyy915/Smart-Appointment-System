package com.smart.hospital.web.controller.appointment.convertor;

import com.smart.hospital.dao.hospital.pojo.AppointmentPO;
import com.smart.hospital.web.controller.appointment.vo.AppointmentCreateReqVO;
import com.smart.hospital.web.controller.appointment.vo.AppointmentVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AppointmentVOConvertor {

    AppointmentVOConvertor INSTANCE = Mappers.getMapper(AppointmentVOConvertor.class);

    AppointmentPO reqToPO(AppointmentCreateReqVO vo);

    AppointmentVO toVO(AppointmentPO po);

    List<AppointmentVO> toVOS(List<AppointmentPO> pos);
}
