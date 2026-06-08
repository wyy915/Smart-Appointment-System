package com.smart.hospital.web.controller.clinical.convertor;

import com.smart.hospital.dao.clinical.pojo.PatientCasePO;
import com.smart.hospital.web.controller.clinical.vo.PatientCaseReqVO;
import com.smart.hospital.web.controller.clinical.vo.PatientCaseVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PatientCaseVOConvertor {

    PatientCaseVOConvertor INSTANCE = Mappers.getMapper(PatientCaseVOConvertor.class);

    PatientCasePO reqToPO(PatientCaseReqVO reqVO);

    PatientCaseVO toVO(PatientCasePO po);

    List<PatientCaseVO> toVOS(List<PatientCasePO> pos);
}
