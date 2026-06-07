package com.life.bank.palm.web.controller.billing.convertor;

import com.life.bank.palm.dao.hospital.pojo.ChargeOrderPO;
import com.life.bank.palm.dao.hospital.pojo.PaymentRecordPO;
import com.life.bank.palm.web.controller.billing.vo.ChargeOrderVO;
import com.life.bank.palm.web.controller.billing.vo.PaymentRecordVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-06T13:33:38+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_471 (Oracle Corporation)"
)
public class BillingVOConvertorImpl implements BillingVOConvertor {

    @Override
    public ChargeOrderVO toChargeOrderVO(ChargeOrderPO po) {
        if ( po == null ) {
            return null;
        }

        ChargeOrderVO chargeOrderVO = new ChargeOrderVO();

        chargeOrderVO.setId( po.getId() );
        chargeOrderVO.setOrderNo( po.getOrderNo() );
        chargeOrderVO.setAppointmentId( po.getAppointmentId() );
        chargeOrderVO.setPatientId( po.getPatientId() );
        chargeOrderVO.setDoctorId( po.getDoctorId() );
        chargeOrderVO.setDepartmentId( po.getDepartmentId() );
        chargeOrderVO.setChargeType( po.getChargeType() );
        chargeOrderVO.setOrderAmount( po.getOrderAmount() );
        chargeOrderVO.setDiscountAmount( po.getDiscountAmount() );
        chargeOrderVO.setPayableAmount( po.getPayableAmount() );
        chargeOrderVO.setPaidAmount( po.getPaidAmount() );
        chargeOrderVO.setStatus( po.getStatus() );
        chargeOrderVO.setCashierUserId( po.getCashierUserId() );
        chargeOrderVO.setPayTime( po.getPayTime() );
        chargeOrderVO.setRemark( po.getRemark() );

        return chargeOrderVO;
    }

    @Override
    public List<ChargeOrderVO> toChargeOrderVOS(List<ChargeOrderPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<ChargeOrderVO> list = new ArrayList<ChargeOrderVO>( pos.size() );
        for ( ChargeOrderPO chargeOrderPO : pos ) {
            list.add( toChargeOrderVO( chargeOrderPO ) );
        }

        return list;
    }

    @Override
    public PaymentRecordVO toPaymentRecordVO(PaymentRecordPO po) {
        if ( po == null ) {
            return null;
        }

        PaymentRecordVO paymentRecordVO = new PaymentRecordVO();

        paymentRecordVO.setId( po.getId() );
        paymentRecordVO.setPaymentNo( po.getPaymentNo() );
        paymentRecordVO.setChargeOrderId( po.getChargeOrderId() );
        paymentRecordVO.setAppointmentId( po.getAppointmentId() );
        paymentRecordVO.setPatientId( po.getPatientId() );
        paymentRecordVO.setPayMethod( po.getPayMethod() );
        paymentRecordVO.setPayAmount( po.getPayAmount() );
        paymentRecordVO.setPaymentStatus( po.getPaymentStatus() );
        paymentRecordVO.setTransactionNo( po.getTransactionNo() );
        paymentRecordVO.setCashierUserId( po.getCashierUserId() );
        paymentRecordVO.setPayTime( po.getPayTime() );
        paymentRecordVO.setRemark( po.getRemark() );

        return paymentRecordVO;
    }

    @Override
    public List<PaymentRecordVO> toPaymentRecordVOS(List<PaymentRecordPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<PaymentRecordVO> list = new ArrayList<PaymentRecordVO>( pos.size() );
        for ( PaymentRecordPO paymentRecordPO : pos ) {
            list.add( toPaymentRecordVO( paymentRecordPO ) );
        }

        return list;
    }
}
