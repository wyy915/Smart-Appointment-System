package com.smart.hospital.dao.hospital.mapper;

import com.smart.hospital.dao.hospital.pojo.MedicalRecordPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 病历数据库操作 Mapper。
 */
public interface MedicalRecordMapper {

    int insertSelective(MedicalRecordPO medicalRecordPO);

    int updateSelective(MedicalRecordPO medicalRecordPO);

    MedicalRecordPO selectOneById(@Param("id") Long id);

    MedicalRecordPO selectOneByAppointmentId(@Param("appointmentId") Long appointmentId);

    List<MedicalRecordPO> selectAllByPatientId(@Param("patientId") Long patientId);

    List<MedicalRecordPO> selectAllByDoctorId(@Param("doctorId") Long doctorId);

    List<MedicalRecordPO> search(@Param("patientId") Long patientId,
                                 @Param("doctorId") Long doctorId,
                                 @Param("departmentId") Long departmentId,
                                 @Param("status") Integer status,
                                 @Param("keywords") String keywords);
}
