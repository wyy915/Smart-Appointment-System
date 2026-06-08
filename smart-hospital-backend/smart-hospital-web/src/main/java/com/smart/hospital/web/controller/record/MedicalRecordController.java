package com.smart.hospital.web.controller.record;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.dao.hospital.pojo.MedicalRecordPO;
import com.smart.hospital.service.hospital.MedicalRecordService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.controller.record.convertor.MedicalRecordVOConvertor;
import com.smart.hospital.web.controller.record.vo.MedicalRecordCreateReqVO;
import com.smart.hospital.web.controller.record.vo.MedicalRecordQueryReqVO;
import com.smart.hospital.web.controller.record.vo.MedicalRecordVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("record")
@Api(tags = "病历接口")
@LoginRequired
@ConditionalOnProperty(name = "feature.legacy-outpatient.enabled", havingValue = "true")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @PostMapping("create")
    @ApiOperation("创建病历")
    public CommonResponse<MedicalRecordVO> create(@RequestBody @ApiParam("病历创建入参") MedicalRecordCreateReqVO reqVO) {
        MedicalRecordPO po = medicalRecordService.createMedicalRecord(MedicalRecordVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(MedicalRecordVOConvertor.INSTANCE.toVO(po));
    }

    @PostMapping("update")
    @ApiOperation("更新病历")
    public CommonResponse<MedicalRecordVO> update(@RequestBody @ApiParam("病历修改入参") MedicalRecordCreateReqVO reqVO) {
        MedicalRecordPO po = medicalRecordService.updateMedicalRecord(MedicalRecordVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(MedicalRecordVOConvertor.INSTANCE.toVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("病历详情")
    public CommonResponse<MedicalRecordVO> detail(@RequestParam("id") @ApiParam("病历ID") Long id) {
        return CommonResponse.buildSuccess(MedicalRecordVOConvertor.INSTANCE.toVO(medicalRecordService.getMedicalRecordDetail(id)));
    }

    @GetMapping("by-patient")
    @ApiOperation("按患者查询病历")
    public CommonResponse<List<MedicalRecordVO>> byPatient(@RequestParam("patientId") @ApiParam("患者ID") Long patientId) {
        return CommonResponse.buildSuccess(MedicalRecordVOConvertor.INSTANCE.toVOS(medicalRecordService.queryMedicalRecordsByPatient(patientId)));
    }

    @GetMapping("by-doctor")
    @ApiOperation("按医生查询病历")
    public CommonResponse<List<MedicalRecordVO>> byDoctor(@RequestParam("doctorId") @ApiParam("医生ID") Long doctorId) {
        return CommonResponse.buildSuccess(MedicalRecordVOConvertor.INSTANCE.toVOS(medicalRecordService.queryMedicalRecordsByDoctor(doctorId)));
    }

    @GetMapping("search")
    @ApiOperation("病历条件查询")
    public CommonResponse<List<MedicalRecordVO>> search(MedicalRecordQueryReqVO reqVO) {
        return CommonResponse.buildSuccess(MedicalRecordVOConvertor.INSTANCE.toVOS(
                medicalRecordService.searchMedicalRecords(reqVO.getPatientId(), reqVO.getDoctorId(), reqVO.getDepartmentId(), reqVO.getStatus(), reqVO.getKeywords())
        ));
    }
}
