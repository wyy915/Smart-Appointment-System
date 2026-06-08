package com.smart.hospital.dao.trace.mapper;

import com.smart.hospital.dao.trace.pojo.AuditTraceLogPO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 审计追溯日志 Mapper。
 */
public interface AuditTraceLogMapper {

    int insertSelective(AuditTraceLogPO auditTraceLogPO);

    AuditTraceLogPO selectOneById(@Param("id") Long id);

    List<AuditTraceLogPO> search(@Param("businessType") String businessType,
                                 @Param("businessId") Long businessId,
                                 @Param("versionType") String versionType,
                                 @Param("versionId") Long versionId,
                                 @Param("actionType") String actionType,
                                 @Param("operatorUserId") Long operatorUserId,
                                 @Param("beginCreateTime") Date beginCreateTime,
                                 @Param("endCreateTime") Date endCreateTime,
                                 @Param("offset") Long offset,
                                 @Param("limit") Integer limit);

    int searchCount(@Param("businessType") String businessType,
                    @Param("businessId") Long businessId,
                    @Param("versionType") String versionType,
                    @Param("versionId") Long versionId,
                    @Param("actionType") String actionType,
                    @Param("operatorUserId") Long operatorUserId,
                    @Param("beginCreateTime") Date beginCreateTime,
                    @Param("endCreateTime") Date endCreateTime);
}
