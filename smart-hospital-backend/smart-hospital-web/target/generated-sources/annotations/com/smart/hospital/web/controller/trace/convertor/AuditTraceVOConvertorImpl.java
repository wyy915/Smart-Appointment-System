package com.smart.hospital.web.controller.trace.convertor;

import com.smart.hospital.dao.trace.pojo.AuditTraceLogPO;
import com.smart.hospital.web.controller.trace.vo.AuditTraceLogReqVO;
import com.smart.hospital.web.controller.trace.vo.AuditTraceLogVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T18:06:57+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class AuditTraceVOConvertorImpl implements AuditTraceVOConvertor {

    @Override
    public AuditTraceLogPO reqToPO(AuditTraceLogReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        AuditTraceLogPO auditTraceLogPO = new AuditTraceLogPO();

        auditTraceLogPO.setBusinessType( reqVO.getBusinessType() );
        auditTraceLogPO.setBusinessId( reqVO.getBusinessId() );
        auditTraceLogPO.setVersionType( reqVO.getVersionType() );
        auditTraceLogPO.setVersionId( reqVO.getVersionId() );
        auditTraceLogPO.setActionType( reqVO.getActionType() );
        auditTraceLogPO.setActionDesc( reqVO.getActionDesc() );
        auditTraceLogPO.setOperatorUserId( reqVO.getOperatorUserId() );
        auditTraceLogPO.setOperatorRoleCode( reqVO.getOperatorRoleCode() );
        auditTraceLogPO.setRequestUri( reqVO.getRequestUri() );
        auditTraceLogPO.setTraceId( reqVO.getTraceId() );
        auditTraceLogPO.setBeforeSnapshot( reqVO.getBeforeSnapshot() );
        auditTraceLogPO.setAfterSnapshot( reqVO.getAfterSnapshot() );

        return auditTraceLogPO;
    }

    @Override
    public AuditTraceLogVO toVO(AuditTraceLogPO po) {
        if ( po == null ) {
            return null;
        }

        AuditTraceLogVO auditTraceLogVO = new AuditTraceLogVO();

        auditTraceLogVO.setActionDesc( po.getActionDesc() );
        auditTraceLogVO.setActionType( po.getActionType() );
        auditTraceLogVO.setAfterSnapshot( po.getAfterSnapshot() );
        auditTraceLogVO.setBeforeSnapshot( po.getBeforeSnapshot() );
        auditTraceLogVO.setBusinessId( po.getBusinessId() );
        auditTraceLogVO.setBusinessType( po.getBusinessType() );
        auditTraceLogVO.setCreateTime( po.getCreateTime() );
        auditTraceLogVO.setId( po.getId() );
        auditTraceLogVO.setOperatorRoleCode( po.getOperatorRoleCode() );
        auditTraceLogVO.setOperatorUserId( po.getOperatorUserId() );
        auditTraceLogVO.setRequestUri( po.getRequestUri() );
        auditTraceLogVO.setTraceId( po.getTraceId() );
        auditTraceLogVO.setVersionId( po.getVersionId() );
        auditTraceLogVO.setVersionType( po.getVersionType() );

        return auditTraceLogVO;
    }

    @Override
    public List<AuditTraceLogVO> toVOS(List<AuditTraceLogPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<AuditTraceLogVO> list = new ArrayList<AuditTraceLogVO>( pos.size() );
        for ( AuditTraceLogPO auditTraceLogPO : pos ) {
            list.add( toVO( auditTraceLogPO ) );
        }

        return list;
    }
}
