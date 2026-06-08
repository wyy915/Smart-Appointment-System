package com.smart.hospital.web.controller.surgery.convertor;

import com.smart.hospital.dao.surgery.pojo.SurgicalPlanPO;
import com.smart.hospital.dao.surgery.pojo.SurgicalPlanVersionPO;
import com.smart.hospital.web.controller.surgery.vo.SurgicalPlanReqVO;
import com.smart.hospital.web.controller.surgery.vo.SurgicalPlanVO;
import com.smart.hospital.web.controller.surgery.vo.SurgicalPlanVersionCreateReqVO;
import com.smart.hospital.web.controller.surgery.vo.SurgicalPlanVersionVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SurgicalPlanVOConvertor {

    SurgicalPlanVOConvertor INSTANCE = Mappers.getMapper(SurgicalPlanVOConvertor.class);

    SurgicalPlanPO recordReqToPO(SurgicalPlanReqVO reqVO);

    SurgicalPlanVersionPO versionCreateReqToPO(SurgicalPlanVersionCreateReqVO reqVO);

    SurgicalPlanVO toRecordVO(SurgicalPlanPO po);

    List<SurgicalPlanVO> toRecordVOS(List<SurgicalPlanPO> pos);

    SurgicalPlanVersionVO toVersionVO(SurgicalPlanVersionPO po);

    List<SurgicalPlanVersionVO> toVersionVOS(List<SurgicalPlanVersionPO> pos);
}
