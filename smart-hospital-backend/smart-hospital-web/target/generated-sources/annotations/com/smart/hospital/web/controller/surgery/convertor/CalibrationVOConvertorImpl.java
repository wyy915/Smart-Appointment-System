package com.smart.hospital.web.controller.surgery.convertor;

import com.smart.hospital.dao.surgery.pojo.CalibrationRecordPO;
import com.smart.hospital.dao.surgery.pojo.CalibrationVersionPO;
import com.smart.hospital.web.controller.surgery.vo.CalibrationRecordReqVO;
import com.smart.hospital.web.controller.surgery.vo.CalibrationRecordVO;
import com.smart.hospital.web.controller.surgery.vo.CalibrationVersionCreateReqVO;
import com.smart.hospital.web.controller.surgery.vo.CalibrationVersionVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T18:06:57+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class CalibrationVOConvertorImpl implements CalibrationVOConvertor {

    @Override
    public CalibrationRecordPO recordReqToPO(CalibrationRecordReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        CalibrationRecordPO calibrationRecordPO = new CalibrationRecordPO();

        calibrationRecordPO.setId( reqVO.getId() );
        calibrationRecordPO.setCalibrationNo( reqVO.getCalibrationNo() );
        calibrationRecordPO.setCaseId( reqVO.getCaseId() );
        calibrationRecordPO.setPatientId( reqVO.getPatientId() );
        calibrationRecordPO.setRobotDeviceCode( reqVO.getRobotDeviceCode() );
        calibrationRecordPO.setCalibrationType( reqVO.getCalibrationType() );
        calibrationRecordPO.setCurrentVersionId( reqVO.getCurrentVersionId() );
        calibrationRecordPO.setStatus( reqVO.getStatus() );
        calibrationRecordPO.setOperatorId( reqVO.getOperatorId() );
        calibrationRecordPO.setRemark( reqVO.getRemark() );

        return calibrationRecordPO;
    }

    @Override
    public CalibrationVersionPO versionCreateReqToPO(CalibrationVersionCreateReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        CalibrationVersionPO calibrationVersionPO = new CalibrationVersionPO();

        calibrationVersionPO.setCalibrationRecordId( reqVO.getCalibrationRecordId() );
        calibrationVersionPO.setSourceVersionId( reqVO.getSourceVersionId() );
        calibrationVersionPO.setParameterSnapshot( reqVO.getParameterSnapshot() );
        calibrationVersionPO.setParameterHash( reqVO.getParameterHash() );
        calibrationVersionPO.setStatus( reqVO.getStatus() );
        calibrationVersionPO.setCreatedBy( reqVO.getCreatedBy() );
        calibrationVersionPO.setRemark( reqVO.getRemark() );

        return calibrationVersionPO;
    }

    @Override
    public CalibrationRecordVO toRecordVO(CalibrationRecordPO po) {
        if ( po == null ) {
            return null;
        }

        CalibrationRecordVO calibrationRecordVO = new CalibrationRecordVO();

        calibrationRecordVO.setCalibrationNo( po.getCalibrationNo() );
        calibrationRecordVO.setCalibrationType( po.getCalibrationType() );
        calibrationRecordVO.setCaseId( po.getCaseId() );
        calibrationRecordVO.setCreateTime( po.getCreateTime() );
        calibrationRecordVO.setCurrentVersionId( po.getCurrentVersionId() );
        calibrationRecordVO.setId( po.getId() );
        calibrationRecordVO.setOperatorId( po.getOperatorId() );
        calibrationRecordVO.setPatientId( po.getPatientId() );
        calibrationRecordVO.setRemark( po.getRemark() );
        calibrationRecordVO.setRobotDeviceCode( po.getRobotDeviceCode() );
        calibrationRecordVO.setStatus( po.getStatus() );
        calibrationRecordVO.setUpdateTime( po.getUpdateTime() );

        return calibrationRecordVO;
    }

    @Override
    public List<CalibrationRecordVO> toRecordVOS(List<CalibrationRecordPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<CalibrationRecordVO> list = new ArrayList<CalibrationRecordVO>( pos.size() );
        for ( CalibrationRecordPO calibrationRecordPO : pos ) {
            list.add( toRecordVO( calibrationRecordPO ) );
        }

        return list;
    }

    @Override
    public CalibrationVersionVO toVersionVO(CalibrationVersionPO po) {
        if ( po == null ) {
            return null;
        }

        CalibrationVersionVO calibrationVersionVO = new CalibrationVersionVO();

        calibrationVersionVO.setCalibrationRecordId( po.getCalibrationRecordId() );
        calibrationVersionVO.setCreateTime( po.getCreateTime() );
        calibrationVersionVO.setCreatedBy( po.getCreatedBy() );
        calibrationVersionVO.setId( po.getId() );
        calibrationVersionVO.setIsCurrent( po.getIsCurrent() );
        calibrationVersionVO.setParameterHash( po.getParameterHash() );
        calibrationVersionVO.setParameterSnapshot( po.getParameterSnapshot() );
        calibrationVersionVO.setPublishedBy( po.getPublishedBy() );
        calibrationVersionVO.setPublishedTime( po.getPublishedTime() );
        calibrationVersionVO.setRemark( po.getRemark() );
        calibrationVersionVO.setSourceVersionId( po.getSourceVersionId() );
        calibrationVersionVO.setStatus( po.getStatus() );
        calibrationVersionVO.setUpdateTime( po.getUpdateTime() );
        calibrationVersionVO.setVersionNo( po.getVersionNo() );

        return calibrationVersionVO;
    }

    @Override
    public List<CalibrationVersionVO> toVersionVOS(List<CalibrationVersionPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<CalibrationVersionVO> list = new ArrayList<CalibrationVersionVO>( pos.size() );
        for ( CalibrationVersionPO calibrationVersionPO : pos ) {
            list.add( toVersionVO( calibrationVersionPO ) );
        }

        return list;
    }
}
