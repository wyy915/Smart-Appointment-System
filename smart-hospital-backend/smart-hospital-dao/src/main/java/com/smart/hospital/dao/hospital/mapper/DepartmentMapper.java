package com.smart.hospital.dao.hospital.mapper;

import com.smart.hospital.dao.hospital.pojo.DepartmentPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 科室表数据库操作 Mapper。
 */
public interface DepartmentMapper {

    int insertSelective(DepartmentPO departmentPO);

    int updateSelective(DepartmentPO departmentPO);

    DepartmentPO selectOneById(@Param("id") Long id);

    DepartmentPO selectOneByDeptCode(@Param("deptCode") String deptCode);

    List<DepartmentPO> selectAll();

    List<DepartmentPO> selectAllByStatus(@Param("status") Integer status);

    List<DepartmentPO> search(@Param("keywords") String keywords,
                              @Param("status") Integer status,
                              @Param("offset") Long offset,
                              @Param("limit") Integer limit);

    int searchCount(@Param("keywords") String keywords,
                    @Param("status") Integer status);
}
