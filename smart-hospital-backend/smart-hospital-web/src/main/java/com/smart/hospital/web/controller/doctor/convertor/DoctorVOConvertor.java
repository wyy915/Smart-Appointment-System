package com.smart.hospital.web.controller.doctor.convertor;

import com.smart.hospital.dao.hospital.pojo.DoctorPO;
import com.smart.hospital.web.controller.doctor.vo.DoctorReqVO;
import com.smart.hospital.web.controller.doctor.vo.DoctorVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DoctorVOConvertor {

    DoctorVOConvertor INSTANCE = Mappers.getMapper(DoctorVOConvertor.class);

    DoctorPO reqToPO(DoctorReqVO vo);

    DoctorVO toVO(DoctorPO po);

    List<DoctorVO> toVOS(List<DoctorPO> pos);
}
