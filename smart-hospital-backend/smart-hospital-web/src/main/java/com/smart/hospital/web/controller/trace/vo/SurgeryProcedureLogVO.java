package com.smart.hospital.web.controller.trace.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("手术过程日志展示对象")
public class SurgeryProcedureLogVO {

    @ApiModelProperty("过程日志ID")
    private Long id;

    @ApiModelProperty("会话ID")
    private Long sessionId;

    @ApiModelProperty("日志时间")
    private Date logTime;

    @ApiModelProperty("步骤编码")
    private String stepCode;

    @ApiModelProperty("步骤名称")
    private String stepName;

    @ApiModelProperty("事件类型")
    private String eventType;

    @ApiModelProperty("事件级别")
    private Integer eventLevel;

    @ApiModelProperty("事件内容")
    private String eventContent;

    @ApiModelProperty("操作用户ID")
    private Long operatorId;

    @ApiModelProperty("关联版本类型")
    private String relatedVersionType;

    @ApiModelProperty("关联版本ID")
    private Long relatedVersionId;

    @ApiModelProperty("创建时间")
    private Date createTime;
}
