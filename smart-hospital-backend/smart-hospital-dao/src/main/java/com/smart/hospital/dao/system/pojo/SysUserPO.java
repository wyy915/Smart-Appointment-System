package com.smart.hospital.dao.system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 系统用户实体，对应表 sys_user。
 */
@Data
public class SysUserPO implements Serializable {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 登录用户名
     */
    private String username;

    /**
     * 密码哈希
     */
    private String password;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 用户类型：1-admin 2-doctor 3-nurse 4-cashier 5-patient
     */
    private Integer userType;

    /**
     * 状态：1-启用 0-禁用
     */
    private Integer status;

    /**
     * 最后登录时间
     */
    private Date lastLoginTime;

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
