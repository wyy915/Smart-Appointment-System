package com.smart.hospital.web.controller.surgery.convertor;

import com.smart.hospital.dao.surgery.pojo.SurgerySessionPO;
import com.smart.hospital.web.controller.surgery.vo.SurgerySessionReqVO;
import com.smart.hospital.web.controller.surgery.vo.SurgerySessionVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SurgerySessionVOConvertor {

    SurgerySessionVOConvertor INSTANCE = Mappers.getMapper(SurgerySessionVOConvertor.class);

    SurgerySessionPO reqToPO(SurgerySessionReqVO reqVO);

    SurgerySessionVO toVO(SurgerySessionPO po);

    List<SurgerySessionVO> toVOS(List<SurgerySessionPO> pos);
}
