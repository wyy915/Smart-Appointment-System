package com.smart.hospital.web.controller.clinical.convertor;

import com.smart.hospital.dao.clinical.pojo.PatientCasePO;
import com.smart.hospital.web.controller.clinical.vo.PatientCaseReqVO;
import com.smart.hospital.web.controller.clinical.vo.PatientCaseVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T18:06:53+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class PatientCaseVOConvertorImpl implements PatientCaseVOConvertor {

    @Override
    public PatientCasePO reqToPO(PatientCaseReqVO reqVO) {
        if ( reqVO == null ) {
            return null;
        }

        PatientCasePO patientCasePO = new PatientCasePO();

        patientCasePO.setId( reqVO.getId() );
        patientCasePO.setCaseNo( reqVO.getCaseNo() );
        patientCasePO.setPatientId( reqVO.getPatientId() );
        patientCasePO.setDepartmentId( reqVO.getDepartmentId() );
        patientCasePO.setAttendingDoctorId( reqVO.getAttendingDoctorId() );
        patientCasePO.setResponsibleEngineerId( reqVO.getResponsibleEngineerId() );
        patientCasePO.setCaseType( reqVO.getCaseType() );
        patientCasePO.setChiefComplaint( reqVO.getChiefComplaint() );
        patientCasePO.setPreliminaryDiagnosis( reqVO.getPreliminaryDiagnosis() );
        patientCasePO.setPlannedSurgeryName( reqVO.getPlannedSurgeryName() );
        patientCasePO.setCaseStatus( reqVO.getCaseStatus() );
        patientCasePO.setCurrentPlanVersionId( reqVO.getCurrentPlanVersionId() );
        patientCasePO.setCurrentCalibrationVersionId( reqVO.getCurrentCalibrationVersionId() );
        patientCasePO.setPlannedSurgeryTime( reqVO.getPlannedSurgeryTime() );
        patientCasePO.setActualSurgeryTime( reqVO.getActualSurgeryTime() );
        patientCasePO.setRemark( reqVO.getRemark() );

        return patientCasePO;
    }

    @Override
    public PatientCaseVO toVO(PatientCasePO po) {
        if ( po == null ) {
            return null;
        }

        PatientCaseVO patientCaseVO = new PatientCaseVO();

        patientCaseVO.setId( po.getId() );
        patientCaseVO.setCaseNo( po.getCaseNo() );
        patientCaseVO.setPatientId( po.getPatientId() );
        patientCaseVO.setDepartmentId( po.getDepartmentId() );
        patientCaseVO.setAttendingDoctorId( po.getAttendingDoctorId() );
        patientCaseVO.setResponsibleEngineerId( po.getResponsibleEngineerId() );
        patientCaseVO.setCaseType( po.getCaseType() );
        patientCaseVO.setChiefComplaint( po.getChiefComplaint() );
        patientCaseVO.setPreliminaryDiagnosis( po.getPreliminaryDiagnosis() );
        patientCaseVO.setPlannedSurgeryName( po.getPlannedSurgeryName() );
        patientCaseVO.setCaseStatus( po.getCaseStatus() );
        patientCaseVO.setCurrentPlanVersionId( po.getCurrentPlanVersionId() );
        patientCaseVO.setCurrentCalibrationVersionId( po.getCurrentCalibrationVersionId() );
        patientCaseVO.setPlannedSurgeryTime( po.getPlannedSurgeryTime() );
        patientCaseVO.setActualSurgeryTime( po.getActualSurgeryTime() );
        patientCaseVO.setRemark( po.getRemark() );
        patientCaseVO.setCreateTime( po.getCreateTime() );
        patientCaseVO.setUpdateTime( po.getUpdateTime() );

        return patientCaseVO;
    }

    @Override
    public List<PatientCaseVO> toVOS(List<PatientCasePO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<PatientCaseVO> list = new ArrayList<PatientCaseVO>( pos.size() );
        for ( PatientCasePO patientCasePO : pos ) {
            list.add( toVO( patientCasePO ) );
        }

        return list;
    }
}
