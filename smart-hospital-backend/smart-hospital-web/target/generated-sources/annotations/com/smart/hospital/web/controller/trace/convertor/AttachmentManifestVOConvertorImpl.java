package com.smart.hospital.web.controller.trace.convertor;

import com.smart.hospital.dao.trace.pojo.AttachmentManifestPO;
import com.smart.hospital.web.controller.trace.vo.AttachmentManifestReqVO;
import com.smart.hospital.web.controller.trace.vo.AttachmentManifestVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-08T10:00:55+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class AttachmentManifestVOConvertorImpl implements AttachmentManifestVOConvertor {

    @Override
    public AttachmentManifestPO reqToPO(AttachmentManifestReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        AttachmentManifestPO attachmentManifestPO = new AttachmentManifestPO();

        attachmentManifestPO.setBusinessType( reqVO.getBusinessType() );
        attachmentManifestPO.setBusinessId( reqVO.getBusinessId() );
        attachmentManifestPO.setVersionType( reqVO.getVersionType() );
        attachmentManifestPO.setVersionId( reqVO.getVersionId() );
        attachmentManifestPO.setFileName( reqVO.getFileName() );
        attachmentManifestPO.setFileType( reqVO.getFileType() );
        attachmentManifestPO.setStorageUri( reqVO.getStorageUri() );
        attachmentManifestPO.setStorageBucket( reqVO.getStorageBucket() );
        attachmentManifestPO.setSha256( reqVO.getSha256() );
        attachmentManifestPO.setFileSize( reqVO.getFileSize() );
        attachmentManifestPO.setUploadedBy( reqVO.getUploadedBy() );
        attachmentManifestPO.setVisibility( reqVO.getVisibility() );

        return attachmentManifestPO;
    }

    @Override
    public AttachmentManifestVO toVO(AttachmentManifestPO po) {
        if ( po == null ) {
            return null;
        }

        AttachmentManifestVO attachmentManifestVO = new AttachmentManifestVO();

        attachmentManifestVO.setBusinessId( po.getBusinessId() );
        attachmentManifestVO.setBusinessType( po.getBusinessType() );
        attachmentManifestVO.setCreateTime( po.getCreateTime() );
        attachmentManifestVO.setFileName( po.getFileName() );
        attachmentManifestVO.setFileSize( po.getFileSize() );
        attachmentManifestVO.setFileType( po.getFileType() );
        attachmentManifestVO.setId( po.getId() );
        attachmentManifestVO.setSha256( po.getSha256() );
        attachmentManifestVO.setStorageBucket( po.getStorageBucket() );
        attachmentManifestVO.setStorageUri( po.getStorageUri() );
        attachmentManifestVO.setUploadedBy( po.getUploadedBy() );
        attachmentManifestVO.setVersionId( po.getVersionId() );
        attachmentManifestVO.setVersionType( po.getVersionType() );
        attachmentManifestVO.setVisibility( po.getVisibility() );

        return attachmentManifestVO;
    }

    @Override
    public List<AttachmentManifestVO> toVOS(List<AttachmentManifestPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<AttachmentManifestVO> list = new ArrayList<AttachmentManifestVO>( pos.size() );
        for ( AttachmentManifestPO attachmentManifestPO : pos ) {
            list.add( toVO( attachmentManifestPO ) );
        }

        return list;
    }
}
