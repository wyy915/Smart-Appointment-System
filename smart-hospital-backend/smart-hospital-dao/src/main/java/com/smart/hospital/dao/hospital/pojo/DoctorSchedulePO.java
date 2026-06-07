package com.smart.hospital.dao.hospital.pojo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 医生排班实体，对应表 doctor_schedule。
 */
@Data
public class DoctorSchedulePO implements Serializable {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 医生 ID
     */
    private Long doctorId;

    /**
     * 科室 ID
     */
    private Long departmentId;

    /**
     * 排班日期
     */
    private Date scheduleDate;

    /**
     * 时段：1-上午 2-下午 3-晚上
     */
    private Integer timeSlot;

    /**
     * 开始时间
     */
    private String startTime;

    /**
     * 结束时间
     */
    private String endTime;

    /**
     * 总号源
     */
    private Integer sourceTotal;

    /**
     * 已用号源
     */
    private Integer sourceUsed;

    /**
     * 挂号费
     */
    private BigDecimal registrationFee;

    /**
     * 状态：1-开放 0-关闭
     */
    private Integer status;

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
