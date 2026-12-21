package ir.tamin.finance.payment.service.impl;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilder;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.PaymentGroupSearchParamsPdf;
import ir.tamin.finance.payment.dto.payment.ChequeResult;
import ir.tamin.finance.payment.dto.payment.UpdatePaymentLastStatusCommand;
import ir.tamin.finance.payment.dto.payment.UpdatePaymentStatusCommand;
import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupQueryCommand;
import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupStatusCommand;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupCalculateUpdateCmd;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.entity.ChequeEntity;
import ir.tamin.finance.payment.entity.PaymentGroupEntity;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.ReturnStage;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.ChequeMapper;
import ir.tamin.finance.payment.mapper.PaymentGroupMapper;
import ir.tamin.finance.payment.repository.PaymentGroupNativeRepository;
import ir.tamin.finance.payment.repository.PaymentGroupRepository;
import ir.tamin.finance.payment.service.AggregateAccountSettingService;
import ir.tamin.finance.payment.service.PaymentGroupDetailService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentGroupStatesService;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.PdfService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.finance.payment.util.PersianDateUtils;
import ir.tamin.finance.payment.util.QueryDslFilterConverter;
import ir.tamin.finance.payment.util.QueryDslSortConverter;
import ir.tamin.framework.ws.rest.json.Filter;
import ir.tamin.framework.ws.rest.json.Sort;
import ir.tamin.framework.ws.rest.json.SortWrapper;
import ir.tamin.springframework.security.tokencontext.TokenContext;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.beans.Introspector;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiFunction;

import static ir.tamin.finance.payment.constant.FilterParamsConstants.PAYMENT_GROUP_CHEQUE_DATE;
import static ir.tamin.finance.payment.constant.FilterParamsConstants.PAYMENT_GROUP_FROM_DATE;
import static ir.tamin.finance.payment.constant.FilterParamsConstants.PAYMENT_GROUP_SETTING_ID;
import static ir.tamin.finance.payment.constant.FilterParamsConstants.PAYMENT_GROUP_SYSTEM_TYPE;
import static ir.tamin.finance.payment.constant.FilterParamsConstants.PAYMENT_GROUP_TO_DATE;
import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.SEARCH_PARAM_INVALID_EXCEPTION;
import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.SETTING_PAYMENT_GROUP_TYPE_INVALID_EXCEPTION;
import static ir.tamin.framework.ws.rest.json.Filter.Operator.GREATER_THAN;
import static ir.tamin.framework.ws.rest.json.Filter.Operator.LESS_THAN;

@Service
@RequiredArgsConstructor
public class PaymentGroupServiceImpl implements PaymentGroupService {

    private final PaymentGroupRepository paymentGroupRepository;
    private final PaymentGroupNativeRepository paymentGroupNativeRepository;
    private final PaymentGroupMapper paymentGroupMapper;
    private final PaymentGroupStatesService paymentGroupStatesService;
    private final ChequeMapper chequeMapper;
    private final PaymentGroupDetailService paymentGroupDetailService;
    private final PaymentStatusService paymentStatusService;
    private final PaymentService paymentService;
    private final PdfService pdfService;
    private final SystemTypeService systemTypeService;
    private final AggregateAccountSettingService aggregateAccountSettingService;
    private final TokenContext tokenContext;
    private final MessageResourceHelper messageResourceHelper;
    private static final Set<String> ALLOWED_SORT_PROPERTIES = Set.of("bank.title", "paymentSum", "createdDate", "paymentCount");

    @Transactional
    @Override
    public PaymentGroupResult createPaymentGroup(CreatePaymentGroupQueryCommand createPaymentGroupQueryCommand) {
        PaymentGroupEntity entity = paymentGroupMapper.toEntity(createPaymentGroupQueryCommand);
        entity.setLastStatus(PaymentGroupStatus.INIT);
        entity = paymentGroupRepository.save(entity);
        paymentGroupStatesService.createPaymentGroupState(CreatePaymentGroupStatusCommand.builder()
                .paymentGroupId(entity.getId())
                .status(PaymentGroupStatus.INIT)
                .description(createPaymentGroupQueryCommand.getDescription())
                .build());
        return paymentGroupMapper.toResult(entity);
    }

