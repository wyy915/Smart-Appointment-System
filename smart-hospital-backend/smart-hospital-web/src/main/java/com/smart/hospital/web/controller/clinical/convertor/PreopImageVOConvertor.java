package com.smart.hospital.web.controller.clinical.convertor;

import com.smart.hospital.dao.clinical.pojo.PreopImageFilePO;
import com.smart.hospital.dao.clinical.pojo.PreopImageRecordPO;
import com.smart.hospital.web.controller.clinical.vo.PreopImageFileReqVO;
import com.smart.hospital.web.controller.clinical.vo.PreopImageFileVO;
import com.smart.hospital.web.controller.clinical.vo.PreopImageRecordReqVO;
import com.smart.hospital.web.controller.clinical.vo.PreopImageRecordVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface PreopImageVOConvertor {

    PreopImageVOConvertor INSTANCE = Mappers.getMapper(PreopImageVOConvertor.class);

    PreopImageRecordPO recordReqToPO(PreopImageRecordReqVO reqVO);

    PreopImageFilePO fileReqToPO(PreopImageFileReqVO reqVO);

    PreopImageRecordVO toRecordVO(PreopImageRecordPO po);

    List<PreopImageRecordVO> toRecordVOS(List<PreopImageRecordPO> pos);

    PreopImageFileVO toFileVO(PreopImageFilePO po);

    List<PreopImageFileVO> toFileVOS(List<PreopImageFilePO> pos);
}
