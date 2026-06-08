package com.smart.hospital.web.controller.trace.convertor;

import com.smart.hospital.dao.trace.pojo.SurgeryProcedureLogPO;
import com.smart.hospital.web.controller.trace.vo.SurgeryProcedureLogReqVO;
import com.smart.hospital.web.controller.trace.vo.SurgeryProcedureLogVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SurgeryProcedureLogVOConvertor {

    SurgeryProcedureLogVOConvertor INSTANCE = Mappers.getMapper(SurgeryProcedureLogVOConvertor.class);

    SurgeryProcedureLogPO reqToPO(SurgeryProcedureLogReqVO reqVO);

    SurgeryProcedureLogVO toVO(SurgeryProcedureLogPO po);

    List<SurgeryProcedureLogVO> toVOS(List<SurgeryProcedureLogPO> pos);
}
