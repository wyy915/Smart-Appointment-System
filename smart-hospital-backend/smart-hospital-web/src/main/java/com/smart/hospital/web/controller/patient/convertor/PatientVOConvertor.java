package com.smart.hospital.web.controller.patient.convertor;

import com.smart.hospital.dao.hospital.pojo.PatientPO;
import com.smart.hospital.web.controller.patient.vo.PatientReqVO;
import com.smart.hospital.web.controller.patient.vo.PatientVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PatientVOConvertor {

    PatientVOConvertor INSTANCE = Mappers.getMapper(PatientVOConvertor.class);

    PatientPO reqToPO(PatientReqVO vo);

    PatientVO toVO(PatientPO po);

    List<PatientVO> toVOS(List<PatientPO> pos);
}
