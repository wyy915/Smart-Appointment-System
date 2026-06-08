package com.smart.hospital.web.controller.surgery;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.surgery.pojo.SurgerySessionPO;
import com.smart.hospital.service.surgery.SurgerySessionService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.anotations.RoleRequired;
import com.smart.hospital.web.controller.surgery.convertor.SurgerySessionVOConvertor;
import com.smart.hospital.web.controller.surgery.vo.SurgerySessionQueryReqVO;
import com.smart.hospital.web.controller.surgery.vo.SurgerySessionReqVO;
import com.smart.hospital.web.controller.surgery.vo.SurgerySessionVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("surgery/session")
@Api(tags = "手术执行会话接口")
@LoginRequired
@RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "TEST_ENGINEER", "VIEWER"})
public class SurgerySessionController {

    @Autowired
    private SurgerySessionService surgerySessionService;

    @PostMapping("create")
    @ApiOperation("创建手术会话")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER"})
    public CommonResponse<SurgerySessionVO> create(@RequestBody @ApiParam("手术会话新增入参") SurgerySessionReqVO reqVO) {
        SurgerySessionPO po = surgerySessionService.createSession(SurgerySessionVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(SurgerySessionVOConvertor.INSTANCE.toVO(po));
    }

    @PostMapping("update")
    @ApiOperation("更新手术会话")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER"})
    public CommonResponse<SurgerySessionVO> update(@RequestBody @ApiParam("手术会话修改入参") SurgerySessionReqVO reqVO) {
        SurgerySessionPO po = surgerySessionService.updateSession(SurgerySessionVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(SurgerySessionVOConvertor.INSTANCE.toVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("手术会话详情")
    public CommonResponse<SurgerySessionVO> detail(@RequestParam("id") @ApiParam("会话ID") Long id) {
        return CommonResponse.buildSuccess(SurgerySessionVOConvertor.INSTANCE.toVO(surgerySessionService.getSessionDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("手术会话列表")
    public CommonResponse<PageResult<SurgerySessionVO>> list(SurgerySessionQueryReqVO reqVO) {
        PageResult<SurgerySessionPO> pageResult = surgerySessionService.querySessionList(
                reqVO.getCaseId(), reqVO.getPatientId(), reqVO.getSessionType(), reqVO.getStatus(),
                reqVO.getOperatorId(), reqVO.getSurgeonId(), reqVO.getBeginStartTime(), reqVO.getEndStartTime(),
                reqVO.getPageNo(), reqVO.getPageSize());
        List<SurgerySessionVO> result = SurgerySessionVOConvertor.INSTANCE.toVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(
                pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result
        ));
    }
}
