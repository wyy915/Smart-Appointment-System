package com.smart.hospital.web.controller.billing.convertor;

import com.smart.hospital.dao.hospital.pojo.ChargeOrderPO;
import com.smart.hospital.dao.hospital.pojo.PaymentRecordPO;
import com.smart.hospital.web.controller.billing.vo.ChargeOrderVO;
import com.smart.hospital.web.controller.billing.vo.PaymentRecordVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface BillingVOConvertor {

    BillingVOConvertor INSTANCE = Mappers.getMapper(BillingVOConvertor.class);

    ChargeOrderVO toChargeOrderVO(ChargeOrderPO po);

    List<ChargeOrderVO> toChargeOrderVOS(List<ChargeOrderPO> pos);

    PaymentRecordVO toPaymentRecordVO(PaymentRecordPO po);

    List<PaymentRecordVO> toPaymentRecordVOS(List<PaymentRecordPO> pos);
}
