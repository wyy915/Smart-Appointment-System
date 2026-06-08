package com.smart.hospital.web.controller.surgery.convertor;

import com.smart.hospital.dao.surgery.pojo.SurgerySessionPO;
import com.smart.hospital.web.controller.surgery.vo.SurgerySessionReqVO;
import com.smart.hospital.web.controller.surgery.vo.SurgerySessionVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-08T10:00:54+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class SurgerySessionVOConvertorImpl implements SurgerySessionVOConvertor {

    @Override
    public SurgerySessionPO reqToPO(SurgerySessionReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        SurgerySessionPO surgerySessionPO = new SurgerySessionPO();

        surgerySessionPO.setId( reqVO.getId() );
        surgerySessionPO.setSessionNo( reqVO.getSessionNo() );
        surgerySessionPO.setCaseId( reqVO.getCaseId() );
        surgerySessionPO.setPatientId( reqVO.getPatientId() );
        surgerySessionPO.setPlanVersionId( reqVO.getPlanVersionId() );
        surgerySessionPO.setCalibrationVersionId( reqVO.getCalibrationVersionId() );
        surgerySessionPO.setSessionType( reqVO.getSessionType() );
        surgerySessionPO.setStatus( reqVO.getStatus() );
        surgerySessionPO.setStartTime( reqVO.getStartTime() );
        surgerySessionPO.setEndTime( reqVO.getEndTime() );
        surgerySessionPO.setOperatorId( reqVO.getOperatorId() );
        surgerySessionPO.setSurgeonId( reqVO.getSurgeonId() );
        surgerySessionPO.setRemark( reqVO.getRemark() );

        return surgerySessionPO;
    }

    @Override
    public SurgerySessionVO toVO(SurgerySessionPO po) {
        if ( po == null ) {
            return null;
        }

        SurgerySessionVO surgerySessionVO = new SurgerySessionVO();

        surgerySessionVO.setCalibrationVersionId( po.getCalibrationVersionId() );
        surgerySessionVO.setCaseId( po.getCaseId() );
        surgerySessionVO.setCreateTime( po.getCreateTime() );
        surgerySessionVO.setEndTime( po.getEndTime() );
        surgerySessionVO.setId( po.getId() );
        surgerySessionVO.setOperatorId( po.getOperatorId() );
        surgerySessionVO.setPatientId( po.getPatientId() );
        surgerySessionVO.setPlanVersionId( po.getPlanVersionId() );
        surgerySessionVO.setRemark( po.getRemark() );
        surgerySessionVO.setSessionNo( po.getSessionNo() );
        surgerySessionVO.setSessionType( po.getSessionType() );
        surgerySessionVO.setStartTime( po.getStartTime() );
        surgerySessionVO.setStatus( po.getStatus() );
        surgerySessionVO.setSurgeonId( po.getSurgeonId() );
        surgerySessionVO.setUpdateTime( po.getUpdateTime() );

        return surgerySessionVO;
    }

    @Override
    public List<SurgerySessionVO> toVOS(List<SurgerySessionPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<SurgerySessionVO> list = new ArrayList<SurgerySessionVO>( pos.size() );
        for ( SurgerySessionPO surgerySessionPO : pos ) {
            list.add( toVO( surgerySessionPO ) );
        }

        return list;
    }
}