    @Override
    public Boolean isStatusBeforeChequeIssued(Long paymentGroupId) {
        var paymentGroupResult = getById(paymentGroupId);
        PaymentGroupStatus lastStatus = paymentGroupResult.getLastStatusEnum();
        return PaymentGroupStatus
                .getReturnStage(ReturnStage.BEFORE_CHEQUE_ISSUED)
                .contains(lastStatus);
    }

    @Override
    public PaymentGroupResult getById(Long id) {
        return paymentGroupRepository.findById(id)
                .map(paymentGroupMapper::toResult)
                .orElseThrow(() -> new NotFoundException("payment.group.id.not.found"));
    }

    @Override
    public PagedResult<PaymentGroupResult> search(PagedCommand pagedCommand) {
        PathBuilder<PaymentGroupEntity> paymentGroupPathBuilder = new PathBuilder<>(PaymentGroupEntity.class, "paymentGroupEntity");
        Predicate predicate = QueryDslFilterConverter.toPredicate(pagedCommand.filter(), paymentGroupPathBuilder);
        OrderSpecifier<?>[] orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(pagedCommand.sort(), paymentGroupPathBuilder, null);
        Page<PaymentGroupEntity> pagedEntities = paymentGroupNativeRepository.findAll(predicate, orderSpecifiers, pagedCommand.pageRequest());
        return PagedResult.create(pagedEntities, paymentGroupMapper::toResult);
    }

    @Override
    public String generatePDFBySearchBankBased(PagedCommand pagedCommand) {
        pdfService.checkDateFilters(pagedCommand, PAYMENT_GROUP_FROM_DATE, PAYMENT_GROUP_TO_DATE);
        var systemType = getSystemType(pagedCommand);
        pagedCommand = addBankTitleSort(pagedCommand);
        var paymentGroupResultList = searchPaymentGroups(pagedCommand, paymentGroupNativeRepository::findAll);

        return pdfService.generatePaymentGroupPdfBankBased(paymentGroupResultList, getPdfSearchParams(pagedCommand, systemType, null));
    }

    @Override
    public String generatePDFBySearchMartyrFoundationBased(PagedCommand pagedCommand) {
        pdfService.checkDateFilters(pagedCommand, PAYMENT_GROUP_FROM_DATE, PAYMENT_GROUP_TO_DATE);
        var systemType = getSystemType(pagedCommand);
        var settingPaymentGroupEntity = aggregateAccountSettingService.get(getSettingPaymentGroupIdFromCommand(pagedCommand));
        checkPaymentSourceType(settingPaymentGroupEntity);
        pagedCommand = addBankTitleSort(pagedCommand);
        var paymentGroupResultList = searchPaymentGroups(pagedCommand, paymentGroupNativeRepository::findAll);

        return pdfService.generatePaymentGroupPdfMartyrFoundationBased(paymentGroupResultList,
                getPdfSearchParams(pagedCommand, systemType, settingPaymentGroupEntity.getAccountNumber()));
    }

    private void checkPaymentSourceType(AggregateAccountSettingResult settingPaymentGroupEntity) {
        var paymentSource = settingPaymentGroupEntity.getPaymentSource().code();
        if (!paymentSource.equals(PaymentSourceEnum.MARTYRS_FOUNDATION.name())) {
            throw new BadRequestException(SETTING_PAYMENT_GROUP_TYPE_INVALID_EXCEPTION);
        }
    }

