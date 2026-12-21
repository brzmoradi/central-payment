package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.PaymentGroupCalculatorService;
import ir.tamin.finance.payment.service.PaymentGroupDetailService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.finance.payment.service.PaymentStatesService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentGroupRemovePaymentAbstractServiceImpl;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentGroupRemovePaymentService extends PaymentGroupRemovePaymentAbstractServiceImpl {

    public CustomerClubPaymentGroupRemovePaymentService(PaymentGroupService paymentGroupService, PaymentService paymentService, MessageResourceHelper messageResourceHelper, PaymentStatesService paymentStatesService, PaymentGroupDetailService paymentGroupDetailService, PaymentGroupCalculatorService paymentGroupCalculatorService) {
        super(paymentGroupService, paymentService, messageResourceHelper, paymentStatesService, paymentGroupDetailService, paymentGroupCalculatorService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
