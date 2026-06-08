package com.smart.hospital.web.controller.trace;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.trace.pojo.SurgeryProcedureLogPO;
import com.smart.hospital.service.trace.SurgeryProcedureLogService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.anotations.RoleRequired;
import com.smart.hospital.web.controller.trace.convertor.SurgeryProcedureLogVOConvertor;
import com.smart.hospital.web.controller.trace.vo.SurgeryProcedureLogQueryReqVO;
import com.smart.hospital.web.controller.trace.vo.SurgeryProcedureLogReqVO;
import com.smart.hospital.web.controller.trace.vo.SurgeryProcedureLogVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("trace/procedure-log")
@Api(tags = "手术过程日志接口")
@LoginRequired
@RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR", "TEST_ENGINEER", "VIEWER"})
public class SurgeryProcedureLogController {

    @Autowired
    private SurgeryProcedureLogService surgeryProcedureLogService;

    @PostMapping("create")
    @ApiOperation("写入手术过程日志")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR"})
    public CommonResponse<SurgeryProcedureLogVO> create(@RequestBody @ApiParam("手术过程日志写入入参") SurgeryProcedureLogReqVO reqVO) {
        SurgeryProcedureLogPO po = surgeryProcedureLogService.createProcedureLog(SurgeryProcedureLogVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(SurgeryProcedureLogVOConvertor.INSTANCE.toVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("手术过程日志详情")
    public CommonResponse<SurgeryProcedureLogVO> detail(@RequestParam("id") @ApiParam("过程日志ID") Long id) {
        return CommonResponse.buildSuccess(SurgeryProcedureLogVOConvertor.INSTANCE.toVO(surgeryProcedureLogService.getProcedureLogDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("手术过程日志列表")
    public CommonResponse<PageResult<SurgeryProcedureLogVO>> list(SurgeryProcedureLogQueryReqVO reqVO) {
        PageResult<SurgeryProcedureLogPO> pageResult = surgeryProcedureLogService.queryProcedureLogList(
                reqVO.getSessionId(), reqVO.getEventType(), reqVO.getEventLevel(), reqVO.getOperatorId(),
                reqVO.getBeginLogTime(), reqVO.getEndLogTime(), reqVO.getPageNo(), reqVO.getPageSize());
        List<SurgeryProcedureLogVO> result = SurgeryProcedureLogVOConvertor.INSTANCE.toVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(
                pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result
        ));
    }
}
