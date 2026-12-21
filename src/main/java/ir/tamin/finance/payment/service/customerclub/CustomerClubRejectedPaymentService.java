package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.rejectedpayment.CustomerClubRejectedPaymentDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.CustomerClubRejectedPaymentResult;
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
public class CustomerClubRejectedPaymentService extends RejectedPaymentAbstractServiceImpl<CustomerClubRejectedPaymentDTO, CustomerClubRejectedPaymentResult> {
    public CustomerClubRejectedPaymentService(RejectedPaymentRepository rejectedPaymentRepository, RejectedPaymentMapper rejectedPaymentMapper, SystemTypeService systemTypeService, PaymentGroupService paymentGroupService, RemovePaymentService removePaymentService, TokenContext tokenContext, ReturnPaymentHeadService returnPaymentHeadService, ReturnPaymentDetailQueryDslRepository returnPaymentDetailQueryDslRepository, RejectedPaymentProcessorMapper<CustomerClubRejectedPaymentDTO, CustomerClubRejectedPaymentResult> rejectedPaymentProcessorMapper, RejectedPaymentRepositoryProcessor<CustomerClubRejectedPaymentDTO> rejectedPaymentRepositoryProcessor) {
        super(rejectedPaymentRepository, rejectedPaymentMapper, systemTypeService, paymentGroupService, removePaymentService, tokenContext, returnPaymentHeadService, returnPaymentDetailQueryDslRepository, rejectedPaymentProcessorMapper, rejectedPaymentRepositoryProcessor);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
