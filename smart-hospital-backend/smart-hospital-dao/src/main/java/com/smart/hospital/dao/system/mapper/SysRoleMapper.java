package com.smart.hospital.dao.system.mapper;

import com.smart.hospital.dao.system.pojo.SysRolePO;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;

/**
 * 系统角色表数据库操作 Mapper。
 */
public interface SysRoleMapper {

    int insertSelective(SysRolePO sysRolePO);

    int updateSelective(SysRolePO sysRolePO);

    SysRolePO selectOneById(@Param("id") Long id);

    SysRolePO selectOneByRoleCode(@Param("roleCode") String roleCode);

    List<SysRolePO> selectRoles(@Param("idList") Collection<Long> idList);

    List<SysRolePO> selectAllByStatus(@Param("status") Integer status);
}
