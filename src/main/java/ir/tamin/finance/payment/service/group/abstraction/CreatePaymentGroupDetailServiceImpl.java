package ir.tamin.finance.payment.service.group.abstraction;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.annotation.Lock;
import ir.tamin.finance.payment.annotation.LogActivity;
import ir.tamin.finance.payment.dto.createlist.PaymentGroupCreateCommand;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByBankResult;
import ir.tamin.finance.payment.dto.payment.UpdatePaymentLastStatusCommand;
import ir.tamin.finance.payment.dto.payment.UpdatePaymentStatusCommand;
import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupQueryCommand;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.repository.payment.group.CreatePaymentGroupDetailRepository;
import ir.tamin.finance.payment.service.AggregateAccountSettingService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.group.CalculatePaymentGroupServiceProcessor;
import ir.tamin.finance.payment.service.predicate.PaymentGroupCreatePredicateProcessor;
import ir.tamin.finance.payment.service.predicate.resolver.PaymentGroupCreatePredicateResolver;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.finance.payment.util.PersianDateUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
public abstract class CreatePaymentGroupDetailServiceImpl<E extends PaymentEntity, C extends PaymentGroupCreateCommand>
        implements CreatePaymentGroupDetailService<C> {

    private final SystemTypeService systemTypeService;
    private final CreatePaymentGroupDetailRepository<E> repository;
    private final PaymentGroupCreatePredicateProcessor<C> predicateProcessor;
    private final CalculatePaymentGroupServiceProcessor<C> calculatePaymentProcessor;
    private final PaymentGroupService paymentGroupService;
    private final AggregateAccountSettingService aggregateAccountSettingService;
    private final PaymentStatusService paymentStatusService;
    private final PaymentService paymentService;
    private final MessageResourceHelper messageResourceHelper;

    @LogActivity
    @Lock
    @Transactional
    @Override
    public void createList(C command, Integer systemId) {
        SystemTypeResult systemTypeResult = checkAndGetSystemType(systemId);
        initiate(command);
        validate(command);
        List<CalculatePaymentByBankResult> calculateByBanks = calculatePaymentProcessor.getResolver(systemTypeResult.systemType()).calculateByBanks(command, systemTypeResult.id());
        PaymentGroupCreatePredicateResolver<C> resolver = predicateProcessor.getResolver(systemTypeResult.systemType(), getCommandClass());
        validateCreatePaymentGroup(calculateByBanks);
        BooleanExpression predicate = resolver.toPredicate(command, systemTypeResult.id());
        AggregateAccountSettingResult settingPaymentGroupResult = null;
        if (command.getAggregateAccountSettingId() != null) {
            settingPaymentGroupResult = aggregateAccountSettingService.get(command.getAggregateAccountSettingId());
        }

        for (CalculatePaymentByBankResult calculateByBank : calculateByBanks) {
            if (ignoreIfZero(calculateByBank)) {
                continue;
            }
            createListPerBank(command, systemTypeResult, predicate, calculateByBank, settingPaymentGroupResult, !CollectionUtils.isEmpty(command.getBranchIds()));
        }
    }

    private long createListPerBank(C command, SystemTypeResult systemTypeResult, BooleanExpression predicate, CalculatePaymentByBankResult bankResult, AggregateAccountSettingResult settingPaymentGroupResult, boolean branchSelected) {
        PaymentGroupResult paymentGroup = createPaymentGroup(bankResult, systemTypeResult.id(), command, settingPaymentGroupResult);
        long rowAffects = repository.createList(systemTypeResult.systemType(), bankResult.bank().id(), predicate, paymentGroup.getId(), settingPaymentGroupResult == null ? null : settingPaymentGroupResult.getAccountNumber(), branchSelected);
        updateStateAndStatus(paymentGroup.getId(), PaymentStatus.GROUPED, messageResourceHelper.getMessage("payment.group.created.by.bank", rowAffects, bankResult.bank().code()));
        return rowAffects;
    }

    private SystemTypeResult checkAndGetSystemType(Integer systemTypeId) {
        SystemTypeResult systemType = systemTypeService.getSystemTypeById(systemTypeId);
        if (!systemType.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.allowed.for.this.type");
        }
        return systemType;
    }

    private PaymentGroupResult createPaymentGroup(CalculatePaymentByBankResult bankResult, Integer systemId, PaymentGroupCreateCommand command, AggregateAccountSettingResult aggregateAccountSettingResult) {

        Long aggregateAccountSetting = null;
        AggregateType aggregateType = null;
        if (aggregateAccountSettingResult != null) {
            aggregateAccountSetting = aggregateAccountSettingResult.getId();
            aggregateType = command.getAggregateType() != null ? command.getAggregateType() : aggregateAccountSettingResult.getAggregateTypeEnum();
        }

        return paymentGroupService.createPaymentGroup(CreatePaymentGroupQueryCommand.builder()
                .bankId(bankResult.bank().id())
                .description(command.getDescription())
                .systemId(systemId)
                .title(command.getTitle())
                .fromDate(PersianDateUtils.convertFromShamsi(command.getFromPersianDate()))
                .toDate(PersianDateUtils.convertFromShamsi(command.getToPersianDate()))
                .paymentCount(bankResult.calculatedPayment().count())
                .paymentSum(bankResult.calculatedPayment().sumAmount())
                .paymentMode(command.getPaymentMode())
                .paymentSource(command.getPaymentSource())
                .aggregateAccountSettingId(aggregateAccountSetting)
                .paymentAggregationType(aggregateType)
                .build());
    }

    private void validateCreatePaymentGroup(List<CalculatePaymentByBankResult> results) {
        if (CollectionUtils.isEmpty(results) || results.stream().allMatch(this::ignoreIfZero)) {
            throw new BadRequestException("not.found.any.bank.list.to.create");
        }
    }

    private boolean ignoreIfZero(CalculatePaymentByBankResult bankResult) {
        return bankResult.calculatedPayment().count() == 0;
    }


    protected void initiate(C command) {
    }

    protected void validate(C command) {
        if (Objects.nonNull(command.getAggregateAccountSettingId()) && !CollectionUtils.isEmpty(command.getBankIds())) {
            throw new BadRequestException("aggregate.account.setting.id.and.bank.ids.are.not.allowed.to.be.set.together");
        }
    }

    protected abstract Class<C> getCommandClass();


    private void updateStateAndStatus(Long paymentGroupId, PaymentStatus status, String description) {
        paymentStatusService.updatePaymentStatusByPaymentGroup(new UpdatePaymentStatusCommand(paymentGroupId, status, description));
        paymentService.UpdateLastStatusByPaymentGroupId(new UpdatePaymentLastStatusCommand(paymentGroupId, status));
    }
}
