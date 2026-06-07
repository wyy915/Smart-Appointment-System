package com.smart.hospital.dao.system.mapper;

import com.smart.hospital.dao.system.pojo.SysUserRolePO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户角色关联表数据库操作 Mapper。
 */
public interface SysUserRoleMapper {

    int insertSelective(SysUserRolePO sysUserRolePO);

    int deleteByUserId(@Param("userId") Long userId);

    SysUserRolePO selectOneByUserIdAndRoleId(@Param("userId") Long userId,
                                             @Param("roleId") Long roleId);

    List<SysUserRolePO> selectAllByUserId(@Param("userId") Long userId);

    List<SysUserRolePO> selectAllByRoleId(@Param("roleId") Long roleId);
}
