package com.smart.hospital.web.controller.surgery;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.surgery.pojo.CalibrationRecordPO;
import com.smart.hospital.dao.surgery.pojo.CalibrationVersionPO;
import com.smart.hospital.service.surgery.CalibrationService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.anotations.RoleRequired;
import com.smart.hospital.web.controller.surgery.convertor.CalibrationVOConvertor;
import com.smart.hospital.web.controller.surgery.vo.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("surgery/calibration")
@Api(tags = "标定记录与版本接口")
@LoginRequired
@RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "TEST_ENGINEER", "VIEWER"})
public class CalibrationController {

    @Autowired
    private CalibrationService calibrationService;

    @PostMapping("create")
    @ApiOperation("创建标定主记录")
    @RoleRequired({"CLINICAL_ENGINEER"})
    public CommonResponse<CalibrationRecordVO> create(@RequestBody @ApiParam("标定主记录新增入参") CalibrationRecordReqVO reqVO) {
        CalibrationRecordPO po = calibrationService.createCalibrationRecord(CalibrationVOConvertor.INSTANCE.recordReqToPO(reqVO));
        return CommonResponse.buildSuccess(CalibrationVOConvertor.INSTANCE.toRecordVO(po));
    }

    @PostMapping("update")
    @ApiOperation("更新标定主记录")
    @RoleRequired({"CLINICAL_ENGINEER"})
    public CommonResponse<CalibrationRecordVO> update(@RequestBody @ApiParam("标定主记录修改入参") CalibrationRecordReqVO reqVO) {
        CalibrationRecordPO po = calibrationService.updateCalibrationRecord(CalibrationVOConvertor.INSTANCE.recordReqToPO(reqVO));
        return CommonResponse.buildSuccess(CalibrationVOConvertor.INSTANCE.toRecordVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("标定主记录详情")
    public CommonResponse<CalibrationRecordVO> detail(@RequestParam("id") @ApiParam("标定记录ID") Long id) {
        return CommonResponse.buildSuccess(CalibrationVOConvertor.INSTANCE.toRecordVO(calibrationService.getCalibrationRecordDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("标定主记录列表")
    public CommonResponse<PageResult<CalibrationRecordVO>> list(CalibrationRecordQueryReqVO reqVO) {
        PageResult<CalibrationRecordPO> pageResult = calibrationService.queryCalibrationRecordList(
                reqVO.getCaseId(), reqVO.getPatientId(), reqVO.getStatus(), reqVO.getCalibrationType(),
                reqVO.getPageNo(), reqVO.getPageSize());
        List<CalibrationRecordVO> result = CalibrationVOConvertor.INSTANCE.toRecordVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(
                pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result
        ));
    }

    @PostMapping("version/create")
    @ApiOperation("新增标定版本")
    @RoleRequired({"CLINICAL_ENGINEER"})
    public CommonResponse<CalibrationVersionVO> createVersion(@RequestBody @ApiParam("标定版本新增入参") CalibrationVersionCreateReqVO reqVO) {
        CalibrationVersionPO po = calibrationService.createCalibrationVersion(CalibrationVOConvertor.INSTANCE.versionCreateReqToPO(reqVO));
        return CommonResponse.buildSuccess(CalibrationVOConvertor.INSTANCE.toVersionVO(po));
    }

    @PostMapping("version/publish")
    @ApiOperation("发布标定版本")
    @RoleRequired({"CLINICAL_ENGINEER"})
    public CommonResponse<CalibrationVersionVO> publishVersion(@RequestBody @ApiParam("标定版本发布入参") CalibrationVersionPublishReqVO reqVO) {
        CalibrationVersionPO po = calibrationService.publishCalibrationVersion(reqVO.getVersionId(), reqVO.getPublishedBy());
        return CommonResponse.buildSuccess(CalibrationVOConvertor.INSTANCE.toVersionVO(po));
    }

    @GetMapping("version/detail")
    @ApiOperation("标定版本详情")
    public CommonResponse<CalibrationVersionVO> versionDetail(@RequestParam("id") @ApiParam("标定版本ID") Long id) {
        return CommonResponse.buildSuccess(CalibrationVOConvertor.INSTANCE.toVersionVO(calibrationService.getCalibrationVersionDetail(id)));
    }

    @GetMapping("version/list")
    @ApiOperation("标定版本列表")
    public CommonResponse<List<CalibrationVersionVO>> versionList(@RequestParam("calibrationRecordId") @ApiParam("标定记录ID") Long calibrationRecordId) {
        return CommonResponse.buildSuccess(CalibrationVOConvertor.INSTANCE.toVersionVOS(
                calibrationService.queryCalibrationVersionList(calibrationRecordId)
        ));
    }
}
