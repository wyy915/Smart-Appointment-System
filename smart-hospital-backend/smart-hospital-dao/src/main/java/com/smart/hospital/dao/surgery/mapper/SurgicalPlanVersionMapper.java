package com.smart.hospital.dao.surgery.mapper;

import com.smart.hospital.dao.surgery.pojo.SurgicalPlanVersionPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 手术方案版本 Mapper。
 */
public interface SurgicalPlanVersionMapper {

    int insertSelective(SurgicalPlanVersionPO surgicalPlanVersionPO);

    int updateSelective(SurgicalPlanVersionPO surgicalPlanVersionPO);

    int clearCurrentByPlanId(@Param("planId") Long planId);

    SurgicalPlanVersionPO selectOneById(@Param("id") Long id);

    SurgicalPlanVersionPO selectOneByPlanIdAndVersionNo(@Param("planId") Long planId,
                                                        @Param("versionNo") Integer versionNo);

    Integer selectMaxVersionNoByPlanId(@Param("planId") Long planId);

    List<SurgicalPlanVersionPO> selectAllByPlanId(@Param("planId") Long planId);
}
