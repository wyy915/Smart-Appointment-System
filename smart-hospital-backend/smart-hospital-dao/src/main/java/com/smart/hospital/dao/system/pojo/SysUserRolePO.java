package com.smart.hospital.dao.system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户角色关联实体，对应表 sys_user_role。
 * 用户和角色的关联实体，负责把“某个账号”挂到“某个角色”上。
 */
@Data
public class SysUserRolePO implements Serializable {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 用户 ID
     */
    private Long userId;

    /**
     * 角色 ID
     */
    private Long roleId;

    /**
     * 创建时间
     */
    private Date createTime;

    private static final long serialVersionUID = 1L;
}
