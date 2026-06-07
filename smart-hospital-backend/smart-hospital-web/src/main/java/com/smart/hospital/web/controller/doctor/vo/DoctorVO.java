package com.smart.hospital.web.controller.doctor.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("医生展示对象")
public class DoctorVO {

    @ApiModelProperty("医生ID")
    private Long id;

    @ApiModelProperty("系统用户ID")
    private Long userId;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("医生编码")
    private String doctorCode;

    @ApiModelProperty("性别")
    private Integer gender;

    @ApiModelProperty("职称")
    private String title;

    @ApiModelProperty("擅长")
    private String specialty;

    @ApiModelProperty("简介")
    private String introduction;

    @ApiModelProperty("出诊状态")
    private Integer outpatientStatus;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;
}
