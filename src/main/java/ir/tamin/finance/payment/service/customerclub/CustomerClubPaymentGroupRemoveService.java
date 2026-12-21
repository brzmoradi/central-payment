package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.PaymentGroupRepository;
import ir.tamin.finance.payment.service.PaymentGroupDetailService;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentGroupRemoveAbstractServiceImpl;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentGroupRemoveService extends PaymentGroupRemoveAbstractServiceImpl {

    public CustomerClubPaymentGroupRemoveService(PaymentGroupRepository paymentGroupRepository, PaymentStatusService paymentStatusService, PaymentService paymentService, PaymentGroupDetailService paymentGroupDetailService, MessageResourceHelper messageResourceHelper) {
        super(paymentGroupRepository, paymentStatusService, paymentService, paymentGroupDetailService, messageResourceHelper);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
