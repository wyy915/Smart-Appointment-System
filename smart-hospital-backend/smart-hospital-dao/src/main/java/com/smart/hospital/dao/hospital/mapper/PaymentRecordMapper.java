package com.smart.hospital.dao.hospital.mapper;

import com.smart.hospital.dao.hospital.pojo.PaymentRecordPO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 支付记录数据库操作 Mapper。
 */
public interface PaymentRecordMapper {

    int insertSelective(PaymentRecordPO paymentRecordPO);

    PaymentRecordPO selectOneByPaymentNo(@Param("paymentNo") String paymentNo);

    List<PaymentRecordPO> selectAllByChargeOrderId(@Param("chargeOrderId") Long chargeOrderId);

    List<PaymentRecordPO> search(@Param("patientId") Long patientId,
                                 @Param("appointmentId") Long appointmentId,
                                 @Param("paymentStatus") Integer paymentStatus,
                                 @Param("payMethod") Integer payMethod,
                                 @Param("beginPayTime") Date beginPayTime,
                                 @Param("endPayTime") Date endPayTime,
                                 @Param("offset") Long offset,
                                 @Param("limit") Integer limit);

    int searchCount(@Param("patientId") Long patientId,
                    @Param("appointmentId") Long appointmentId,
                    @Param("paymentStatus") Integer paymentStatus,
                    @Param("payMethod") Integer payMethod,
                    @Param("beginPayTime") Date beginPayTime,
                    @Param("endPayTime") Date endPayTime);
}
