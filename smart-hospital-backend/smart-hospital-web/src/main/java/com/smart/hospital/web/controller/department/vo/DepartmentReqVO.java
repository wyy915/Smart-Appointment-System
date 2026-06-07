package com.smart.hospital.web.controller.department.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("科室新增修改入参")
public class DepartmentReqVO {

    @ApiModelProperty("科室ID")
    private Long id;

    @ApiModelProperty("科室编码")
    private String deptCode;

    @ApiModelProperty("科室名称")
    private String deptName;

    @ApiModelProperty("科室类型")
    private Integer deptType;

    @ApiModelProperty("联系电话")
    private String phone;

    @ApiModelProperty("位置")
    private String location;

    @ApiModelProperty("描述")
    private String description;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("排序")
    private Integer sortNum;
}
