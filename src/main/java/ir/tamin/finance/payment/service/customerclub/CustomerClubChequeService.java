package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.ChequeMapper;
import ir.tamin.finance.payment.repository.ChequeRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentGroupStatesService;
import ir.tamin.finance.payment.service.abstraction.impl.ChequeAbstractServiceImpl;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubChequeService extends ChequeAbstractServiceImpl {
    public CustomerClubChequeService(ChequeRepository chequeRepository, PaymentGroupService paymentGroupService, ChequeMapper chequeMapper, PaymentGroupStatesService paymentGroupStatesService, RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor, MessageResourceHelper messageResourceHelper) {
        super(chequeRepository, paymentGroupService, chequeMapper, paymentGroupStatesService, rejectedPaymentServiceProcessor, messageResourceHelper);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
