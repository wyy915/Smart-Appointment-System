package com.smart.hospital.service.hospital;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.hospital.mapper.AppointmentMapper;
import com.smart.hospital.dao.hospital.mapper.ChargeOrderMapper;
import com.smart.hospital.dao.hospital.mapper.PaymentRecordMapper;
import com.smart.hospital.dao.hospital.pojo.AppointmentPO;
import com.smart.hospital.dao.hospital.pojo.ChargeOrderPO;
import com.smart.hospital.dao.hospital.pojo.PaymentRecordPO;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.dao.system.pojo.SysUserPO;
import com.smart.hospital.service.snowflake.SnowflakeIdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 门诊收费服务。
 */
@Service
public class BillingService {

    private static final int CHARGE_TYPE_REGISTRATION = 1;
    private static final int CHARGE_STATUS_PENDING = 1;
    private static final int CHARGE_STATUS_PAID = 2;
    private static final int PAYMENT_STATUS_SUCCESS = 1;

    @Autowired
    private ChargeOrderMapper chargeOrderMapper;

    @Autowired
    private PaymentRecordMapper paymentRecordMapper;

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private AppointmentService appointmentService;

    public ChargeOrderPO createRegistrationChargeOrder(Long appointmentId) {
        CheckUtil.Biz.INSTANCE.noNull(appointmentId, "预约ID不能为空");
        AppointmentPO appointmentPO = appointmentMapper.selectOneById(appointmentId);
        CheckUtil.Biz.INSTANCE.noNull(appointmentPO, "预约不存在");

        List<ChargeOrderPO> existOrders = chargeOrderMapper.selectAllByAppointmentId(appointmentId);
        if (existOrders != null) {
            for (ChargeOrderPO existOrder : existOrders) {
                if (existOrder.getChargeType() != null && CHARGE_TYPE_REGISTRATION == existOrder.getChargeType()) {
                    return existOrder;
                }
            }
        }

        ChargeOrderPO chargeOrderPO = new ChargeOrderPO();
        chargeOrderPO.setOrderNo(String.valueOf(SnowflakeIdUtils.nextId()));
        chargeOrderPO.setAppointmentId(appointmentPO.getId());
        chargeOrderPO.setPatientId(appointmentPO.getPatientId());
        chargeOrderPO.setDoctorId(appointmentPO.getDoctorId());
        chargeOrderPO.setDepartmentId(appointmentPO.getDepartmentId());
        chargeOrderPO.setChargeType(CHARGE_TYPE_REGISTRATION);
        chargeOrderPO.setOrderAmount(appointmentPO.getRegistrationFee());
        chargeOrderPO.setDiscountAmount(java.math.BigDecimal.ZERO);
        chargeOrderPO.setPayableAmount(appointmentPO.getRegistrationFee());
        chargeOrderPO.setPaidAmount(java.math.BigDecimal.ZERO);
        chargeOrderPO.setStatus(CHARGE_STATUS_PENDING);
        chargeOrderMapper.insertSelective(chargeOrderPO);
        return chargeOrderPO;
    }

    @Transactional(rollbackFor = Exception.class)
    public PaymentRecordPO payChargeOrder(Long chargeOrderId, Integer payMethod, Long cashierUserId, String transactionNo, String remark) {
        CheckUtil.Biz.INSTANCE
                .noNull(chargeOrderId, "收费单ID不能为空")
                .noNull(payMethod, "支付方式不能为空");

        ChargeOrderPO chargeOrderPO = chargeOrderMapper.selectOneById(chargeOrderId);
        CheckUtil.Biz.INSTANCE
                .noNull(chargeOrderPO, "收费单不存在")
                .isTrue(CHARGE_STATUS_PENDING == chargeOrderPO.getStatus(), "当前收费单不可支付");

        if (cashierUserId != null) {
            SysUserPO cashierPO = sysUserMapper.selectOneById(cashierUserId);
            CheckUtil.Biz.INSTANCE.noNull(cashierPO, "收费员不存在");
        }

        PaymentRecordPO paymentRecordPO = new PaymentRecordPO();
        paymentRecordPO.setPaymentNo(String.valueOf(SnowflakeIdUtils.nextId()));
        paymentRecordPO.setChargeOrderId(chargeOrderPO.getId());
        paymentRecordPO.setAppointmentId(chargeOrderPO.getAppointmentId());
        paymentRecordPO.setPatientId(chargeOrderPO.getPatientId());
        paymentRecordPO.setPayMethod(payMethod);
        paymentRecordPO.setPayAmount(chargeOrderPO.getPayableAmount());
        paymentRecordPO.setPaymentStatus(PAYMENT_STATUS_SUCCESS);
        paymentRecordPO.setTransactionNo(transactionNo);
        paymentRecordPO.setCashierUserId(cashierUserId);
        paymentRecordPO.setPayTime(new Date());
        paymentRecordPO.setRemark(remark);
        paymentRecordMapper.insertSelective(paymentRecordPO);

        ChargeOrderPO updateOrder = new ChargeOrderPO();
        updateOrder.setId(chargeOrderPO.getId());
        updateOrder.setPaidAmount(chargeOrderPO.getPayableAmount());
        updateOrder.setStatus(CHARGE_STATUS_PAID);
        updateOrder.setCashierUserId(cashierUserId);
        updateOrder.setPayTime(paymentRecordPO.getPayTime());
        chargeOrderMapper.updateSelective(updateOrder);

        appointmentService.markAppointmentPaid(chargeOrderPO.getAppointmentId());
        return paymentRecordPO;
    }

    public PageResult<ChargeOrderPO> queryChargeOrderList(Long patientId, Long doctorId, Long departmentId, Integer status, Integer chargeType,
                                                          Date beginCreateTime, Date endCreateTime,
                                                          Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<ChargeOrderPO> result = chargeOrderMapper.search(patientId, doctorId, departmentId, status, chargeType,
                beginCreateTime, endCreateTime, offset, currentPageSize);
        int total = chargeOrderMapper.searchCount(patientId, doctorId, departmentId, status, chargeType, beginCreateTime, endCreateTime);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    public PageResult<PaymentRecordPO> queryPaymentRecordList(Long patientId, Long appointmentId, Integer paymentStatus, Integer payMethod,
                                                              Date beginPayTime, Date endPayTime,
                                                              Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<PaymentRecordPO> result = paymentRecordMapper.search(patientId, appointmentId, paymentStatus, payMethod,
                beginPayTime, endPayTime, offset, currentPageSize);
        int total = paymentRecordMapper.searchCount(patientId, appointmentId, paymentStatus, payMethod, beginPayTime, endPayTime);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }
}
