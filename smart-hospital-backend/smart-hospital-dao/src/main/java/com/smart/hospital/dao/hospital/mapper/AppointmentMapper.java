package com.smart.hospital.dao.hospital.mapper;

import com.smart.hospital.dao.hospital.pojo.AppointmentPO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 预约挂号表数据库操作 Mapper。
 */
public interface AppointmentMapper {

    int insertSelective(AppointmentPO appointmentPO);

    int updateSelective(AppointmentPO appointmentPO);

    AppointmentPO selectOneById(@Param("id") Long id);

    AppointmentPO selectOneByAppointmentNo(@Param("appointmentNo") String appointmentNo);

    AppointmentPO selectOneActiveByPatientIdAndScheduleId(@Param("patientId") Long patientId,
                                                          @Param("scheduleId") Long scheduleId);

    Integer selectMaxQueueNoByScheduleId(@Param("scheduleId") Long scheduleId);

    List<AppointmentPO> search(@Param("patientId") Long patientId,
                               @Param("doctorId") Long doctorId,
                               @Param("departmentId") Long departmentId,
                               @Param("status") Integer status,
                               @Param("beginAppointmentDate") Date beginAppointmentDate,
                               @Param("endAppointmentDate") Date endAppointmentDate,
                               @Param("offset") Long offset,
                               @Param("limit") Integer limit);

    int searchCount(@Param("patientId") Long patientId,
                    @Param("doctorId") Long doctorId,
                    @Param("departmentId") Long departmentId,
                    @Param("status") Integer status,
                    @Param("beginAppointmentDate") Date beginAppointmentDate,
                    @Param("endAppointmentDate") Date endAppointmentDate);
}
