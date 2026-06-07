package com.smart.hospital.dao.hospital.mapper;

import com.smart.hospital.dao.hospital.pojo.PatientPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 患者表数据库操作 Mapper。
 */
public interface PatientMapper {

    int insertSelective(PatientPO patientPO);

    int updateSelective(PatientPO patientPO);

    PatientPO selectOneById(@Param("id") Long id);

    PatientPO selectOneByUserId(@Param("userId") Long userId);

    PatientPO selectOneByPatientNo(@Param("patientNo") String patientNo);

    PatientPO selectOneByIdCard(@Param("idCard") String idCard);

    List<PatientPO> selectAllByStatus(@Param("status") Integer status);

    List<PatientPO> search(@Param("keywords") String keywords,
                           @Param("status") Integer status,
                           @Param("offset") Long offset,
                           @Param("limit") Integer limit);

    int searchCount(@Param("keywords") String keywords,
                    @Param("status") Integer status);
}
