package com.smart.hospital.web.controller.doctor;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.hospital.pojo.DoctorPO;
import com.smart.hospital.service.hospital.DoctorService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.controller.doctor.convertor.DoctorVOConvertor;
import com.smart.hospital.web.controller.doctor.vo.DoctorQueryReqVO;
import com.smart.hospital.web.controller.doctor.vo.DoctorReqVO;
import com.smart.hospital.web.controller.doctor.vo.DoctorVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("doctor")
@Api(tags = "医生管理接口")
@LoginRequired
@ConditionalOnProperty(name = "feature.legacy-outpatient.enabled", havingValue = "true")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping("create")
    @ApiOperation("新增医生")
    public CommonResponse<DoctorVO> create(@RequestBody @ApiParam("医生新增入参") DoctorReqVO reqVO) {
        DoctorPO po = doctorService.createDoctor(DoctorVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(DoctorVOConvertor.INSTANCE.toVO(po));
    }

    @PostMapping("update")
    @ApiOperation("更新医生")
    public CommonResponse<DoctorVO> update(@RequestBody @ApiParam("医生修改入参") DoctorReqVO reqVO) {
        DoctorPO po = doctorService.updateDoctor(DoctorVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(DoctorVOConvertor.INSTANCE.toVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("医生详情")
    public CommonResponse<DoctorVO> detail(@RequestParam("id") @ApiParam("医生ID") Long id) {
        return CommonResponse.buildSuccess(DoctorVOConvertor.INSTANCE.toVO(doctorService.getDoctorDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("医生列表")
    public CommonResponse<PageResult<DoctorVO>> list(DoctorQueryReqVO reqVO) {
        PageResult<DoctorPO> pageResult = doctorService.queryDoctorList(reqVO.getKeywords(), reqVO.getDepartmentId(), reqVO.getStatus(), reqVO.getPageNo(), reqVO.getPageSize());
        List<DoctorVO> result = DoctorVOConvertor.INSTANCE.toVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result));
    }

    @GetMapping("by-department")
    @ApiOperation("按科室查询医生")
    public CommonResponse<List<DoctorVO>> queryByDepartment(@RequestParam("departmentId") @ApiParam("科室ID") Long departmentId) {
        return CommonResponse.buildSuccess(DoctorVOConvertor.INSTANCE.toVOS(doctorService.queryDoctorsByDepartment(departmentId)));
    }

    @PostMapping("disable")
    @ApiOperation("停用医生")
    public CommonResponse<Boolean> disable(@RequestParam("id") @ApiParam("医生ID") Long id) {
        return CommonResponse.buildSuccess(doctorService.disableDoctor(id));
    }
}
