package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("手术方案主记录展示对象")
public class SurgicalPlanVO {

    @ApiModelProperty("方案ID")
    private Long id;

    @ApiModelProperty("方案编号")
    private String planNo;

    @ApiModelProperty("病例ID")
    private Long caseId;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("方案名称")
    private String planName;

    @ApiModelProperty("方案类型")
    private Integer planType;

    @ApiModelProperty("当前版本ID")
    private Long currentVersionId;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("方案负责人用户ID")
    private Long ownerUserId;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;
}
