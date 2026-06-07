package com.smart.hospital.dao.hospital.pojo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 支付记录实体，对应表 payment_record。
 */
@Data
public class PaymentRecordPO implements Serializable {

    private Long id;

    private String paymentNo;

    private Long chargeOrderId;

    private Long appointmentId;

    private Long patientId;

    private Integer payMethod;

    private BigDecimal payAmount;

    private Integer paymentStatus;

    private String transactionNo;

    private Long cashierUserId;

    private Date payTime;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
