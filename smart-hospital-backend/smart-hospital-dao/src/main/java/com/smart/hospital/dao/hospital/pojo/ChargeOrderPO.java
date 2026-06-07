package com.smart.hospital.dao.hospital.pojo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 门诊收费单实体，对应表 charge_order。
 */
@Data
public class ChargeOrderPO implements Serializable {

    private Long id;

    private String orderNo;

    private Long appointmentId;

    private Long patientId;

    private Long doctorId;

    private Long departmentId;

    private Integer chargeType;

    private BigDecimal orderAmount;

    private BigDecimal discountAmount;

    private BigDecimal payableAmount;

    private BigDecimal paidAmount;

    private Integer status;

    private Long cashierUserId;

    private Date payTime;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
