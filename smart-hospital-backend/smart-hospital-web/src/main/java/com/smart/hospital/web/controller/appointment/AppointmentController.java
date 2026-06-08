package com.smart.hospital.web.controller.appointment;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.hospital.pojo.AppointmentPO;
import com.smart.hospital.service.hospital.AppointmentService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.controller.appointment.convertor.AppointmentVOConvertor;
import com.smart.hospital.web.controller.appointment.vo.AppointmentCancelReqVO;
import com.smart.hospital.web.controller.appointment.vo.AppointmentCreateReqVO;
import com.smart.hospital.web.controller.appointment.vo.AppointmentQueryReqVO;
import com.smart.hospital.web.controller.appointment.vo.AppointmentVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("appointment")
@Api(tags = "预约挂号接口")
@LoginRequired
@ConditionalOnProperty(name = "feature.legacy-outpatient.enabled", havingValue = "true")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("create")
    @ApiOperation("创建预约")
    public CommonResponse<AppointmentVO> create(@RequestBody @ApiParam("预约创建入参") AppointmentCreateReqVO reqVO) {
        AppointmentPO po = appointmentService.createAppointment(AppointmentVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(AppointmentVOConvertor.INSTANCE.toVO(po));
    }

    @PostMapping("cancel")
    @ApiOperation("取消预约")
    public CommonResponse<Boolean> cancel(@RequestBody @ApiParam("预约取消入参") AppointmentCancelReqVO reqVO) {
        return CommonResponse.buildSuccess(appointmentService.cancelAppointment(reqVO.getAppointmentId(), reqVO.getCancelReason()));
    }

    @GetMapping("detail")
    @ApiOperation("预约详情")
    public CommonResponse<AppointmentVO> detail(@RequestParam("appointmentId") @ApiParam("预约ID") Long appointmentId) {
        return CommonResponse.buildSuccess(AppointmentVOConvertor.INSTANCE.toVO(appointmentService.getAppointmentDetail(appointmentId)));
    }

    @GetMapping("list")
    @ApiOperation("预约列表")
    public CommonResponse<PageResult<AppointmentVO>> list(AppointmentQueryReqVO reqVO) {
        PageResult<AppointmentPO> pageResult = appointmentService.queryAppointmentList(
                reqVO.getPatientId(), reqVO.getDoctorId(), reqVO.getDepartmentId(), reqVO.getStatus(),
                reqVO.getBeginAppointmentDate(), reqVO.getEndAppointmentDate(), reqVO.getPageNo(), reqVO.getPageSize());
        List<AppointmentVO> result = AppointmentVOConvertor.INSTANCE.toVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result));
    }
}
