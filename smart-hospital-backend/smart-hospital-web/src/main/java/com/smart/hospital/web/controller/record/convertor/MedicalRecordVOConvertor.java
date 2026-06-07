package com.smart.hospital.web.controller.record.convertor;

import com.smart.hospital.dao.hospital.pojo.MedicalRecordPO;
import com.smart.hospital.web.controller.record.vo.MedicalRecordCreateReqVO;
import com.smart.hospital.web.controller.record.vo.MedicalRecordVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface MedicalRecordVOConvertor {

    MedicalRecordVOConvertor INSTANCE = Mappers.getMapper(MedicalRecordVOConvertor.class);

    MedicalRecordPO reqToPO(MedicalRecordCreateReqVO vo);

    MedicalRecordVO toVO(MedicalRecordPO po);

    List<MedicalRecordVO> toVOS(List<MedicalRecordPO> pos);
}
