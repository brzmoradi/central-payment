package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.bank.ExecuteBankRejectedPaymentInitStateCommand;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCreationCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.PaymentRetrieveRepository;
import ir.tamin.finance.payment.service.RejectedPaymentService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.ExecuteBankRejectedPaymentInitStateService;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import org.springframework.transaction.annotation.Transactional;


public abstract class ExecuteBankRejectedPaymentInitStateServiceImpl<E extends PaymentEntity, R extends PaymentResult>
        extends QueryBankRejectedPaymentInitStateServiceImpl<E, R>
        implements ExecuteBankRejectedPaymentInitStateService<E, R> {

    private final RejectedPaymentService<?> rejectedPaymentService;

    public ExecuteBankRejectedPaymentInitStateServiceImpl(PaymentRetrieveRepository<E> paymentRetrieveRepository, PaymentResultMapperResolverProcessor<E, R> paymentMapper, SystemTypeService systemTypeService, RejectedPaymentService<?> rejectedPaymentService, RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor) {
        super(paymentRetrieveRepository, paymentMapper, systemTypeService, rejectedPaymentServiceProcessor);
        this.rejectedPaymentService = rejectedPaymentService;
    }

    @Transactional
    @Override
    public void execute(ExecuteBankRejectedPaymentInitStateCommand command) {
        SystemTypeResult systemTypeResult = getSystemTypeResult();
        PagedResult<R> pagedResult = query(command);
        if (pagedResult.getTotal() == 0) {
            throw new BadRequestException("payment.not.found.for.rejected.bank.file");
        }
        RejectReasonType rejectReasonType = RejectReasonType.getByName(command.getRejectedReasonType());
        for (R result : pagedResult.getList()) {
            RejectedPaymentCreationCommand paymentCreationCommand = RejectedPaymentCreationCommand.builder()
                    .paymentId(result.getId())
                    .systemTypeId(systemTypeResult.id())
                    .rejectReasonTypeCode(rejectReasonType.getCode())
                    .rejectType(RejectType.BANK)
                    .description(command.getDescription())
                    .build();
            rejectedPaymentService.createRejectedPayment(paymentCreationCommand);
        }
    }

}
