package com.smart.hospital.dao.hospital.mapper;

import com.smart.hospital.dao.hospital.pojo.ChargeOrderPO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 门诊收费单数据库操作 Mapper。
 */
public interface ChargeOrderMapper {

    int insertSelective(ChargeOrderPO chargeOrderPO);

    int updateSelective(ChargeOrderPO chargeOrderPO);

    ChargeOrderPO selectOneById(@Param("id") Long id);

    ChargeOrderPO selectOneByOrderNo(@Param("orderNo") String orderNo);

    List<ChargeOrderPO> selectAllByAppointmentId(@Param("appointmentId") Long appointmentId);

    List<ChargeOrderPO> search(@Param("patientId") Long patientId,
                               @Param("doctorId") Long doctorId,
                               @Param("departmentId") Long departmentId,
                               @Param("status") Integer status,
                               @Param("chargeType") Integer chargeType,
                               @Param("beginCreateTime") Date beginCreateTime,
                               @Param("endCreateTime") Date endCreateTime,
                               @Param("offset") Long offset,
                               @Param("limit") Integer limit);

    int searchCount(@Param("patientId") Long patientId,
                    @Param("doctorId") Long doctorId,
                    @Param("departmentId") Long departmentId,
                    @Param("status") Integer status,
                    @Param("chargeType") Integer chargeType,
                    @Param("beginCreateTime") Date beginCreateTime,
                    @Param("endCreateTime") Date endCreateTime);
}
