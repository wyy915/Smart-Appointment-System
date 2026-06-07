package com.smart.hospital.web.controller.doctor.convertor;

import com.smart.hospital.dao.hospital.pojo.DoctorPO;
import com.smart.hospital.web.controller.doctor.vo.DoctorReqVO;
import com.smart.hospital.web.controller.doctor.vo.DoctorVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T14:34:13+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class DoctorVOConvertorImpl implements DoctorVOConvertor {

    @Override
    public DoctorPO reqToPO(DoctorReqVO vo) {
        if ( vo == null ) {
            return null;
        }

        DoctorPO doctorPO = new DoctorPO();

        doctorPO.setId( vo.getId() );
        doctorPO.setUserId( vo.getUserId() );
        doctorPO.setDepartmentId( vo.getDepartmentId() );
        doctorPO.setDoctorCode( vo.getDoctorCode() );
        doctorPO.setGender( vo.getGender() );
        doctorPO.setTitle( vo.getTitle() );
        doctorPO.setSpecialty( vo.getSpecialty() );
        doctorPO.setIntroduction( vo.getIntroduction() );
        doctorPO.setOutpatientStatus( vo.getOutpatientStatus() );
        doctorPO.setStatus( vo.getStatus() );

        return doctorPO;
    }

    @Override
    public DoctorVO toVO(DoctorPO po) {
        if ( po == null ) {
            return null;
        }

        DoctorVO doctorVO = new DoctorVO();

        doctorVO.setCreateTime( po.getCreateTime() );
        doctorVO.setDepartmentId( po.getDepartmentId() );
        doctorVO.setDoctorCode( po.getDoctorCode() );
        doctorVO.setGender( po.getGender() );
        doctorVO.setId( po.getId() );
        doctorVO.setIntroduction( po.getIntroduction() );
        doctorVO.setOutpatientStatus( po.getOutpatientStatus() );
        doctorVO.setSpecialty( po.getSpecialty() );
        doctorVO.setStatus( po.getStatus() );
        doctorVO.setTitle( po.getTitle() );
        doctorVO.setUpdateTime( po.getUpdateTime() );
        doctorVO.setUserId( po.getUserId() );

        return doctorVO;
    }

    @Override
    public List<DoctorVO> toVOS(List<DoctorPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<DoctorVO> list = new ArrayList<DoctorVO>( pos.size() );
        for ( DoctorPO doctorPO : pos ) {
            list.add( toVO( doctorPO ) );
        }

        return list;
    }
}
