package com.smart.hospital.dao.system.mapper;

import com.smart.hospital.dao.system.pojo.SysUserPO;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;

/**
 * 系统用户表数据库操作 Mapper。
 */
public interface SysUserMapper {

    int insertSelective(SysUserPO sysUserPO);

    int updateSelective(SysUserPO sysUserPO);

    SysUserPO selectOneById(@Param("id") Long id);

    SysUserPO selectOneByUsername(@Param("username") String username);

    SysUserPO selectOneByPhone(@Param("phone") String phone);

    List<SysUserPO> selectUsers(@Param("idList") Collection<Long> idList);

    List<SysUserPO> search(@Param("keywords") String keywords,
                           @Param("status") Integer status,
                           @Param("userType") Integer userType,
                           @Param("offset") Long offset,
                           @Param("limit") Integer limit);

    int searchCount(@Param("keywords") String keywords,
                    @Param("status") Integer status,
                    @Param("userType") Integer userType);
}
