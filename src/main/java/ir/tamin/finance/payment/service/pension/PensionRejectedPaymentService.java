package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.dto.rejectedpayment.PensionRejectedPaymentDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.PensionRejectedPaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.RejectedPaymentMapper;
import ir.tamin.finance.payment.mapper.processor.RejectedPaymentProcessorMapper;
import ir.tamin.finance.payment.repository.RejectedPaymentRepository;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailQueryDslRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.RemovePaymentService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.impl.RejectedPaymentAbstractServiceImpl;
import ir.tamin.finance.payment.service.processor.RejectedPaymentRepositoryProcessor;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadService;
import ir.tamin.springframework.security.tokencontext.TokenContext;
import org.springframework.stereotype.Service;

@Service
public class PensionRejectedPaymentService extends RejectedPaymentAbstractServiceImpl<PensionRejectedPaymentDTO, PensionRejectedPaymentResult> {
    public PensionRejectedPaymentService(RejectedPaymentRepository rejectedPaymentRepository, RejectedPaymentMapper rejectedPaymentMapper, SystemTypeService systemTypeService, PaymentGroupService paymentGroupService, RemovePaymentService removePaymentService, TokenContext tokenContext, ReturnPaymentHeadService returnPaymentHeadService, ReturnPaymentDetailQueryDslRepository returnPaymentDetailQueryDslRepository, RejectedPaymentProcessorMapper<PensionRejectedPaymentDTO, PensionRejectedPaymentResult> rejectedPaymentProcessorMapper, RejectedPaymentRepositoryProcessor<PensionRejectedPaymentDTO> rejectedPaymentRepositoryProcessor) {
        super(rejectedPaymentRepository, rejectedPaymentMapper, systemTypeService, paymentGroupService, removePaymentService, tokenContext, returnPaymentHeadService, returnPaymentDetailQueryDslRepository, rejectedPaymentProcessorMapper, rejectedPaymentRepositoryProcessor);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
