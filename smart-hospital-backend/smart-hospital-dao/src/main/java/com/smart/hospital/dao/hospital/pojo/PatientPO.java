package com.smart.hospital.dao.hospital.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 患者档案实体，对应表 patient。
 */
@Data
public class PatientPO implements Serializable {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 关联系统用户 ID，可为空
     */
    private Long userId;

    /**
     * 患者编号/就诊卡号
     */
    private String patientNo;

    /**
     * 患者姓名
     */
    private String patientName;

    /**
     * 性别：1-男 2-女
     */
    private Integer gender;

    /**
     * 出生日期
     */
    private Date birthDate;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 地址
     */
    private String address;

    /**
     * 血型
     */
    private String bloodType;

    /**
     * 紧急联系人
     */
    private String emergencyContact;

    /**
     * 紧急联系人电话
     */
    private String emergencyPhone;

    /**
     * 过敏史
     */
    private String allergyHistory;

    /**
     * 状态：1-有效 0-停用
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
