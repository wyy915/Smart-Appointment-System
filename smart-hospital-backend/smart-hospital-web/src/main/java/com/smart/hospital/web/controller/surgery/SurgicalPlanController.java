package com.smart.hospital.web.controller.surgery;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.surgery.pojo.SurgicalPlanPO;
import com.smart.hospital.dao.surgery.pojo.SurgicalPlanVersionPO;
import com.smart.hospital.service.surgery.SurgicalPlanService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.anotations.RoleRequired;
import com.smart.hospital.web.controller.surgery.convertor.SurgicalPlanVOConvertor;
import com.smart.hospital.web.controller.surgery.vo.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("surgery/plan")
@Api(tags = "手术方案与版本接口")
@LoginRequired
@RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "TEST_ENGINEER", "VIEWER"})
public class SurgicalPlanController {

    @Autowired
    private SurgicalPlanService surgicalPlanService;

    @PostMapping("create")
    @ApiOperation("创建手术方案主记录")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER"})
    public CommonResponse<SurgicalPlanVO> create(@RequestBody @ApiParam("手术方案主记录新增入参") SurgicalPlanReqVO reqVO) {
        SurgicalPlanPO po = surgicalPlanService.createSurgicalPlan(SurgicalPlanVOConvertor.INSTANCE.recordReqToPO(reqVO));
        return CommonResponse.buildSuccess(SurgicalPlanVOConvertor.INSTANCE.toRecordVO(po));
    }

    @PostMapping("update")
    @ApiOperation("更新手术方案主记录")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER"})
    public CommonResponse<SurgicalPlanVO> update(@RequestBody @ApiParam("手术方案主记录修改入参") SurgicalPlanReqVO reqVO) {
        SurgicalPlanPO po = surgicalPlanService.updateSurgicalPlan(SurgicalPlanVOConvertor.INSTANCE.recordReqToPO(reqVO));
        return CommonResponse.buildSuccess(SurgicalPlanVOConvertor.INSTANCE.toRecordVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("手术方案主记录详情")
    public CommonResponse<SurgicalPlanVO> detail(@RequestParam("id") @ApiParam("方案ID") Long id) {
        return CommonResponse.buildSuccess(SurgicalPlanVOConvertor.INSTANCE.toRecordVO(surgicalPlanService.getSurgicalPlanDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("手术方案主记录列表")
    public CommonResponse<PageResult<SurgicalPlanVO>> list(SurgicalPlanQueryReqVO reqVO) {
        PageResult<SurgicalPlanPO> pageResult = surgicalPlanService.querySurgicalPlanList(
                reqVO.getCaseId(), reqVO.getPatientId(), reqVO.getStatus(),
                reqVO.getPlanType(), reqVO.getKeywords(), reqVO.getPageNo(), reqVO.getPageSize());
        List<SurgicalPlanVO> result = SurgicalPlanVOConvertor.INSTANCE.toRecordVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(
                pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result
        ));
    }

    @PostMapping("version/create")
    @ApiOperation("新增手术方案版本")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER"})
    public CommonResponse<SurgicalPlanVersionVO> createVersion(@RequestBody @ApiParam("手术方案版本新增入参") SurgicalPlanVersionCreateReqVO reqVO) {
        SurgicalPlanVersionPO po = surgicalPlanService.createSurgicalPlanVersion(SurgicalPlanVOConvertor.INSTANCE.versionCreateReqToPO(reqVO));
        return CommonResponse.buildSuccess(SurgicalPlanVOConvertor.INSTANCE.toVersionVO(po));
    }

    @PostMapping("version/publish")
    @ApiOperation("发布手术方案版本")
    @RoleRequired({"SURGEON"})
    public CommonResponse<SurgicalPlanVersionVO> publishVersion(@RequestBody @ApiParam("手术方案版本发布入参") SurgicalPlanVersionPublishReqVO reqVO) {
        SurgicalPlanVersionPO po = surgicalPlanService.publishSurgicalPlanVersion(reqVO.getVersionId(), reqVO.getReviewedBy(), reqVO.getPublishedBy());
        return CommonResponse.buildSuccess(SurgicalPlanVOConvertor.INSTANCE.toVersionVO(po));
    }

    @GetMapping("version/detail")
    @ApiOperation("手术方案版本详情")
    public CommonResponse<SurgicalPlanVersionVO> versionDetail(@RequestParam("id") @ApiParam("方案版本ID") Long id) {
        return CommonResponse.buildSuccess(SurgicalPlanVOConvertor.INSTANCE.toVersionVO(surgicalPlanService.getSurgicalPlanVersionDetail(id)));
    }

    @GetMapping("version/list")
    @ApiOperation("手术方案版本列表")
    public CommonResponse<List<SurgicalPlanVersionVO>> versionList(@RequestParam("planId") @ApiParam("方案ID") Long planId) {
        return CommonResponse.buildSuccess(SurgicalPlanVOConvertor.INSTANCE.toVersionVOS(
                surgicalPlanService.querySurgicalPlanVersionList(planId)
        ));
    }
}
