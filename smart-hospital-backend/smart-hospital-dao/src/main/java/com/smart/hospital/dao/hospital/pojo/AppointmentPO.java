package com.smart.hospital.dao.hospital.pojo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 挂号预约实体，对应表 appointment。
 */
@Data
public class AppointmentPO implements Serializable {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 预约单号
     */
    private String appointmentNo;

    /**
     * 患者 ID
     */
    private Long patientId;

    /**
     * 排班 ID
     */
    private Long scheduleId;

    /**
     * 医生 ID
     */
    private Long doctorId;

    /**
     * 科室 ID
     */
    private Long departmentId;

    /**
     * 预约日期
     */
    private Date appointmentDate;

    /**
     * 时段：1-上午 2-下午 3-晚上
     */
    private Integer timeSlot;

    /**
     * 排队号
     */
    private Integer queueNo;

    /**
     * 挂号费快照
     */
    private BigDecimal registrationFee;

    /**
     * 状态：1-待支付 2-待就诊 3-已完成 4-已取消
     */
    private Integer status;

    /**
     * 症状描述
     */
    private String symptomDesc;

    /**
     * 取消原因
     */
    private String cancelReason;

    /**
     * 下单时间
     */
    private Date orderTime;

    /**
     * 支付时间
     */
    private Date payTime;

    /**
     * 就诊时间
     */
    private Date visitTime;

    /**
     * 完成时间
     */
    private Date finishTime;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
