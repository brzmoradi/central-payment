package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.AccountNationalCodePair;
import ir.tamin.finance.payment.dto.bank.BankRejectedPensionPaymentDTO;
import ir.tamin.finance.payment.dto.bank.QueryBankRejectedPaymentInitStateCommand;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.PaymentRetrieveRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.QueryBankRejectedPaymentInitStateService;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import ir.tamin.finance.payment.util.Base64Utils;
import ir.tamin.finance.payment.util.ExcelReader;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.util.CollectionUtils;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RequiredArgsConstructor
@Slf4j
public abstract class QueryBankRejectedPaymentInitStateServiceImpl<E extends PaymentEntity, R extends PaymentResult>
        implements QueryBankRejectedPaymentInitStateService<R> {

    private final PaymentRetrieveRepository<E> paymentRetrieveRepository;
    private final PaymentResultMapperResolverProcessor<E, R> paymentMapper;
    private final SystemTypeService systemTypeService;
    private final RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor;

    @Override
    public PagedResult<R> query(QueryBankRejectedPaymentInitStateCommand command) {
        SystemTypeResult systemTypeResult = getSystemTypeResult();

        if (!systemTypeResult.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }

        Page<E> pagedEntities = queryPaged(systemTypeResult, command);

        checkExistRejectedPaymentsInPending(pagedEntities.getContent().stream().map(PaymentEntity::getId).toList());

        var mapper = paymentMapper.getMapper(getSystemType());
        return PagedResult.<R>builder()
                .total(pagedEntities.getTotalElements())
                .list(pagedEntities.getContent().stream().map(mapper::toResult).toList())
                .build();
    }

    private Page<E> queryPaged(SystemTypeResult systemType, QueryBankRejectedPaymentInitStateCommand command) {
        List<AccountNationalCodePair> accountNationalCodePairs = null;
        byte[] decode = Base64Utils.decode(command.getFileContent());
        try (InputStream inputStream = new ByteArrayInputStream(decode)) {
            accountNationalCodePairs = ExcelReader.ReadRejectedAccountNationalCodePairs(inputStream);
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            throw new BadRequestException("file.not.processed");
        }

        validatePair(accountNationalCodePairs);

        var dto = BankRejectedPensionPaymentDTO
                .builder()
                .effectivePersianDate(command.getEffectivePersianDate())
                .periodPersianMonthDate(command.getPeriodPersianMonthDate())
                .subSystemTypeId(command.getSubSystemTypeId())
                .accountNationalCodePairs(accountNationalCodePairs)
                .build();

        return paymentRetrieveRepository
                .findAllByPredicate(systemType.systemType(), systemType.id(), PaymentStatus.INIT, dto);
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

    public SystemTypeResult getSystemTypeResult() {
        return systemTypeService.getSystemTypeByType(getSystemType());
    }


    void checkExistRejectedPaymentsInPending(List<Long> paymentIds) {
        var rejectedPaymentService = rejectedPaymentServiceProcessor.getService(getSystemType());
        if (rejectedPaymentService.hasPendingRejectedPayment(paymentIds)) {
            throw new BadRequestException("payment.ids.has.pending.rejected.payment");
        }

    }


    abstract protected SystemTypeEnum getSystemType();
}
