package com.smart.hospital.web.controller.schedule.convertor;

import com.smart.hospital.dao.hospital.pojo.DoctorSchedulePO;
import com.smart.hospital.web.controller.schedule.vo.DoctorScheduleReqVO;
import com.smart.hospital.web.controller.schedule.vo.DoctorScheduleVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DoctorScheduleVOConvertor {

    DoctorScheduleVOConvertor INSTANCE = Mappers.getMapper(DoctorScheduleVOConvertor.class);

    DoctorSchedulePO reqToPO(DoctorScheduleReqVO vo);

    DoctorScheduleVO toVO(DoctorSchedulePO po);

    List<DoctorScheduleVO> toVOS(List<DoctorSchedulePO> pos);
}
