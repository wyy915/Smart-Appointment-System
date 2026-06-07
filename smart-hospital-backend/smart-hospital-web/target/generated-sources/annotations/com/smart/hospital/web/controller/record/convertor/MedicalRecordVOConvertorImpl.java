package com.smart.hospital.web.controller.record.convertor;

import com.smart.hospital.dao.hospital.pojo.MedicalRecordPO;
import com.smart.hospital.web.controller.record.vo.MedicalRecordCreateReqVO;
import com.smart.hospital.web.controller.record.vo.MedicalRecordVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T14:34:13+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class MedicalRecordVOConvertorImpl implements MedicalRecordVOConvertor {

    @Override
    public MedicalRecordPO reqToPO(MedicalRecordCreateReqVO vo) {
        if ( vo == null ) {
            return null;
        }

        MedicalRecordPO medicalRecordPO = new MedicalRecordPO();

        medicalRecordPO.setId( vo.getId() );
        medicalRecordPO.setAppointmentId( vo.getAppointmentId() );
        medicalRecordPO.setPatientId( vo.getPatientId() );
        medicalRecordPO.setDoctorId( vo.getDoctorId() );
        medicalRecordPO.setDepartmentId( vo.getDepartmentId() );
        medicalRecordPO.setChiefComplaint( vo.getChiefComplaint() );
        medicalRecordPO.setPresentIllness( vo.getPresentIllness() );
        medicalRecordPO.setPastHistory( vo.getPastHistory() );
        medicalRecordPO.setAllergyHistory( vo.getAllergyHistory() );
        medicalRecordPO.setPhysicalExam( vo.getPhysicalExam() );
        medicalRecordPO.setPreliminaryDiagnosis( vo.getPreliminaryDiagnosis() );
        medicalRecordPO.setTreatmentAdvice( vo.getTreatmentAdvice() );
        medicalRecordPO.setVisitTime( vo.getVisitTime() );
        medicalRecordPO.setStatus( vo.getStatus() );

        return medicalRecordPO;
    }

    @Override
    public MedicalRecordVO toVO(MedicalRecordPO po) {
        if ( po == null ) {
            return null;
        }

        MedicalRecordVO medicalRecordVO = new MedicalRecordVO();

        medicalRecordVO.setAllergyHistory( po.getAllergyHistory() );
        medicalRecordVO.setAppointmentId( po.getAppointmentId() );
        medicalRecordVO.setChiefComplaint( po.getChiefComplaint() );
        medicalRecordVO.setDepartmentId( po.getDepartmentId() );
        medicalRecordVO.setDoctorId( po.getDoctorId() );
        medicalRecordVO.setId( po.getId() );
        medicalRecordVO.setPastHistory( po.getPastHistory() );
        medicalRecordVO.setPatientId( po.getPatientId() );
        medicalRecordVO.setPhysicalExam( po.getPhysicalExam() );
        medicalRecordVO.setPreliminaryDiagnosis( po.getPreliminaryDiagnosis() );
        medicalRecordVO.setPresentIllness( po.getPresentIllness() );
        medicalRecordVO.setRecordNo( po.getRecordNo() );
        medicalRecordVO.setStatus( po.getStatus() );
        medicalRecordVO.setTreatmentAdvice( po.getTreatmentAdvice() );
        medicalRecordVO.setVisitTime( po.getVisitTime() );

        return medicalRecordVO;
    }

    @Override
    public List<MedicalRecordVO> toVOS(List<MedicalRecordPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<MedicalRecordVO> list = new ArrayList<MedicalRecordVO>( pos.size() );
        for ( MedicalRecordPO medicalRecordPO : pos ) {
            list.add( toVO( medicalRecordPO ) );
        }

        return list;
    }
}
