package com.smart.hospital.web.controller.report;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.service.report.ReportService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.controller.report.convertor.ReportVOConvertor;
import com.smart.hospital.web.controller.report.vo.DailyAppointmentStatVO;
import com.smart.hospital.web.controller.report.vo.DepartmentRevenueStatVO;
import com.smart.hospital.web.controller.report.vo.DoctorVisitStatVO;
import com.smart.hospital.web.controller.report.vo.ReportDateRangeReqVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("report")
@Api(tags = "报表接口")
@LoginRequired
@ConditionalOnProperty(name = "feature.legacy-outpatient.enabled", havingValue = "true")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("daily-appointment")
    @ApiOperation("每日预约统计")
    public CommonResponse<List<DailyAppointmentStatVO>> dailyAppointment(ReportDateRangeReqVO reqVO) {
        return CommonResponse.buildSuccess(ReportVOConvertor.INSTANCE.toDailyVOS(
                reportService.queryDailyAppointmentStats(reqVO.getBeginDate(), reqVO.getEndDate())
        ));
    }

    @GetMapping("department-revenue")
    @ApiOperation("科室收入统计")
    public CommonResponse<List<DepartmentRevenueStatVO>> departmentRevenue(ReportDateRangeReqVO reqVO) {
        return CommonResponse.buildSuccess(ReportVOConvertor.INSTANCE.toDepartmentVOS(
                reportService.queryDepartmentRevenueStats(reqVO.getBeginDate(), reqVO.getEndDate(), reqVO.getDepartmentId())
        ));
    }

    @GetMapping("doctor-visit")
    @ApiOperation("医生接诊统计")
    public CommonResponse<List<DoctorVisitStatVO>> doctorVisit(ReportDateRangeReqVO reqVO) {
        return CommonResponse.buildSuccess(ReportVOConvertor.INSTANCE.toDoctorVOS(
                reportService.queryDoctorVisitStats(reqVO.getBeginDate(), reqVO.getEndDate(), reqVO.getDoctorId())
        ));
    }
}
