package ir.tamin.finance.payment.service.impl;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.PaymentSearchParamsPdf;
import ir.tamin.finance.payment.dto.payment.PaymentBranchResult;
import ir.tamin.finance.payment.dto.payment.PaymentPdfReportResult;
import ir.tamin.finance.payment.dto.payment.PaymentProvinceResult;
import ir.tamin.finance.payment.dto.payment.PaymentRejectCommand;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.payment.UpdatePaymentLastStatusCommand;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.PaymentMapper;
import ir.tamin.finance.payment.repository.PaymentNativeRepository;
import ir.tamin.finance.payment.repository.PaymentRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import ir.tamin.finance.payment.repository.payment.report.PaymentRepositoryStrategy;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.finance.payment.service.PdfService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.util.QueryDslFilterConverter;
import ir.tamin.finance.payment.util.QueryDslSortConverter;
import ir.tamin.framework.ws.rest.json.Filter;
import ir.tamin.springframework.security.tokencontext.TokenContext;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static ir.tamin.finance.payment.constant.FilterParamsConstants.PAYMENT_EFFECTIVE_DATE;
import static ir.tamin.finance.payment.constant.FilterParamsConstants.PAYMENT_SYSTEM_TYPE;
import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.SEARCH_PARAM_INVALID_EXCEPTION;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl<E extends PaymentEntity> implements PaymentService {
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    private final PaymentNativeRepository paymentNativeRepository;
    private final TokenContext tokenContext;
    private final PaymentRepositoryStrategy<E> paymentRepositoryStrategy;
    private final SystemTypeService systemTypeService;
    private final PdfService pdfService;
    private final PaymentTableResolverProcessor<E> resolverProcessor;
    private final static Set<String> ALLOWED_SORT_PROPERTIES = Set.of("amount", "lastStatus", "effectivePersianDate");

    @Transactional(propagation = Propagation.MANDATORY, isolation = Isolation.READ_UNCOMMITTED)
    @Override
    public long UpdateLastStatusByPaymentGroupId(UpdatePaymentLastStatusCommand updatePaymentLastStatusCommand) {
        return paymentRepository.updateLastStatusNative(
                updatePaymentLastStatusCommand.paymentStatus().toString(),
                updatePaymentLastStatusCommand.paymentGroupId(),
                tokenContext.getCurrentUser().getName());
    }

    @Override
    public PaymentResult getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .map(paymentMapper::toResult)
                .orElseThrow(() -> new NotFoundException("payment.id.not.found"));
    }

    @Transactional
    @Override
    public PaymentResult lastStatusUpdate(Long id, PaymentStatus status) {
        PaymentEntity paymentEntity = paymentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("payment.id.not.found"));
        paymentEntity.setLastStatus(status);
        return paymentMapper.toResult(paymentEntity);
    }

    @Override
    public long lastStatusUpdate(JPAQuery<Long> selectedPaymentIds, PaymentStatus paymentStatus) {
        String currentUser = tokenContext.getCurrentUser().getName();
        return paymentNativeRepository.updatePaymentLastStatus(selectedPaymentIds, paymentStatus, currentUser);
    }

    @Override
    public PagedResult<PaymentResult> getPaymentsByGroupId(Long groupId, PagedCommand pagedCommand) {
        PathBuilder<PaymentEntity> paymentPathBuilder = new PathBuilder<>(PaymentEntity.class, "paymentEntity");
        Predicate predicate = QueryDslFilterConverter.toPredicate(pagedCommand.filter(), paymentPathBuilder);
        OrderSpecifier<?>[] orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(pagedCommand.sort(), paymentPathBuilder, ALLOWED_SORT_PROPERTIES);
        Page<PaymentEntity> paymentsEntities = paymentNativeRepository.findPaymentsByGroupIdAndNationality(groupId, predicate, orderSpecifiers, pagedCommand.pageRequest());
        return PagedResult.<PaymentResult>builder()
                .list(paymentsEntities.stream().map(paymentMapper::toResult)
                        .toList())
                .total(paymentsEntities.getTotalElements())
                .build();
    }

    @Override
    public PagedResult<PaymentProvinceResult> searchProvincesPayments(PagedCommand pagedCommand) {
        var systemTypeOpt = systemTypeService.getSystemTypeFromPage(pagedCommand, PAYMENT_SYSTEM_TYPE);
        var provincePaymentsRepository = paymentRepositoryStrategy.getProvincesPaymentsRepository(systemTypeOpt);
        var tableResolver = resolverProcessor.getPaymentTableResolver(systemTypeOpt);
        var paymentPathBuilder = new PathBuilder<>(tableResolver.getEntityType(), tableResolver.table().getMetadata());
        var predicate = QueryDslFilterConverter.toPredicate(pagedCommand.filter(), paymentPathBuilder);
        var orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(pagedCommand.sort(), paymentPathBuilder, ALLOWED_SORT_PROPERTIES);
        var provincesPaymentsPage = provincePaymentsRepository.searchProvincesPayments(predicate, orderSpecifiers, pagedCommand.pageRequest());

        return PagedResult.create(provincesPaymentsPage);
    }

    @Override
    public String generatePDFBySearchProvincesPayments(PagedCommand pagedCommand) {
        pdfService.checkDateFilters(pagedCommand, PAYMENT_EFFECTIVE_DATE, PAYMENT_EFFECTIVE_DATE);
        var systemType = getSystemType(pagedCommand);
        var provincesPayments = getProvincesPayments(pagedCommand, systemType);
        return pdfService.generateProvincesPaymentsPdf(provincesPayments, getPaymentSearchParams(pagedCommand));
    }

    @Override
    public String generatePDFBySearchBranchesPayments(PagedCommand pagedCommand) {
        pdfService.checkDateFilters(pagedCommand, PAYMENT_EFFECTIVE_DATE, PAYMENT_EFFECTIVE_DATE);
        var systemType = getSystemType(pagedCommand);
        var branchesPayments = getBranchesPayments(pagedCommand, systemType);
        return pdfService.generateBranchesPaymentsPdf(branchesPayments, getPaymentSearchParams(pagedCommand));
    }

    @Override
    public PagedResult<PaymentBranchResult> searchBranchesPayments(PagedCommand pagedCommand) {
        var systemType = systemTypeService.getSystemTypeFromPage(pagedCommand, PAYMENT_SYSTEM_TYPE);
        var branchesPaymentsRepository = paymentRepositoryStrategy.getBranchesPaymentsRepository(systemType);
        var tableResolver = resolverProcessor.getPaymentTableResolver(systemType);
        var paymentPathBuilder = new PathBuilder<>(tableResolver.getEntityType(), tableResolver.table().getMetadata());
        var predicate = QueryDslFilterConverter.toPredicate(pagedCommand.filter(), paymentPathBuilder);
        var orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(pagedCommand.sort(), paymentPathBuilder, ALLOWED_SORT_PROPERTIES);
        var paymentBranchResult = branchesPaymentsRepository.searchBranchesPayments(predicate, orderSpecifiers, pagedCommand.pageRequest());

        return PagedResult.create(paymentBranchResult);
    }


    private String getPaymentRejectReason(PaymentRejectCommand cmd, PaymentEntity payment) {
        return cmd.getRejectInfos().stream()
                .filter(rejectInfo -> rejectInfo.getReferenceId().equals(payment.getReferenceId()))
                .map(PaymentRejectCommand.PaymentRejectInfo::getReason)
                .findFirst()
                .orElse(null);
    }

    private List<PaymentPdfReportResult> getProvincesPayments(PagedCommand pagedCommand, SystemTypeEnum systemType) {
        var provincePaymentsRepository = paymentRepositoryStrategy.getProvincesPaymentsRepository(Optional.of(systemType));
        var tableResolver = resolverProcessor.getPaymentTableResolver(systemType);
        var paymentPathBuilder = new PathBuilder<>(tableResolver.getEntityType(), tableResolver.table().getMetadata());
        var predicate = QueryDslFilterConverter.toPredicate(pagedCommand.filter(), paymentPathBuilder);
        var orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(pagedCommand.sort(), paymentPathBuilder, ALLOWED_SORT_PROPERTIES);
        return provincePaymentsRepository.searchProvincesPayments(predicate, orderSpecifiers);
    }

    private List<PaymentPdfReportResult> getBranchesPayments(PagedCommand pagedCommand, SystemTypeEnum systemType) {
        var branchesPaymentsRepository = paymentRepositoryStrategy.getBranchesPaymentsRepository(Optional.of(systemType));
        var tableResolver = resolverProcessor.getPaymentTableResolver(systemType);
        var paymentPathBuilder = new PathBuilder<>(tableResolver.getEntityType(), tableResolver.table().getMetadata());
        var predicate = QueryDslFilterConverter.toPredicate(pagedCommand.filter(), paymentPathBuilder);
        var orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(pagedCommand.sort(), paymentPathBuilder, ALLOWED_SORT_PROPERTIES);
        return branchesPaymentsRepository.searchBranchesPayments(predicate, orderSpecifiers);
    }

    private SystemTypeEnum getSystemType(PagedCommand pagedCommand) {
        return systemTypeService.getSystemTypeFromPage(pagedCommand, PAYMENT_SYSTEM_TYPE)
                .orElseThrow(() -> new BadRequestException(SEARCH_PARAM_INVALID_EXCEPTION, PAYMENT_SYSTEM_TYPE));
    }

    private PaymentSearchParamsPdf getPaymentSearchParams(PagedCommand pagedCommand) {
        var pdfSearchParams = new PaymentSearchParamsPdf();
        pdfSearchParams.setFromDate(getDate(pagedCommand, Filter.Operator.GREATER_THAN_OR_EQUAL));
        pdfSearchParams.setToDate(getDate(pagedCommand, Filter.Operator.LESS_THAN_OR_EQUAL));
        return pdfSearchParams;
    }

    private Long getDate(PagedCommand pagedCommand, Filter.Operator operator) {
        return pagedCommand.filter().getFilters().stream()
                .filter(filter -> PAYMENT_EFFECTIVE_DATE.equals(filter.getProperty()) && filter.getOperator().equals(operator))
                .findFirst()
                .map(Filter::getValue)
                .map(Long::valueOf)
                .orElseThrow(() -> new BadRequestException(SEARCH_PARAM_INVALID_EXCEPTION, PAYMENT_EFFECTIVE_DATE));
    }

}
