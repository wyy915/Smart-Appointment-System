package com.smart.hospital.web.controller.surgery.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("标定版本展示对象")
public class CalibrationVersionVO {

    @ApiModelProperty("标定版本ID")
    private Long id;

    @ApiModelProperty("标定记录ID")
    private Long calibrationRecordId;

    @ApiModelProperty("版本号")
    private Integer versionNo;

    @ApiModelProperty("来源版本ID")
    private Long sourceVersionId;

    @ApiModelProperty("标定参数快照")
    private String parameterSnapshot;

    @ApiModelProperty("参数哈希")
    private String parameterHash;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("是否当前版本")
    private Integer isCurrent;

    @ApiModelProperty("创建人用户ID")
    private Long createdBy;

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
