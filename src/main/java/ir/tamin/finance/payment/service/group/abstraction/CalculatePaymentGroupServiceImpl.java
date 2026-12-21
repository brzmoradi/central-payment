package ir.tamin.finance.payment.service.group.abstraction;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.dto.createlist.CreatePaymentListResult;
import ir.tamin.finance.payment.dto.createlist.PaymentGroupCreateCommand;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByAlphabetResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByBankResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentBySubTypeResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationByPeopleResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationWithAlphabetResult;
import ir.tamin.finance.payment.dto.payment.calculate.CalculatePaymentGroupDTO;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.PaymentGroupCreateResultMapper;
import ir.tamin.finance.payment.repository.payment.group.CalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.AggregateAccountSettingService;
import ir.tamin.finance.payment.service.AlphabetService;
import ir.tamin.finance.payment.service.BankService;
import ir.tamin.finance.payment.service.SubSystemTypeService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.TemporaryBranchService;
import ir.tamin.finance.payment.service.abstraction.AggregateAccountSettingAbstractGetService;
import ir.tamin.finance.payment.service.predicate.PaymentGroupCreatePredicateProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;


@RequiredArgsConstructor
public abstract class CalculatePaymentGroupServiceImpl<C extends PaymentGroupCreateCommand>
        implements CalculatePaymentGroupService<C> {

    private final CalculatePaymentGroupRepository calculatePaymentGroupRepository;
    private final BankService bankService;
    private final SubSystemTypeService subSystemTypeService;
    private final AlphabetService alphabetService;
    private final PaymentGroupCreatePredicateProcessor<C> predicateProcessor;
    private final TemporaryBranchService temporaryBranchService;
    private final PaymentGroupCreateResultMapper paymentGroupCreateResultMapper;
    private final SystemTypeService systemTypeService;
    private final AggregateAccountSettingAbstractGetService aggregateAccountSettingService;


    @Override
    @Transactional
    public CreatePaymentListResult calculate(C command, Integer systemTypeId) {
        var systemType = getSystemType(systemTypeId);
        var predicate = initBranchesAndGetPredicate(command, systemType);
        var calculatedResult = calculatePaymentGroupRepository.calculate(predicate, systemType.systemType(), !CollectionUtils.isEmpty(command.getBranchIds()));
        return paymentGroupCreateResultMapper.toResult(calculatedResult);
    }

    @Override
    @Transactional
    public List<CalculatePaymentByBankResult> calculateByBanks(C command, Integer systemTypeId) {
        var results = new LinkedList<CalculatePaymentByBankResult>();
        SystemTypeResult systemType = getSystemType(systemTypeId);
        var predicate = initBranchesAndGetPredicate(command, systemType);
        if (command.getAggregateAccountSettingId() == null) {

            if (CollectionUtils.isEmpty(command.getBankIds()))
                throw new BadRequestException("bank.list.is.empty");

            var bankResults = bankService.getByIds(command.getBankIds());

            var collectedMap = calculatePaymentGroupRepository.calculateByBank(predicate, systemType.systemType(), !CollectionUtils.isEmpty(command.getBranchIds()))
                    .stream()
                    .collect(Collectors.toMap(CalculatePaymentGroupDTO::key, Function.identity()));

            bankResults
                    .forEach(bankResult -> {
                        results.add(new CalculatePaymentByBankResult(paymentGroupCreateResultMapper.toResult(collectedMap.getOrDefault(bankResult.id(), new CalculatePaymentGroupDTO(0, 0L, 0L))), bankResult));
                    });

            return results;
        } else {
            AggregateAccountSettingResult settingPaymentGroupResult = aggregateAccountSettingService.get(command.getAggregateAccountSettingId());
            BankResult resultBank = settingPaymentGroupResult.getBank();
            var collectedMap = calculatePaymentGroupRepository.calculateByBank(predicate, systemType.systemType(), !CollectionUtils.isEmpty(command.getBranchIds()))
                    .stream()
                    .collect(Collectors.toMap(CalculatePaymentGroupDTO::key, Function.identity()));
            CalculatePaymentGroupDTO calculatePaymentGroupDTO = collectedMap.values().stream().findFirst().orElse(null);
            return List.of(new CalculatePaymentByBankResult(
                    new CreatePaymentListResult(calculatePaymentGroupDTO == null ? 0 : calculatePaymentGroupDTO.count(),
                            calculatePaymentGroupDTO == null ? 0 : calculatePaymentGroupDTO.sumAmount()
                    ), resultBank));
        }
    }

    @Override
    @Transactional
    public List<CalculatePaymentBySubTypeResult> calculateBySubTypes(C command, Integer systemTypeId) {
        var results = new LinkedList<CalculatePaymentBySubTypeResult>();
        var systemType = getSystemType(systemTypeId);
        var subSystemTypes = subSystemTypeService.getByIds(command.getSubSystemIds());
        var predicate = initBranchesAndGetPredicate(command, systemType);
        var collectedMap = calculatePaymentGroupRepository.calculateBySubSystemType(predicate, systemType.systemType(), !CollectionUtils.isEmpty(command.getBranchIds()))
                .stream()
                .collect(Collectors.toMap(CalculatePaymentGroupDTO::key, Function.identity()));

        subSystemTypes
                .forEach(subSystemTypeResult -> {
                    results.add(new CalculatePaymentBySubTypeResult(paymentGroupCreateResultMapper.toResult(collectedMap.getOrDefault(subSystemTypeResult.id()
                            , new CalculatePaymentGroupDTO(0, 0L, 0L))), subSystemTypeResult));
                });

        return results;
    }

    @Override
    @Transactional
    public List<CalculatePaymentByAlphabetResult> calculateByAlphabets(C command, Integer systemTypeId) {
        var results = new LinkedList<CalculatePaymentByAlphabetResult>();
        var systemType = getSystemType(systemTypeId);
        var alphabetCodes = alphabetService.getByAlphabetCodes(command.getAlphabetCodes());
        var predicate = initBranchesAndGetPredicate(command, systemType);
        var collectedMap = calculatePaymentGroupRepository.calculateByAlphabet(predicate, systemType.systemType(), !CollectionUtils.isEmpty(command.getBranchIds()))
                .stream()
                .collect(Collectors.toMap(CalculatePaymentGroupDTO::key, Function.identity()));

        alphabetCodes.forEach(alphabetResult -> {
            results.add(new CalculatePaymentByAlphabetResult(paymentGroupCreateResultMapper.toResult(collectedMap.getOrDefault(alphabetResult.alphabetCode(), new CalculatePaymentGroupDTO(0, 0L, 0L))), alphabetResult));
        });
        return results;
    }

    @Override
    @Transactional
    public List<PaymentCalculationResult> calculateByBankAndProvince(C command) {
        var systemType = systemTypeService.getSystemTypeByType(getSystemType());
        var predicate = initBranchesAndGetPredicate(command, systemType);
        return calculatePaymentGroupRepository.getPaymentsByBankAndProvince(predicate, systemType.systemType(), !CollectionUtils.isEmpty(command.getBranchIds()));
    }

    @Override
    @Transactional
    public List<PaymentCalculationResult> calculateByBankAndBranch(C command) {
        var systemType = systemTypeService.getSystemTypeByType(getSystemType());
        var predicate = initBranchesAndGetPredicate(command, systemType);
        return calculatePaymentGroupRepository.getPaymentsByBankAndBranch(predicate, systemType.systemType(), !CollectionUtils.isEmpty(command.getBranchIds()));
    }

    @Override
    @Transactional
    public List<PaymentCalculationWithAlphabetResult> calculateByBankAndBranchAndAlphabet(C command) {
        var systemType = systemTypeService.getSystemTypeByType(getSystemType());
        var alphabetCodes = alphabetService.getByAlphabetCodes(command.getAlphabetCodes());
        var predicate = initBranchesAndGetPredicate(command, systemType);
        return calculatePaymentGroupRepository.getPaymentsByBankAndBranchAndAlphabet(predicate, systemType.systemType(), alphabetCodes, !CollectionUtils.isEmpty(command.getBranchIds()));
    }

    @Override
    @Transactional
    public List<PaymentCalculationWithAlphabetResult> calculateByBankAndProvinceAndAlphabet(C command) {
        var systemType = systemTypeService.getSystemTypeByType(getSystemType());
        var alphabetCodes = alphabetService.getByAlphabetCodes(command.getAlphabetCodes());
        var predicate = initBranchesAndGetPredicate(command, systemType);
        return calculatePaymentGroupRepository.getPaymentsByBankAndProvinceAndAlphabet(predicate, systemType.systemType(), alphabetCodes, !CollectionUtils.isEmpty(command.getBranchIds()));

    }

    @Override
    @Transactional
    public List<PaymentCalculationByPeopleResult> calculateByPeople(C command) {
        var systemType = systemTypeService.getSystemTypeByType(getSystemType());
        var predicate = initBranchesAndGetPredicate(command, systemType);
        return calculatePaymentGroupRepository.getPaymentsByPeople(predicate, systemType.systemType(), !CollectionUtils.isEmpty(command.getBranchIds()));
    }

    protected BooleanExpression initBranchesAndGetPredicate(C command, SystemTypeResult systemType) {
        var resolver =
                predicateProcessor.getResolver(systemType.systemType(), getCommandClass());
        BooleanExpression predicate = resolver.toPredicate(command, systemType.id());
        if (!CollectionUtils.isEmpty(command.getBranchIds())) {
            temporaryBranchService.initiate(command.getBranchIds());
        }
        return predicate;
    }

    protected abstract Class<C> getCommandClass();

    protected SystemTypeResult getSystemType(Integer id) {
        SystemTypeResult systemType = systemTypeService.getSystemTypeById(id);
        if (!systemType.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }
        return systemType;
    }


    protected void initiate(C command) {
    }

    protected void validate(C command) {
        if (Objects.nonNull(command.getAggregateAccountSettingId()) && !CollectionUtils.isEmpty(command.getBankIds())) {
            throw new BadRequestException("aggregate.account.setting.id.and.bank.ids.are.not.allowed.to.be.set.together");
        }
    }
}
