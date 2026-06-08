package com.smart.hospital.web.controller.trace;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.trace.pojo.AuditTraceLogPO;
import com.smart.hospital.service.trace.AuditTraceService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.anotations.RoleRequired;
import com.smart.hospital.web.controller.trace.convertor.AuditTraceVOConvertor;
import com.smart.hospital.web.controller.trace.vo.AuditTraceLogQueryReqVO;
import com.smart.hospital.web.controller.trace.vo.AuditTraceLogReqVO;
import com.smart.hospital.web.controller.trace.vo.AuditTraceLogVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("trace/audit")
@Api(tags = "审计追溯接口")
@LoginRequired
@RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "TEST_ENGINEER"})
public class AuditTraceController {

    @Autowired
    private AuditTraceService auditTraceService;

    @PostMapping("create")
    @ApiOperation("写入审计日志")
    @RoleRequired({"SURGEON", "CLINICAL_ENGINEER", "OPERATOR", "TEST_ENGINEER"})
    public CommonResponse<AuditTraceLogVO> create(@RequestBody @ApiParam("审计日志写入入参") AuditTraceLogReqVO reqVO) {
        AuditTraceLogPO po = auditTraceService.createAuditTraceLog(AuditTraceVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(AuditTraceVOConvertor.INSTANCE.toVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("审计日志详情")
    public CommonResponse<AuditTraceLogVO> detail(@RequestParam("id") @ApiParam("审计日志ID") Long id) {
        return CommonResponse.buildSuccess(AuditTraceVOConvertor.INSTANCE.toVO(auditTraceService.getAuditTraceDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("审计日志列表")
    public CommonResponse<PageResult<AuditTraceLogVO>> list(AuditTraceLogQueryReqVO reqVO) {
        PageResult<AuditTraceLogPO> pageResult = auditTraceService.queryAuditTraceList(
                reqVO.getBusinessType(), reqVO.getBusinessId(), reqVO.getVersionType(), reqVO.getVersionId(),
                reqVO.getActionType(), reqVO.getOperatorUserId(), reqVO.getBeginCreateTime(), reqVO.getEndCreateTime(),
                reqVO.getPageNo(), reqVO.getPageSize());
        List<AuditTraceLogVO> result = AuditTraceVOConvertor.INSTANCE.toVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(
                pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result
        ));
    }
}
