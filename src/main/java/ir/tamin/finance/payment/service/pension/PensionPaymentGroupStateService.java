package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.PaymentGroupStatesMapper;
import ir.tamin.finance.payment.repository.PaymentGroupStatesRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentGroupStateAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PensionPaymentGroupStateService extends PaymentGroupStateAbstractServiceImpl {

    public PensionPaymentGroupStateService(PaymentGroupService paymentGroupService, PaymentGroupStatesRepository paymentGroupStatesRepository, PaymentGroupStatesMapper paymentGroupStatesMapper) {
        super(paymentGroupService, paymentGroupStatesRepository, paymentGroupStatesMapper);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
