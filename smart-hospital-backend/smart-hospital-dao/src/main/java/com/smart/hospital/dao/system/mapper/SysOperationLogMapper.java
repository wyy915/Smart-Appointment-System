package com.smart.hospital.dao.system.mapper;

import com.smart.hospital.dao.system.pojo.SysOperationLogPO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 操作日志表数据库操作 Mapper。
 */
public interface SysOperationLogMapper {

    int insertSelective(SysOperationLogPO sysOperationLogPO);

    SysOperationLogPO selectOneById(@Param("id") Long id);

    List<SysOperationLogPO> search(@Param("userId") Long userId,
                                   @Param("moduleName") String moduleName,
                                   @Param("operationStatus") Integer operationStatus,
                                   @Param("beginCreateTime") Date beginCreateTime,
                                   @Param("endCreateTime") Date endCreateTime,
                                   @Param("offset") Long offset,
                                   @Param("limit") Integer limit);

    int searchCount(@Param("userId") Long userId,
                    @Param("moduleName") String moduleName,
                    @Param("operationStatus") Integer operationStatus,
                    @Param("beginCreateTime") Date beginCreateTime,
                    @Param("endCreateTime") Date endCreateTime);
}
