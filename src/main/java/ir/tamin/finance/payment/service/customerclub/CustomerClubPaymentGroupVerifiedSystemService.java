package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentGroupStatesService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.UpdatePaymentLastStatusService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentGroupVerifiedSystemServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentGroupVerifiedSystemService extends PaymentGroupVerifiedSystemServiceImpl {
    public CustomerClubPaymentGroupVerifiedSystemService(PaymentGroupService paymentGroupService, PaymentStatusService paymentStatusService, PaymentGroupStatesService paymentGroupStatesService, UpdatePaymentLastStatusService updatePaymentLastStatusService) {
        super(paymentGroupService, paymentStatusService, paymentGroupStatesService, updatePaymentLastStatusService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
