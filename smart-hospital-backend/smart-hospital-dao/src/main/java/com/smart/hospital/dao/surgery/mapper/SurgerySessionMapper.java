package com.smart.hospital.dao.surgery.mapper;

import com.smart.hospital.dao.surgery.pojo.SurgerySessionPO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 手术执行会话 Mapper。
 */
public interface SurgerySessionMapper {

    int insertSelective(SurgerySessionPO surgerySessionPO);

    int updateSelective(SurgerySessionPO surgerySessionPO);

    SurgerySessionPO selectOneById(@Param("id") Long id);

    SurgerySessionPO selectOneBySessionNo(@Param("sessionNo") String sessionNo);

    List<SurgerySessionPO> search(@Param("caseId") Long caseId,
                                  @Param("patientId") Long patientId,
                                  @Param("sessionType") Integer sessionType,
                                  @Param("status") Integer status,
                                  @Param("operatorId") Long operatorId,
                                  @Param("surgeonId") Long surgeonId,
                                  @Param("beginStartTime") Date beginStartTime,
                                  @Param("endStartTime") Date endStartTime,
                                  @Param("offset") Long offset,
                                  @Param("limit") Integer limit);

    int searchCount(@Param("caseId") Long caseId,
                    @Param("patientId") Long patientId,
                    @Param("sessionType") Integer sessionType,
                    @Param("status") Integer status,
                    @Param("operatorId") Long operatorId,
                    @Param("surgeonId") Long surgeonId,
                    @Param("beginStartTime") Date beginStartTime,
                    @Param("endStartTime") Date endStartTime);
}