    @Transactional
    @Override
    public long deletePaymentGroup(Long id) {
        var paymentGroupEntity = paymentGroupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("payment.group.not.found"));
        if (!paymentGroupEntity.getLastStatus().equals(PaymentGroupStatus.INIT)) {
            throw new BadRequestException("payment.group.status.not.valid");
        }
        var updatePaymentStatusCommand = new UpdatePaymentStatusCommand(paymentGroupEntity.getId(), PaymentStatus.INIT, messageResourceHelper.getMessage("payment.removed.group.with.id", id, PersianDateUtils.convertToShamsi(LocalDateTime.now())));
        long updatedPaymentStatesToInitCount = paymentStatusService.updatePaymentStatusByPaymentGroup(updatePaymentStatusCommand);
        paymentService.UpdateLastStatusByPaymentGroupId(new UpdatePaymentLastStatusCommand(paymentGroupEntity.getId(), PaymentStatus.INIT));
        long deletedPaymentGroupDetailsCount = paymentGroupDetailService.deletePaymentsDetailByPaymentGroupId(paymentGroupEntity.getId());
//        if (paymentGroupEntity.getPaymentCount() != updatedPaymentStatesToInitCount || paymentGroupEntity.getPaymentCount() != deletedPaymentGroupDetailsCount) {
//            throw new BadRequestException("payment.group.delete.failed");
//        }
        paymentGroupRepository.delete(paymentGroupEntity);
        return deletedPaymentGroupDetailsCount;
    }

    @Override
    public PaymentGroupResult updatePaymentGroupCalculation(Long id, PaymentGroupCalculateUpdateCmd paymentGroupCalculateUpdateCmd) {
        PaymentGroupEntity paymentGroupEntity = paymentGroupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("payment.group.id.not.found"));
        Optional.ofNullable(paymentGroupCalculateUpdateCmd.getCount()).ifPresent(paymentGroupEntity::setPaymentCount);
        Optional.ofNullable(paymentGroupCalculateUpdateCmd.getSumAmount()).ifPresent(paymentGroupEntity::setPaymentSum);
        PaymentGroupEntity savedEntity = paymentGroupRepository.save(paymentGroupEntity);
        return paymentGroupMapper.toResult(savedEntity);
    }

    @Override
    public PaymentGroupResult getPaymentGroupById(Long id) {
        return paymentGroupRepository.findById(id).map(paymentGroupMapper::toResult)
                .orElseThrow(() -> new NotFoundException("payment.group.id.not.found"));
    }

    @Override
    public PaymentGroupResult setChequeToGroup(Long paymentGroupId, ChequeResult chequeResult) {
        var paymentGroupEntity = paymentGroupRepository.
                findById(paymentGroupId)
                .orElseThrow(() -> new NotFoundException("payment.group.not.found"));

        ChequeEntity chequeEntity = chequeMapper.toEntity(chequeResult);
        paymentGroupEntity.setCheque(chequeEntity);
        paymentGroupEntity.setLastStatus(PaymentGroupStatus.CHEQUE_ISSUE);
        paymentGroupRepository.save(paymentGroupEntity);
        return paymentGroupMapper.toResult(paymentGroupEntity);
    }

    @Transactional
    @Override
    public void deleteChequeToGroup(Long paymentGroupId) {
        var paymentGroupEntity = paymentGroupRepository.
                findById(paymentGroupId)
                .orElseThrow(() -> new NotFoundException("payment.group.not.found"));
        if (!paymentGroupEntity.getPaymentMode().equals(PaymentMode.CHEQUE)) {
            throw new BadRequestException("payment.group.payment.mode.is.not.cheque");
        }
        if (paymentGroupEntity.getCheque() == null) {
            throw new BadRequestException("payment.group.cheque.not.found");
        }
        paymentGroupEntity.setLastStatus(PaymentGroupStatus.SYSTEM_VERIFIED);
        paymentGroupStatesService.createPaymentGroupState(new CreatePaymentGroupStatusCommand(paymentGroupId, PaymentGroupStatus.SYSTEM_VERIFIED, messageResourceHelper.getMessage("deleted.cheque.from.payment.group", paymentGroupEntity.getCheque().getChequeNumber(), PersianDateUtils.convertToShamsi(paymentGroupEntity.getCheque().getChequeDate()))));

        paymentGroupEntity.setCheque(null);
    }

    @Override
    @Transactional
    public void updatePaymentGroupStatus(Long paymentGroupId, PaymentGroupStatus paymentGroupStatus, PaymentStatus paymentStatus) {
        paymentService.UpdateLastStatusByPaymentGroupId(new UpdatePaymentLastStatusCommand(paymentGroupId, paymentStatus));
        paymentGroupRepository.updateLastStatusById(paymentGroupStatus, paymentGroupId);
    }

    @Override
    public void updateLastStatus(Long paymentGroupId, PaymentGroupStatus paymentGroupStatus) {
        paymentGroupRepository.updateLastStatusById(
                paymentGroupId,
                paymentGroupStatus.name(),
                tokenContext.getCurrentUser() == null ? null : tokenContext.getCurrentUser().getName(),
                LocalDateTime.now());
    }

    private List<PaymentGroupResult> searchPaymentGroups(PagedCommand pagedCommand,
                                                         BiFunction<Predicate, OrderSpecifier<?>[], List<PaymentGroupEntity>> findFunction) {
        var paymentGroupPathBuilder = new PathBuilder<>(PaymentGroupEntity.class, Introspector.decapitalize(PaymentGroupEntity.class.getSimpleName()));
        var predicate = QueryDslFilterConverter.toPredicate(pagedCommand.filter(), paymentGroupPathBuilder);
        var orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(pagedCommand.sort(), paymentGroupPathBuilder, ALLOWED_SORT_PROPERTIES);
        var paymentGroupEntityList = findFunction.apply(predicate, orderSpecifiers);

        return totPaymentGroupResultList(paymentGroupEntityList);
    }

    private List<PaymentGroupResult> totPaymentGroupResultList(List<PaymentGroupEntity> paymentGroupEntityList) {
        return paymentGroupEntityList.stream()
                .map(paymentGroupMapper::toResult)
                .toList();
    }

    private LocalDate getDate(PagedCommand pagedCommand, String date) {
        return pagedCommand.filter().getFilters().stream()
                .filter(filter -> date.equals(filter.getProperty()))
                .findFirst()
                .map(Filter::getValue)
                .map(LocalDate::parse)
                .orElseThrow(() -> new BadRequestException(SEARCH_PARAM_INVALID_EXCEPTION, date));
    }

    private SystemTypeEnum getSystemType(PagedCommand pagedCommand) {
        return systemTypeService.getSystemTypeFromPage(pagedCommand, PAYMENT_GROUP_SYSTEM_TYPE)
                .orElseThrow(() -> new BadRequestException(SEARCH_PARAM_INVALID_EXCEPTION, PAYMENT_GROUP_SYSTEM_TYPE));
    }

    private LocalDate getChequeDate(PagedCommand pagedCommand, Filter.Operator operator) {
        return pagedCommand.filter().getFilters().stream()
                .filter(filter -> filter.getProperty().equals(PAYMENT_GROUP_CHEQUE_DATE))
                .filter(filter -> operator.equals(filter.getOperator()))
                .findFirst()
                .map(Filter::getValue)
                .map(LocalDate::parse)
                .orElse(null);
    }

    public Long getSettingPaymentGroupIdFromCommand(PagedCommand pagedCommand) {
        Optional<Long> settingPaymentGroupId = Optional.empty();
        if (Objects.nonNull(pagedCommand.filter())) {
            settingPaymentGroupId = pagedCommand.filter().getFilters().stream()
                    .filter(filter -> filter.getProperty().equals(PAYMENT_GROUP_SETTING_ID))
                    .map(Filter::getValue)
                    .map(Long::valueOf)
                    .findFirst();
        }
        return settingPaymentGroupId.orElseThrow(() ->
                new BadRequestException(SEARCH_PARAM_INVALID_EXCEPTION, PAYMENT_GROUP_SETTING_ID));
    }

    private PagedCommand addBankTitleSort(PagedCommand pagedCommand) {
        var sortWrapper = Optional.ofNullable(pagedCommand.sort()).orElseGet(SortWrapper::new);
        var sort = new Sort();
        sort.setDirection(Sort.Direction.ASC);
        sort.setProperty("bank.title");
        sortWrapper.getSortSet().add(sort);

        return new PagedCommand(pagedCommand.filter(), sortWrapper, pagedCommand.pageRequest());
    }

    private PaymentGroupSearchParamsPdf getPdfSearchParams(PagedCommand pagedCommand, SystemTypeEnum systemType, String accountNumber) {
        var pdfSearchParams = new PaymentGroupSearchParamsPdf();
        pdfSearchParams.setFromDate(getDate(pagedCommand, PAYMENT_GROUP_FROM_DATE));
        pdfSearchParams.setToDate(getDate(pagedCommand, PAYMENT_GROUP_TO_DATE));
        pdfSearchParams.setChequeFromDate(getChequeDate(pagedCommand, GREATER_THAN));
        pdfSearchParams.setChequeToDate(getChequeDate(pagedCommand, LESS_THAN));
        pdfSearchParams.setAccountNumber(accountNumber);
        pdfSearchParams.setSystemType(systemType);
        return pdfSearchParams;
    }

}
