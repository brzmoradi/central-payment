package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailQueryDslRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentGroupStatesService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.UpdatePaymentLastStatusService;
import ir.tamin.finance.payment.service.abstraction.impl.SentToSystemPaymentGroupAbstractServiceImpl;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadService;
import org.springframework.stereotype.Service;

@Service
public class PensionSentToSystemPaymentGroupService extends SentToSystemPaymentGroupAbstractServiceImpl {

    public PensionSentToSystemPaymentGroupService(PaymentGroupService paymentGroupService, PaymentStatusService paymentStatusService, PaymentGroupStatesService paymentGroupStatesService, UpdatePaymentLastStatusService updatePaymentLastStatusService, ReturnPaymentHeadService returnPaymentHeadService, ReturnPaymentDetailQueryDslRepository returnPaymentDetailQueryDslRepository) {
        super(paymentGroupService, paymentStatusService, paymentGroupStatesService, updatePaymentLastStatusService, returnPaymentHeadService, returnPaymentDetailQueryDslRepository);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
