package com.smart.hospital.web.controller.schedule;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.hospital.pojo.DoctorSchedulePO;
import com.smart.hospital.service.hospital.DoctorScheduleService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.controller.schedule.convertor.DoctorScheduleVOConvertor;
import com.smart.hospital.web.controller.schedule.vo.DoctorScheduleQueryReqVO;
import com.smart.hospital.web.controller.schedule.vo.DoctorScheduleReqVO;
import com.smart.hospital.web.controller.schedule.vo.DoctorScheduleVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("schedule")
@Api(tags = "医生排班接口")
@LoginRequired
@ConditionalOnProperty(name = "feature.legacy-outpatient.enabled", havingValue = "true")
public class DoctorScheduleController {

    @Autowired
    private DoctorScheduleService doctorScheduleService;

    @PostMapping("create")
    @ApiOperation("新增排班")
    public CommonResponse<DoctorScheduleVO> create(@RequestBody @ApiParam("排班新增入参") DoctorScheduleReqVO reqVO) {
        DoctorSchedulePO po = doctorScheduleService.createSchedule(DoctorScheduleVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(DoctorScheduleVOConvertor.INSTANCE.toVO(po));
    }

    @PostMapping("update")
    @ApiOperation("更新排班")
    public CommonResponse<DoctorScheduleVO> update(@RequestBody @ApiParam("排班修改入参") DoctorScheduleReqVO reqVO) {
        DoctorSchedulePO po = doctorScheduleService.updateSchedule(DoctorScheduleVOConvertor.INSTANCE.reqToPO(reqVO));
        return CommonResponse.buildSuccess(DoctorScheduleVOConvertor.INSTANCE.toVO(po));
    }

    @GetMapping("detail")
    @ApiOperation("排班详情")
    public CommonResponse<DoctorScheduleVO> detail(@RequestParam("id") @ApiParam("排班ID") Long id) {
        return CommonResponse.buildSuccess(DoctorScheduleVOConvertor.INSTANCE.toVO(doctorScheduleService.getScheduleDetail(id)));
    }

    @GetMapping("list")
    @ApiOperation("排班列表")
    public CommonResponse<PageResult<DoctorScheduleVO>> list(DoctorScheduleQueryReqVO reqVO) {
        PageResult<DoctorSchedulePO> pageResult = doctorScheduleService.queryScheduleList(
                reqVO.getDepartmentId(), reqVO.getDoctorId(), reqVO.getStatus(),
                reqVO.getBeginScheduleDate(), reqVO.getEndScheduleDate(), reqVO.getPageNo(), reqVO.getPageSize());
        List<DoctorScheduleVO> result = DoctorScheduleVOConvertor.INSTANCE.toVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result));
    }

    @GetMapping("available")
    @ApiOperation("查询可预约排班")
    public CommonResponse<List<DoctorScheduleVO>> available(@RequestParam("departmentId") @ApiParam("科室ID") Long departmentId,
                                                            @RequestParam("scheduleDate") @DateTimeFormat(pattern = "yyyy-MM-dd") @ApiParam("排班日期") Date scheduleDate) {
        return CommonResponse.buildSuccess(DoctorScheduleVOConvertor.INSTANCE.toVOS(doctorScheduleService.queryAvailableSchedules(departmentId, scheduleDate)));
    }

    @PostMapping("close")
    @ApiOperation("关闭排班")
    public CommonResponse<Boolean> close(@RequestParam("id") @ApiParam("排班ID") Long id) {
        return CommonResponse.buildSuccess(doctorScheduleService.closeSchedule(id));
    }
}
