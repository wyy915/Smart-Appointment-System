package com.smart.hospital.web.controller.department;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.hospital.pojo.DepartmentPO;
import com.smart.hospital.service.hospital.DepartmentService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.controller.department.convertor.DepartmentVOConvertor;
import com.smart.hospital.web.controller.department.vo.DepartmentQueryReqVO;
import com.smart.hospital.web.controller.department.vo.DepartmentReqVO;
import com.smart.hospital.web.controller.department.vo.DepartmentVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("department")
@Api(tags = "科室管理接口")
@LoginRequired
@ConditionalOnProperty(name = "feature.legacy-outpatient.enabled", havingValue = "true")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping("create")
    @ApiOperation("新增科室")
    public CommonResponse<DepartmentVO> create(@RequestBody @ApiParam("科室新增入参") DepartmentReqVO reqVO) {
        DepartmentPO po = departmentService.createDepartment(DepartmentVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(DepartmentVOConvertor.INSTANCE.toVO(po));
    }

    @PostMapping("update")
    @ApiOperation("更新科室")
    public CommonResponse<DepartmentVO> update(@RequestBody @ApiParam("科室修改入参") DepartmentReqVO reqVO) {
        DepartmentPO po = departmentService.updateDepartment(DepartmentVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(DepartmentVOConvertor.INSTANCE.toVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("科室详情")
    public CommonResponse<DepartmentVO> detail(@RequestParam("id") @ApiParam("科室ID") Long id) {
        return CommonResponse.buildSuccess(DepartmentVOConvertor.INSTANCE.toVO(departmentService.getDepartmentDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("科室列表")
    public CommonResponse<PageResult<DepartmentVO>> list(DepartmentQueryReqVO reqVO) {
        PageResult<DepartmentPO> pageResult = departmentService.queryDepartmentList(reqVO.getKeywords(), reqVO.getStatus(), reqVO.getPageNo(), reqVO.getPageSize());
        List<DepartmentVO> result = DepartmentVOConvertor.INSTANCE.toVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result));
    }

    @PostMapping("disable")
    @ApiOperation("停用科室")
    public CommonResponse<Boolean> disable(@RequestParam("id") @ApiParam("科室ID") Long id) {
        return CommonResponse.buildSuccess(departmentService.disableDepartment(id));
    }

    @GetMapping("enabled")
    @ApiOperation("启用科室列表")
    public CommonResponse<List<DepartmentVO>> enabledList() {
        return CommonResponse.buildSuccess(DepartmentVOConvertor.INSTANCE.toVOS(departmentService.getEnabledDepartments()));
    }
}
