package ir.tamin.finance.payment.service.group.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.AccountNationalCodePair;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCreationCommand;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.group.ListCalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import ir.tamin.finance.payment.util.ExcelReader;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.io.InputStream;
import java.util.List;

@RequiredArgsConstructor
public abstract class BankRejectedPaymentFileProcessorServiceImpl<E extends PaymentEntity, R extends PaymentResult>
        implements BankRejectedPaymentFileProcessorService<E, R> {

    private final PaymentResultMapperResolverProcessor<E, R> mapperResolverProcessor;
    private final ListCalculatePaymentGroupRepository<E> repository;
    private final PaymentGroupService paymentGroupService;
    private final RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor;

    @Override
    public PagedResult<R> getListByRejectedExelFile(Long paymentGroupId, InputStream inputStream) {
        List<AccountNationalCodePair> accountNationalCodePairs = ExcelReader.ReadRejectedAccountNationalCodePairs(inputStream);
        validatePair(accountNationalCodePairs);
        var paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);
        if (!paymentGroupResult.getSystem().systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }
        Page<E> result = repository.getPaymentsByAccountNumberAndNationalCodePairAndPaymentStatusNotIn(paymentGroupResult.getSystem().systemType(), paymentGroupId, accountNationalCodePairs, PaymentStatus.fromCategory(PaymentStatus.Category.FAILED));

        if (result.getTotalElements() != accountNationalCodePairs.size()) {
            throw new BadRequestException("not.possible.some.payments.to.reject", accountNationalCodePairs.size(), result.getTotalElements());
        }

        var mapper = mapperResolverProcessor.getMapper(paymentGroupResult.getSystem().systemType());
        return PagedResult.<R>builder()
                .list(result.getContent().stream().map(mapper::toResult).toList())
                .total(result.getTotalElements())
                .build();
    }

    @Transactional
    public void commitBankRejectedFile(Long paymentGroupId, RejectReasonType rejectReasonType, InputStream inputStream) {

        if (rejectReasonType == null) {
            throw new BadRequestException("rejected.reason.type.not.null");
        }

        var paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);
        if (rejectReasonType == null) {
            throw new BadRequestException("rejected.reason.type.not.null");
        }

        PagedResult<R> paymentsPagedResults = getListByRejectedExelFile(paymentGroupId, inputStream);
        if (paymentsPagedResults.getTotal() == 0) {
            throw new BadRequestException("not.found.any.payment.for.reject");
        }
        var rejectedPaymentService = rejectedPaymentServiceProcessor.getService(paymentGroupResult.getSystem().systemType());
        for (R paymentResult : paymentsPagedResults.getList()) {
            var paymentCreationCommand = RejectedPaymentCreationCommand.builder()
                    .paymentId(paymentResult.getId())
                    .paymentGroupId(paymentGroupResult.getId())
                    .rejectType(RejectType.BANK)
                    .paymentGroupId(paymentGroupResult.getId())
                    .systemTypeId(paymentResult.getSystem().id())
                    .rejectReasonTypeCode(rejectReasonType.getCode())
                    .build();
            rejectedPaymentService.createRejectedPayment(paymentCreationCommand);
        }
    }


    private void validatePair(List<AccountNationalCodePair> pairs) {
        if (CollectionUtils.isEmpty(pairs)) {
            throw new BadRequestException("payment.rejected.pairs.not.be.empty");
        }
        for (AccountNationalCodePair p : pairs) {
            if (p.accountNumber() == null || p.accountNumber().isEmpty()) {
                throw new BadRequestException("payment.rejected.pairs.account.number.not.be.empty");
            }
            if (p.nationalCode() == null || p.nationalCode().isEmpty()) {
                throw new BadRequestException("payment.rejected.pairs.national.code.not.be.empty");
            }
        }
    }

    protected abstract SystemTypeEnum getSystemType();
}
