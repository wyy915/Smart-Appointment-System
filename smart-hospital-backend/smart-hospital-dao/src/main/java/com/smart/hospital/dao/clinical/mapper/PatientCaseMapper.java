package com.smart.hospital.dao.clinical.mapper;

import com.smart.hospital.dao.clinical.pojo.PatientCasePO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 患者病例主线 Mapper。
 */
public interface PatientCaseMapper {

    int insertSelective(PatientCasePO patientCasePO);

    int updateSelective(PatientCasePO patientCasePO);

    PatientCasePO selectOneById(@Param("id") Long id);

    PatientCasePO selectOneByCaseNo(@Param("caseNo") String caseNo);

    List<PatientCasePO> search(@Param("patientId") Long patientId,
                               @Param("departmentId") Long departmentId,
                               @Param("attendingDoctorId") Long attendingDoctorId,
                               @Param("responsibleEngineerId") Long responsibleEngineerId,
                               @Param("caseStatus") Integer caseStatus,
                               @Param("keywords") String keywords,
                               @Param("offset") Long offset,
                               @Param("limit") Integer limit);

    int searchCount(@Param("patientId") Long patientId,
                    @Param("departmentId") Long departmentId,
                    @Param("attendingDoctorId") Long attendingDoctorId,
                    @Param("responsibleEngineerId") Long responsibleEngineerId,
                    @Param("caseStatus") Integer caseStatus,
                    @Param("keywords") String keywords);
}
