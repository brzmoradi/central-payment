package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.RejectedPaymentQueryDslRepository;
import ir.tamin.finance.payment.repository.RejectedPaymentRepository;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailQueryDslRepository;
import ir.tamin.finance.payment.service.PaymentGroupCalculatorService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.RemovePaymentService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.RejectedPaymentApprovedAbstractServiceImpl;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadService;
import ir.tamin.springframework.security.tokencontext.TokenContext;
import org.springframework.stereotype.Service;

@Service
public class PensionRejectedPaymentApprovedService extends RejectedPaymentApprovedAbstractServiceImpl {
    public PensionRejectedPaymentApprovedService(RejectedPaymentQueryDslRepository repository, SystemTypeService systemTypeService, PaymentGroupService paymentGroupService, RemovePaymentService removePaymentService, RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor, PaymentGroupCalculatorService paymentGroupCalculatorService, TokenContext tokenContext, RejectedPaymentRepository rejectedPaymentRepository, ReturnPaymentHeadService returnPaymentHeadService, ReturnPaymentDetailQueryDslRepository returnPaymentDetailQueryDslRepository) {
        super(repository, systemTypeService, paymentGroupService, removePaymentService, rejectedPaymentServiceProcessor, paymentGroupCalculatorService, tokenContext, rejectedPaymentRepository, returnPaymentHeadService, returnPaymentDetailQueryDslRepository);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
