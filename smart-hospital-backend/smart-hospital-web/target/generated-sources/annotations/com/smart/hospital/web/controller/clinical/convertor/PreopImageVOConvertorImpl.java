package com.smart.hospital.web.controller.clinical.convertor;

import com.smart.hospital.dao.clinical.pojo.PreopImageFilePO;
import com.smart.hospital.dao.clinical.pojo.PreopImageRecordPO;
import com.smart.hospital.web.controller.clinical.vo.PreopImageFileReqVO;
import com.smart.hospital.web.controller.clinical.vo.PreopImageFileVO;
import com.smart.hospital.web.controller.clinical.vo.PreopImageRecordReqVO;
import com.smart.hospital.web.controller.clinical.vo.PreopImageRecordVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-08T10:00:55+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class PreopImageVOConvertorImpl implements PreopImageVOConvertor {

    @Override
    public PreopImageRecordPO recordReqToPO(PreopImageRecordReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        PreopImageRecordPO preopImageRecordPO = new PreopImageRecordPO();

        preopImageRecordPO.setId( reqVO.getId() );
        preopImageRecordPO.setImageRecordNo( reqVO.getImageRecordNo() );
        preopImageRecordPO.setCaseId( reqVO.getCaseId() );
        preopImageRecordPO.setPatientId( reqVO.getPatientId() );
        preopImageRecordPO.setModality( reqVO.getModality() );
        preopImageRecordPO.setBodyPart( reqVO.getBodyPart() );
        preopImageRecordPO.setAcquisitionTime( reqVO.getAcquisitionTime() );
        preopImageRecordPO.setSourceHospital( reqVO.getSourceHospital() );
        preopImageRecordPO.setStudyUid( reqVO.getStudyUid() );
        preopImageRecordPO.setSeriesUid( reqVO.getSeriesUid() );
        preopImageRecordPO.setStatus( reqVO.getStatus() );
        preopImageRecordPO.setRemark( reqVO.getRemark() );

        return preopImageRecordPO;
    }

    @Override
    public PreopImageFilePO fileReqToPO(PreopImageFileReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        PreopImageFilePO preopImageFilePO = new PreopImageFilePO();

        preopImageFilePO.setImageRecordId( reqVO.getImageRecordId() );
        preopImageFilePO.setFileName( reqVO.getFileName() );
        preopImageFilePO.setFileType( reqVO.getFileType() );
        preopImageFilePO.setStorageUri( reqVO.getStorageUri() );
        preopImageFilePO.setStorageBucket( reqVO.getStorageBucket() );
        preopImageFilePO.setFileSize( reqVO.getFileSize() );
        preopImageFilePO.setSha256( reqVO.getSha256() );
        preopImageFilePO.setMimeType( reqVO.getMimeType() );
        preopImageFilePO.setSliceCount( reqVO.getSliceCount() );
        preopImageFilePO.setUploadedBy( reqVO.getUploadedBy() );

        return preopImageFilePO;
    }

    @Override
    public PreopImageRecordVO toRecordVO(PreopImageRecordPO po) {
        if ( po == null ) {
            return null;
        }

        PreopImageRecordVO preopImageRecordVO = new PreopImageRecordVO();

        preopImageRecordVO.setAcquisitionTime( po.getAcquisitionTime() );
        preopImageRecordVO.setBodyPart( po.getBodyPart() );
        preopImageRecordVO.setCaseId( po.getCaseId() );
        preopImageRecordVO.setCreateTime( po.getCreateTime() );
        preopImageRecordVO.setId( po.getId() );
        preopImageRecordVO.setImageRecordNo( po.getImageRecordNo() );
        preopImageRecordVO.setModality( po.getModality() );
        preopImageRecordVO.setPatientId( po.getPatientId() );
        preopImageRecordVO.setRemark( po.getRemark() );
        preopImageRecordVO.setSeriesUid( po.getSeriesUid() );
        preopImageRecordVO.setSourceHospital( po.getSourceHospital() );
        preopImageRecordVO.setStatus( po.getStatus() );
        preopImageRecordVO.setStudyUid( po.getStudyUid() );
        preopImageRecordVO.setUpdateTime( po.getUpdateTime() );

        return preopImageRecordVO;
    }

    @Override
    public List<PreopImageRecordVO> toRecordVOS(List<PreopImageRecordPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<PreopImageRecordVO> list = new ArrayList<PreopImageRecordVO>( pos.size() );
        for ( PreopImageRecordPO preopImageRecordPO : pos ) {
            list.add( toRecordVO( preopImageRecordPO ) );
        }

        return list;
    }

    @Override
    public PreopImageFileVO toFileVO(PreopImageFilePO po) {
        if ( po == null ) {
            return null;
        }

        PreopImageFileVO preopImageFileVO = new PreopImageFileVO();

        preopImageFileVO.setCreateTime( po.getCreateTime() );
        preopImageFileVO.setFileName( po.getFileName() );
        preopImageFileVO.setFileSize( po.getFileSize() );
        preopImageFileVO.setFileType( po.getFileType() );
        preopImageFileVO.setId( po.getId() );
        preopImageFileVO.setImageRecordId( po.getImageRecordId() );
        preopImageFileVO.setMimeType( po.getMimeType() );
        preopImageFileVO.setSha256( po.getSha256() );
        preopImageFileVO.setSliceCount( po.getSliceCount() );
        preopImageFileVO.setStorageBucket( po.getStorageBucket() );
        preopImageFileVO.setStorageUri( po.getStorageUri() );
        preopImageFileVO.setUploadedBy( po.getUploadedBy() );

        return preopImageFileVO;
    }

    @Override
    public List<PreopImageFileVO> toFileVOS(List<PreopImageFilePO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<PreopImageFileVO> list = new ArrayList<PreopImageFileVO>( pos.size() );
        for ( PreopImageFilePO preopImageFilePO : pos ) {
            list.add( toFileVO( preopImageFilePO ) );
        }

        return list;
    }
}
