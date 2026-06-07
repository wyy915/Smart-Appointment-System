package com.smart.hospital.dao.system.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 角色实体，对应表 sys_role。用来描述 ADMIN、DOCTOR、PATIENT 这类角色。
 */
@Data
public class SysRolePO implements Serializable {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 角色编码
     */
    private String roleCode;

    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 状态：1-启用 0-禁用
     */
    private Integer status;

    /**
     * 排序值
     */
    private Integer sortNum;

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
