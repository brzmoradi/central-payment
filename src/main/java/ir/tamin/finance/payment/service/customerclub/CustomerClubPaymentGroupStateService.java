package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.PaymentGroupStatesMapper;
import ir.tamin.finance.payment.repository.PaymentGroupStatesRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentGroupStateAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentGroupStateService extends PaymentGroupStateAbstractServiceImpl {
    public CustomerClubPaymentGroupStateService(PaymentGroupService paymentGroupService, PaymentGroupStatesRepository paymentGroupStatesRepository, PaymentGroupStatesMapper paymentGroupStatesMapper) {
        super(paymentGroupService, paymentGroupStatesRepository, paymentGroupStatesMapper);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
