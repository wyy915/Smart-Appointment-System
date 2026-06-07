package com.smart.hospital.web.controller.patient;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.hospital.pojo.PatientPO;
import com.smart.hospital.service.hospital.PatientService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.controller.patient.convertor.PatientVOConvertor;
import com.smart.hospital.web.controller.patient.vo.PatientQueryReqVO;
import com.smart.hospital.web.controller.patient.vo.PatientReqVO;
import com.smart.hospital.web.controller.patient.vo.PatientVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("patient")
@Api(tags = "患者管理接口")
@LoginRequired
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping("create")
    @ApiOperation("新增患者")
    public CommonResponse<PatientVO> create(@RequestBody @ApiParam("患者新增入参") PatientReqVO reqVO) {
        PatientPO po = patientService.createPatient(PatientVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(PatientVOConvertor.INSTANCE.toVO(po));
    }

    @PostMapping("update")
    @ApiOperation("更新患者")
    public CommonResponse<PatientVO> update(@RequestBody @ApiParam("患者修改入参") PatientReqVO reqVO) {
        PatientPO po = patientService.updatePatient(PatientVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(PatientVOConvertor.INSTANCE.toVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("患者详情")
    public CommonResponse<PatientVO> detail(@RequestParam("id") @ApiParam("患者ID") Long id) {
        return CommonResponse.buildSuccess(PatientVOConvertor.INSTANCE.toVO(patientService.getPatientDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("患者列表")
    public CommonResponse<PageResult<PatientVO>> list(PatientQueryReqVO reqVO) {
        PageResult<PatientPO> pageResult = patientService.queryPatientList(reqVO.getKeywords(), reqVO.getStatus(), reqVO.getPageNo(), reqVO.getPageSize());
        List<PatientVO> result = PatientVOConvertor.INSTANCE.toVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result));
    }

    @PostMapping("bind-user")
    @ApiOperation("绑定患者账号")
    public CommonResponse<Boolean> bindUser(@RequestParam("patientId") @ApiParam("患者ID") Long patientId,
                                            @RequestParam("userId") @ApiParam("用户ID") Long userId) {
        return CommonResponse.buildSuccess(patientService.bindPatientUser(patientId, userId));
    }
}
