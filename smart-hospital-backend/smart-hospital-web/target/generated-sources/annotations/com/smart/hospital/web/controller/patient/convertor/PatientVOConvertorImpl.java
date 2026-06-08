package com.smart.hospital.web.controller.patient.convertor;

import com.smart.hospital.dao.hospital.pojo.PatientPO;
import com.smart.hospital.web.controller.patient.vo.PatientReqVO;
import com.smart.hospital.web.controller.patient.vo.PatientVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T18:06:53+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class PatientVOConvertorImpl implements PatientVOConvertor {

    @Override
    public PatientPO reqToPO(PatientReqVO vo) {
        if ( vo == null ) {
            return null;
        }

        PatientPO patientPO = new PatientPO();

        patientPO.setId( vo.getId() );
        patientPO.setUserId( vo.getUserId() );
        patientPO.setPatientNo( vo.getPatientNo() );
        patientPO.setPatientName( vo.getPatientName() );
        patientPO.setGender( vo.getGender() );
        patientPO.setBirthDate( vo.getBirthDate() );
        patientPO.setIdCard( vo.getIdCard() );
        patientPO.setPhone( vo.getPhone() );
        patientPO.setAddress( vo.getAddress() );
        patientPO.setBloodType( vo.getBloodType() );
        patientPO.setEmergencyContact( vo.getEmergencyContact() );
        patientPO.setEmergencyPhone( vo.getEmergencyPhone() );
        patientPO.setAllergyHistory( vo.getAllergyHistory() );
        patientPO.setStatus( vo.getStatus() );

        return patientPO;
    }

    @Override
    public PatientVO toVO(PatientPO po) {
        if ( po == null ) {
            return null;
        }

        PatientVO patientVO = new PatientVO();

        patientVO.setId( po.getId() );
        patientVO.setUserId( po.getUserId() );
        patientVO.setPatientNo( po.getPatientNo() );
        patientVO.setPatientName( po.getPatientName() );
        patientVO.setGender( po.getGender() );
        patientVO.setBirthDate( po.getBirthDate() );
        patientVO.setIdCard( po.getIdCard() );
        patientVO.setPhone( po.getPhone() );
        patientVO.setAddress( po.getAddress() );
        patientVO.setBloodType( po.getBloodType() );
        patientVO.setEmergencyContact( po.getEmergencyContact() );
        patientVO.setEmergencyPhone( po.getEmergencyPhone() );
        patientVO.setAllergyHistory( po.getAllergyHistory() );
        patientVO.setStatus( po.getStatus() );
        patientVO.setCreateTime( po.getCreateTime() );
        patientVO.setUpdateTime( po.getUpdateTime() );

        return patientVO;
    }

    @Override
    public List<PatientVO> toVOS(List<PatientPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<PatientVO> list = new ArrayList<PatientVO>( pos.size() );
        for ( PatientPO patientPO : pos ) {
            list.add( toVO( patientPO ) );
        }

        return list;
    }
}
