package com.smart.hospital.dao.hospital.mapper;

import com.smart.hospital.dao.hospital.pojo.DoctorSchedulePO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 医生排班表数据库操作 Mapper。
 */
public interface DoctorScheduleMapper {

    int insertSelective(DoctorSchedulePO doctorSchedulePO);

    int updateSelective(DoctorSchedulePO doctorSchedulePO);

    DoctorSchedulePO selectOneById(@Param("id") Long id);

    DoctorSchedulePO selectOneByDoctorIdAndScheduleDateAndTimeSlot(@Param("doctorId") Long doctorId,
                                                                   @Param("scheduleDate") Date scheduleDate,
                                                                   @Param("timeSlot") Integer timeSlot);

    List<DoctorSchedulePO> selectAllByDepartmentIdAndScheduleDateAndStatus(@Param("departmentId") Long departmentId,
                                                                           @Param("scheduleDate") Date scheduleDate,
                                                                           @Param("status") Integer status);

    List<DoctorSchedulePO> search(@Param("departmentId") Long departmentId,
                                  @Param("doctorId") Long doctorId,
                                  @Param("status") Integer status,
                                  @Param("beginScheduleDate") Date beginScheduleDate,
                                  @Param("endScheduleDate") Date endScheduleDate,
                                  @Param("offset") Long offset,
                                  @Param("limit") Integer limit);

    int searchCount(@Param("departmentId") Long departmentId,
                    @Param("doctorId") Long doctorId,
                    @Param("status") Integer status,
                    @Param("beginScheduleDate") Date beginScheduleDate,
                    @Param("endScheduleDate") Date endScheduleDate);

    int increaseSourceUsedIfAvailable(@Param("id") Long id);

    int decreaseSourceUsedIfPossible(@Param("id") Long id);
}
