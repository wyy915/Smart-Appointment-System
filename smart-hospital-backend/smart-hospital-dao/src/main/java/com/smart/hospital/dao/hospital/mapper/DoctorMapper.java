package com.smart.hospital.dao.hospital.mapper;

import com.smart.hospital.dao.hospital.pojo.DoctorPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 医生表数据库操作 Mapper。
 */
public interface DoctorMapper {

    int insertSelective(DoctorPO doctorPO);

    int updateSelective(DoctorPO doctorPO);

    DoctorPO selectOneById(@Param("id") Long id);

    DoctorPO selectOneByUserId(@Param("userId") Long userId);

    DoctorPO selectOneByDoctorCode(@Param("doctorCode") String doctorCode);

    List<DoctorPO> selectAllByDepartmentIdAndStatus(@Param("departmentId") Long departmentId,
                                                    @Param("status") Integer status);

    List<DoctorPO> search(@Param("keywords") String keywords,
                          @Param("departmentId") Long departmentId,
                          @Param("status") Integer status,
                          @Param("offset") Long offset,
                          @Param("limit") Integer limit);

    int searchCount(@Param("keywords") String keywords,
                    @Param("departmentId") Long departmentId,
                    @Param("status") Integer status);
}
