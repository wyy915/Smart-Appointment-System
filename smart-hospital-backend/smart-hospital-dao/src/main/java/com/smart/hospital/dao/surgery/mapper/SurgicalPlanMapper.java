package com.smart.hospital.dao.surgery.mapper;

import com.smart.hospital.dao.surgery.pojo.SurgicalPlanPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 手术方案主记录 Mapper。
 */
public interface SurgicalPlanMapper {

    int insertSelective(SurgicalPlanPO surgicalPlanPO);

    int updateSelective(SurgicalPlanPO surgicalPlanPO);

    SurgicalPlanPO selectOneById(@Param("id") Long id);

    SurgicalPlanPO selectOneByPlanNo(@Param("planNo") String planNo);

    List<SurgicalPlanPO> search(@Param("caseId") Long caseId,
                                @Param("patientId") Long patientId,
                                @Param("status") Integer status,
                                @Param("planType") Integer planType,
                                @Param("keywords") String keywords,
                                @Param("offset") Long offset,
                                @Param("limit") Integer limit);

    int searchCount(@Param("caseId") Long caseId,
                    @Param("patientId") Long patientId,
                    @Param("status") Integer status,
                    @Param("planType") Integer planType,
                    @Param("keywords") String keywords);
}
