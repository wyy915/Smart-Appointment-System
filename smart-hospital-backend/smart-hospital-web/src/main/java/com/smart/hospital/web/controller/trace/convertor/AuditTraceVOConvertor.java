package com.smart.hospital.web.controller.trace.convertor;

import com.smart.hospital.dao.trace.pojo.AuditTraceLogPO;
import com.smart.hospital.web.controller.trace.vo.AuditTraceLogReqVO;
import com.smart.hospital.web.controller.trace.vo.AuditTraceLogVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AuditTraceVOConvertor {

    AuditTraceVOConvertor INSTANCE = Mappers.getMapper(AuditTraceVOConvertor.class);

    AuditTraceLogPO reqToPO(AuditTraceLogReqVO reqVO);

    AuditTraceLogVO toVO(AuditTraceLogPO po);

    List<AuditTraceLogVO> toVOS(List<AuditTraceLogPO> pos);
}
