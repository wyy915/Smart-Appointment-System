package com.smart.hospital.dao.hospital.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 科室实体，对应表 department。
 * 科室基础资料实体，后面科室管理、医生归属、统计报表都会用到它。
 */
@Data
public class DepartmentPO implements Serializable {

    /**
     * 主键 ID
     */
    private Long id;

    /**
     * 科室编码
     */
    private String deptCode;

    /**
     * 科室名称
     */
    private String deptName;

    /**
     * 科室类型：1-门诊 2-医技 3-行政
     */
    private Integer deptType;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 科室位置
     */
    private String location;

    /**
     * 科室描述
     */
    private String description;

    /**
     * 状态：1-启用 0-停用
     */
    private Integer status;

    /**
     * 排序值
     */
    private Integer sortNum;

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
