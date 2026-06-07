package com.smart.hospital.web.controller.billing.convertor;

import com.smart.hospital.dao.hospital.pojo.ChargeOrderPO;
import com.smart.hospital.dao.hospital.pojo.PaymentRecordPO;
import com.smart.hospital.web.controller.billing.vo.ChargeOrderVO;
import com.smart.hospital.web.controller.billing.vo.PaymentRecordVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T14:34:13+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class BillingVOConvertorImpl implements BillingVOConvertor {

    @Override
    public ChargeOrderVO toChargeOrderVO(ChargeOrderPO po) {
        if ( po == null ) {
            return null;
        }

        ChargeOrderVO chargeOrderVO = new ChargeOrderVO();

        chargeOrderVO.setAppointmentId( po.getAppointmentId() );
        chargeOrderVO.setCashierUserId( po.getCashierUserId() );
        chargeOrderVO.setChargeType( po.getChargeType() );
        chargeOrderVO.setDepartmentId( po.getDepartmentId() );
        chargeOrderVO.setDiscountAmount( po.getDiscountAmount() );
        chargeOrderVO.setDoctorId( po.getDoctorId() );
        chargeOrderVO.setId( po.getId() );
        chargeOrderVO.setOrderAmount( po.getOrderAmount() );
        chargeOrderVO.setOrderNo( po.getOrderNo() );
        chargeOrderVO.setPaidAmount( po.getPaidAmount() );
        chargeOrderVO.setPatientId( po.getPatientId() );
        chargeOrderVO.setPayTime( po.getPayTime() );
        chargeOrderVO.setPayableAmount( po.getPayableAmount() );
        chargeOrderVO.setRemark( po.getRemark() );
        chargeOrderVO.setStatus( po.getStatus() );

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

        paymentRecordVO.setAppointmentId( po.getAppointmentId() );
        paymentRecordVO.setCashierUserId( po.getCashierUserId() );
        paymentRecordVO.setChargeOrderId( po.getChargeOrderId() );
        paymentRecordVO.setId( po.getId() );
        paymentRecordVO.setPatientId( po.getPatientId() );
        paymentRecordVO.setPayAmount( po.getPayAmount() );
        paymentRecordVO.setPayMethod( po.getPayMethod() );
        paymentRecordVO.setPayTime( po.getPayTime() );
        paymentRecordVO.setPaymentNo( po.getPaymentNo() );
        paymentRecordVO.setPaymentStatus( po.getPaymentStatus() );
        paymentRecordVO.setRemark( po.getRemark() );
        paymentRecordVO.setTransactionNo( po.getTransactionNo() );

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
