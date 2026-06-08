package com.smart.hospital.web.controller.trace.convertor;

import com.smart.hospital.dao.trace.pojo.AttachmentManifestPO;
import com.smart.hospital.web.controller.trace.vo.AttachmentManifestReqVO;
import com.smart.hospital.web.controller.trace.vo.AttachmentManifestVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AttachmentManifestVOConvertor {

    AttachmentManifestVOConvertor INSTANCE = Mappers.getMapper(AttachmentManifestVOConvertor.class);

    AttachmentManifestPO reqToPO(AttachmentManifestReqVO reqVO);

    AttachmentManifestVO toVO(AttachmentManifestPO po);

    List<AttachmentManifestVO> toVOS(List<AttachmentManifestPO> pos);
}
