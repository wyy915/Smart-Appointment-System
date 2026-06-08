package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("手术方案版本展示对象")
public class SurgicalPlanVersionVO {

    @ApiModelProperty("方案版本ID")
    private Long id;

    @ApiModelProperty("方案ID")
    private Long planId;

    @ApiModelProperty("版本号")
    private Integer versionNo;

    @ApiModelProperty("来源版本ID")
    private Long sourceVersionId;

    @ApiModelProperty("方案摘要")
    private String planSummary;

    @ApiModelProperty("方案内容")
    private String planContent;

    @ApiModelProperty("方案哈希")
    private String planHash;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("是否当前版本")
    private Integer isCurrent;

    @ApiModelProperty("创建人用户ID")
    private Long createdBy;

    @ApiModelProperty("审核人用户ID")
    private Long reviewedBy;

    @ApiModelProperty("发布人用户ID")
    private Long publishedBy;

    @ApiModelProperty("发布时间")
    private Date publishedTime;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;
}
