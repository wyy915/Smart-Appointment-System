package com.smart.hospital.dao.trace.mapper;

import com.smart.hospital.dao.trace.pojo.SurgeryProcedureLogPO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 手术过程日志 Mapper。
 */
public interface SurgeryProcedureLogMapper {

    int insertSelective(SurgeryProcedureLogPO surgeryProcedureLogPO);

    SurgeryProcedureLogPO selectOneById(@Param("id") Long id);

    List<SurgeryProcedureLogPO> search(@Param("sessionId") Long sessionId,
                                       @Param("eventType") String eventType,
                                       @Param("eventLevel") Integer eventLevel,
                                       @Param("operatorId") Long operatorId,
                                       @Param("beginLogTime") Date beginLogTime,
                                       @Param("endLogTime") Date endLogTime,
                                       @Param("offset") Long offset,
                                       @Param("limit") Integer limit);

    int searchCount(@Param("sessionId") Long sessionId,
                    @Param("eventType") String eventType,
                    @Param("eventLevel") Integer eventLevel,
                    @Param("operatorId") Long operatorId,
                    @Param("beginLogTime") Date beginLogTime,
                    @Param("endLogTime") Date endLogTime);
}
