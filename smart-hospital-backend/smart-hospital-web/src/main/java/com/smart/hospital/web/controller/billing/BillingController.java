package com.smart.hospital.web.controller.billing;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.hospital.pojo.ChargeOrderPO;
import com.smart.hospital.dao.hospital.pojo.PaymentRecordPO;
import com.smart.hospital.service.hospital.BillingService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.controller.billing.convertor.BillingVOConvertor;
import com.smart.hospital.web.controller.billing.vo.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("billing")
@Api(tags = "收费接口")
@LoginRequired
@ConditionalOnProperty(name = "feature.legacy-outpatient.enabled", havingValue = "true")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @PostMapping("create-registration-order")
    @ApiOperation("创建挂号收费单")
    public CommonResponse<ChargeOrderVO> createRegistrationOrder(@RequestParam("appointmentId") @ApiParam("预约ID") Long appointmentId) {
        ChargeOrderPO po = billingService.createRegistrationChargeOrder(appointmentId);
        return CommonResponse.buildSuccess(BillingVOConvertor.INSTANCE.toChargeOrderVO(po));
    }

    @PostMapping("pay")
    @ApiOperation("支付收费单")
    public CommonResponse<PaymentRecordVO> pay(@RequestBody @ApiParam("支付入参") PaymentReqVO reqVO) {
        PaymentRecordPO po = billingService.payChargeOrder(reqVO.getChargeOrderId(), reqVO.getPayMethod(), reqVO.getCashierUserId(), reqVO.getTransactionNo(), reqVO.getRemark());
        return CommonResponse.buildSuccess(BillingVOConvertor.INSTANCE.toPaymentRecordVO(po));
    }

    @GetMapping("order-list")
    @ApiOperation("收费单列表")
    public CommonResponse<PageResult<ChargeOrderVO>> orderList(ChargeOrderQueryReqVO reqVO) {
        PageResult<ChargeOrderPO> pageResult = billingService.queryChargeOrderList(
                reqVO.getPatientId(), reqVO.getDoctorId(), reqVO.getDepartmentId(), reqVO.getStatus(), reqVO.getChargeType(),
                reqVO.getBeginCreateTime(), reqVO.getEndCreateTime(), reqVO.getPageNo(), reqVO.getPageSize());
        List<ChargeOrderVO> result = BillingVOConvertor.INSTANCE.toChargeOrderVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result));
    }

    @GetMapping("payment-list")
    @ApiOperation("支付记录列表")
    public CommonResponse<PageResult<PaymentRecordVO>> paymentList(PaymentRecordQueryReqVO reqVO) {
        PageResult<PaymentRecordPO> pageResult = billingService.queryPaymentRecordList(
                reqVO.getPatientId(), reqVO.getAppointmentId(), reqVO.getPaymentStatus(), reqVO.getPayMethod(),
                reqVO.getBeginPayTime(), reqVO.getEndPayTime(), reqVO.getPageNo(), reqVO.getPageSize());
        List<PaymentRecordVO> result = BillingVOConvertor.INSTANCE.toPaymentRecordVOS(pageResult.getResult());
        return CommonResponse.buildSuccess(PageResult.buildByResult(pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result));
    }
}
