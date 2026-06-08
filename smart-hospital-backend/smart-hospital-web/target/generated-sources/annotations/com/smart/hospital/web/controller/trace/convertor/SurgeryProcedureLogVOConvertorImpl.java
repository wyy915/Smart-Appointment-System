package com.smart.hospital.web.controller.trace.convertor;

import com.smart.hospital.dao.trace.pojo.SurgeryProcedureLogPO;
import com.smart.hospital.web.controller.trace.vo.SurgeryProcedureLogReqVO;
import com.smart.hospital.web.controller.trace.vo.SurgeryProcedureLogVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-08T10:00:55+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class SurgeryProcedureLogVOConvertorImpl implements SurgeryProcedureLogVOConvertor {

    @Override
    public SurgeryProcedureLogPO reqToPO(SurgeryProcedureLogReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        SurgeryProcedureLogPO surgeryProcedureLogPO = new SurgeryProcedureLogPO();

        surgeryProcedureLogPO.setSessionId( reqVO.getSessionId() );
        surgeryProcedureLogPO.setLogTime( reqVO.getLogTime() );
        surgeryProcedureLogPO.setStepCode( reqVO.getStepCode() );
        surgeryProcedureLogPO.setStepName( reqVO.getStepName() );
        surgeryProcedureLogPO.setEventType( reqVO.getEventType() );
        surgeryProcedureLogPO.setEventLevel( reqVO.getEventLevel() );
        surgeryProcedureLogPO.setEventContent( reqVO.getEventContent() );
        surgeryProcedureLogPO.setOperatorId( reqVO.getOperatorId() );
        surgeryProcedureLogPO.setRelatedVersionType( reqVO.getRelatedVersionType() );
        surgeryProcedureLogPO.setRelatedVersionId( reqVO.getRelatedVersionId() );

        return surgeryProcedureLogPO;
    }

    @Override
    public SurgeryProcedureLogVO toVO(SurgeryProcedureLogPO po) {
        if ( po == null ) {
            return null;
        }

        SurgeryProcedureLogVO surgeryProcedureLogVO = new SurgeryProcedureLogVO();

        surgeryProcedureLogVO.setCreateTime( po.getCreateTime() );
        surgeryProcedureLogVO.setEventContent( po.getEventContent() );
        surgeryProcedureLogVO.setEventLevel( po.getEventLevel() );
        surgeryProcedureLogVO.setEventType( po.getEventType() );
        surgeryProcedureLogVO.setId( po.getId() );
        surgeryProcedureLogVO.setLogTime( po.getLogTime() );
        surgeryProcedureLogVO.setOperatorId( po.getOperatorId() );
        surgeryProcedureLogVO.setRelatedVersionId( po.getRelatedVersionId() );
        surgeryProcedureLogVO.setRelatedVersionType( po.getRelatedVersionType() );
        surgeryProcedureLogVO.setSessionId( po.getSessionId() );
        surgeryProcedureLogVO.setStepCode( po.getStepCode() );
        surgeryProcedureLogVO.setStepName( po.getStepName() );

        return surgeryProcedureLogVO;
    }

    @Override
    public List<SurgeryProcedureLogVO> toVOS(List<SurgeryProcedureLogPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<SurgeryProcedureLogVO> list = new ArrayList<SurgeryProcedureLogVO>( pos.size() );
        for ( SurgeryProcedureLogPO surgeryProcedureLogPO : pos ) {
            list.add( toVO( surgeryProcedureLogPO ) );
        }

        return list;
    }
}
