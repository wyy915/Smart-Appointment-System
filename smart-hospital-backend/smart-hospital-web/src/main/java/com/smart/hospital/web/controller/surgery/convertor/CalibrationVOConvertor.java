package com.smart.hospital.web.controller.surgery.convertor;

import com.smart.hospital.dao.surgery.pojo.CalibrationRecordPO;
import com.smart.hospital.dao.surgery.pojo.CalibrationVersionPO;
import com.smart.hospital.web.controller.surgery.vo.CalibrationRecordReqVO;
import com.smart.hospital.web.controller.surgery.vo.CalibrationRecordVO;
import com.smart.hospital.web.controller.surgery.vo.CalibrationVersionCreateReqVO;
import com.smart.hospital.web.controller.surgery.vo.CalibrationVersionVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CalibrationVOConvertor {

    CalibrationVOConvertor INSTANCE = Mappers.getMapper(CalibrationVOConvertor.class);

    CalibrationRecordPO recordReqToPO(CalibrationRecordReqVO reqVO);

    CalibrationVersionPO versionCreateReqToPO(CalibrationVersionCreateReqVO reqVO);

    CalibrationRecordVO toRecordVO(CalibrationRecordPO po);

    List<CalibrationRecordVO> toRecordVOS(List<CalibrationRecordPO> pos);

    CalibrationVersionVO toVersionVO(CalibrationVersionPO po);

    List<CalibrationVersionVO> toVersionVOS(List<CalibrationVersionPO> pos);
}
