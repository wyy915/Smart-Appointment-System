package com.smart.hospital.dao.hospital.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 医生档案实体，对应表 doctor。
 */
@Data
public class DoctorPO implements Serializable {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 关联系统用户 ID
     */
    private Long userId;

    /**
     * 所属科室 ID
     */
    private Long departmentId;

    /**
     * 医生编码/工号
     */
    private String doctorCode;

    /**
     * 性别：1-男 2-女
     */
    private Integer gender;

    /**
     * 职称
     */
    private String title;

    /**
     * 擅长方向
     */
    private String specialty;

    /**
     * 医生简介
     */
    private String introduction;

    /**
     * 出诊状态：1-可出诊 0-不可出诊
     */
    private Integer outpatientStatus;

    /**
     * 状态：1-在职 0-停用
     */
    private Integer status;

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
