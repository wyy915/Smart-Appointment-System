package com.smart.hospital.web.controller.surgery.convertor;

import com.smart.hospital.dao.surgery.pojo.SurgicalPlanPO;
import com.smart.hospital.dao.surgery.pojo.SurgicalPlanVersionPO;
import com.smart.hospital.web.controller.surgery.vo.SurgicalPlanReqVO;
import com.smart.hospital.web.controller.surgery.vo.SurgicalPlanVO;
import com.smart.hospital.web.controller.surgery.vo.SurgicalPlanVersionCreateReqVO;
import com.smart.hospital.web.controller.surgery.vo.SurgicalPlanVersionVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T18:06:57+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class SurgicalPlanVOConvertorImpl implements SurgicalPlanVOConvertor {

    @Override
    public SurgicalPlanPO recordReqToPO(SurgicalPlanReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        SurgicalPlanPO surgicalPlanPO = new SurgicalPlanPO();

        surgicalPlanPO.setId( reqVO.getId() );
        surgicalPlanPO.setPlanNo( reqVO.getPlanNo() );
        surgicalPlanPO.setCaseId( reqVO.getCaseId() );
        surgicalPlanPO.setPatientId( reqVO.getPatientId() );
        surgicalPlanPO.setPlanName( reqVO.getPlanName() );
        surgicalPlanPO.setPlanType( reqVO.getPlanType() );
        surgicalPlanPO.setCurrentVersionId( reqVO.getCurrentVersionId() );
        surgicalPlanPO.setStatus( reqVO.getStatus() );
        surgicalPlanPO.setOwnerUserId( reqVO.getOwnerUserId() );
        surgicalPlanPO.setRemark( reqVO.getRemark() );

        return surgicalPlanPO;
    }

    @Override
    public SurgicalPlanVersionPO versionCreateReqToPO(SurgicalPlanVersionCreateReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        SurgicalPlanVersionPO surgicalPlanVersionPO = new SurgicalPlanVersionPO();

        surgicalPlanVersionPO.setPlanId( reqVO.getPlanId() );
        surgicalPlanVersionPO.setSourceVersionId( reqVO.getSourceVersionId() );
        surgicalPlanVersionPO.setPlanSummary( reqVO.getPlanSummary() );
        surgicalPlanVersionPO.setPlanContent( reqVO.getPlanContent() );
        surgicalPlanVersionPO.setPlanHash( reqVO.getPlanHash() );
        surgicalPlanVersionPO.setStatus( reqVO.getStatus() );
        surgicalPlanVersionPO.setCreatedBy( reqVO.getCreatedBy() );
        surgicalPlanVersionPO.setRemark( reqVO.getRemark() );

        return surgicalPlanVersionPO;
    }

    @Override
    public SurgicalPlanVO toRecordVO(SurgicalPlanPO po) {
        if ( po == null ) {
            return null;
        }

        SurgicalPlanVO surgicalPlanVO = new SurgicalPlanVO();

        surgicalPlanVO.setCaseId( po.getCaseId() );
        surgicalPlanVO.setCreateTime( po.getCreateTime() );
        surgicalPlanVO.setCurrentVersionId( po.getCurrentVersionId() );
        surgicalPlanVO.setId( po.getId() );
        surgicalPlanVO.setOwnerUserId( po.getOwnerUserId() );
        surgicalPlanVO.setPatientId( po.getPatientId() );
        surgicalPlanVO.setPlanName( po.getPlanName() );
        surgicalPlanVO.setPlanNo( po.getPlanNo() );
        surgicalPlanVO.setPlanType( po.getPlanType() );
        surgicalPlanVO.setRemark( po.getRemark() );
        surgicalPlanVO.setStatus( po.getStatus() );
        surgicalPlanVO.setUpdateTime( po.getUpdateTime() );

        return surgicalPlanVO;
    }

    @Override
    public List<SurgicalPlanVO> toRecordVOS(List<SurgicalPlanPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<SurgicalPlanVO> list = new ArrayList<SurgicalPlanVO>( pos.size() );
        for ( SurgicalPlanPO surgicalPlanPO : pos ) {
            list.add( toRecordVO( surgicalPlanPO ) );
        }

        return list;
    }

    @Override
    public SurgicalPlanVersionVO toVersionVO(SurgicalPlanVersionPO po) {
        if ( po == null ) {
            return null;
        }

        SurgicalPlanVersionVO surgicalPlanVersionVO = new SurgicalPlanVersionVO();

        surgicalPlanVersionVO.setCreateTime( po.getCreateTime() );
        surgicalPlanVersionVO.setCreatedBy( po.getCreatedBy() );
        surgicalPlanVersionVO.setId( po.getId() );
        surgicalPlanVersionVO.setIsCurrent( po.getIsCurrent() );
        surgicalPlanVersionVO.setPlanContent( po.getPlanContent() );
        surgicalPlanVersionVO.setPlanHash( po.getPlanHash() );
        surgicalPlanVersionVO.setPlanId( po.getPlanId() );
        surgicalPlanVersionVO.setPlanSummary( po.getPlanSummary() );
        surgicalPlanVersionVO.setPublishedBy( po.getPublishedBy() );
        surgicalPlanVersionVO.setPublishedTime( po.getPublishedTime() );
        surgicalPlanVersionVO.setRemark( po.getRemark() );
        surgicalPlanVersionVO.setReviewedBy( po.getReviewedBy() );
        surgicalPlanVersionVO.setSourceVersionId( po.getSourceVersionId() );
        surgicalPlanVersionVO.setStatus( po.getStatus() );
        surgicalPlanVersionVO.setUpdateTime( po.getUpdateTime() );
        surgicalPlanVersionVO.setVersionNo( po.getVersionNo() );

        return surgicalPlanVersionVO;
    }

    @Override
    public List<SurgicalPlanVersionVO> toVersionVOS(List<SurgicalPlanVersionPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<SurgicalPlanVersionVO> list = new ArrayList<SurgicalPlanVersionVO>( pos.size() );
        for ( SurgicalPlanVersionPO surgicalPlanVersionPO : pos ) {
            list.add( toVersionVO( surgicalPlanVersionPO ) );
        }

        return list;
    }
}
