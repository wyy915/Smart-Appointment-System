package com.smart.hospital.web.controller.clinical;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.clinical.pojo.PatientCasePO;
import com.smart.hospital.service.clinical.PatientCaseService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.anotations.RoleRequired;
import com.smart.hospital.web.controller.clinical.convertor.PatientCaseVOConvertor;
import com.smart.hospital.web.controller.clinical.vo.PatientCaseQueryReqVO;
import com.smart.hospital.web.controller.clinical.vo.PatientCaseReqVO;
import com.smart.hospital.web.controller.clinical.vo.PatientCaseVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clinical/case")
@Api(tags = "病例主线接口")
@LoginRequired
@RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR", "TEST_ENGINEER", "VIEWER"})
public class PatientCaseController {

    @Autowired
    private PatientCaseService patientCaseService;

    @PostMapping("create")
    @ApiOperation("创建病例")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR"})
    public CommonResponse<PatientCaseVO> create(@RequestBody @ApiParam("病例新增入参") PatientCaseReqVO reqVO) {
        PatientCasePO po = patientCaseService.createCase(PatientCaseVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(PatientCaseVOConvertor.INSTANCE.toVO(po));
    }

    @PostMapping("update")
    @ApiOperation("更新病例")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR"})
    public CommonResponse<PatientCaseVO> update(@RequestBody @ApiParam("病例修改入参") PatientCaseReqVO reqVO) {
        PatientCasePO po = patientCaseService.updateCase(PatientCaseVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(PatientCaseVOConvertor.INSTANCE.toVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("病例详情")
    public CommonResponse<PatientCaseVO> detail(@RequestParam("id") @ApiParam("病例ID") Long id) {
        return CommonResponse.buildSuccess(PatientCaseVOConvertor.INSTANCE.toVO(patientCaseService.getCaseDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("病例列表")
    public CommonResponse<PageResult<PatientCaseVO>> list(PatientCaseQueryReqVO reqVO) {
        PageResult<PatientCasePO> pageResult = patientCaseService.queryCaseList(
                reqVO.getPatientId(), reqVO.getDepartmentId(), reqVO.getAttendingDoctorId(),
                reqVO.getResponsibleEngineerId(), reqVO.getCaseStatus(), reqVO.getKeywords(),
                reqVO.getPageNo(), reqVO.getPageSize());
        List<PatientCaseVO> result = PatientCaseVOConvertor.INSTANCE.toVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(
                pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result
        ));
    }
}
