package ir.tamin.finance.payment.service.abstraction.impl;

import com.querydsl.core.types.dsl.PathBuilder;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentWithPredicateResult;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.PaymentRetrieveRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.PaymentRetrieveInitStatusService;
import ir.tamin.finance.payment.util.QueryDslFilterConverter;
import ir.tamin.finance.payment.util.QueryDslSortConverter;
import ir.tamin.finance.payment.util.filter.JalaliDateFilterValidator;
import ir.tamin.framework.ws.rest.json.Filter;
import lombok.RequiredArgsConstructor;

import java.util.LinkedList;
import java.util.List;

@RequiredArgsConstructor
public abstract class PaymentRetrieveInitStatusServiceImpl<E extends PaymentEntity, R extends PaymentResult> implements PaymentRetrieveInitStatusService<R> {

    private final SystemTypeService systemTypeService;
    private final PaymentResultMapperResolverProcessor<E, R> mapperResolver;
    private final PaymentRetrieveRepository<E> paymentRetrieveRepository;
    private final PaymentTableResolverProcessor<E> resolverProcessor;

    @Override
    public PagedResult<R> retrieveInitPayments(PagedCommand pagedCommand) {
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());
        if (systemTypeResult.systemType() != getSystemType())
            throw new BadRequestException("system.type.not.valid");
        JalaliDateFilterValidator.ValidateDateRangeInRequireFilter(pagedCommand.filter(), getDateFieldForValidate());
        var tableResolver = resolverProcessor.getPaymentTableResolver(systemTypeResult.systemType());
        List<Filter> filters = getFilters(systemTypeResult.id());

        filters.addAll(pagedCommand.filter().getFilters());

        var pathBuilder = new PathBuilder<>(tableResolver.getEntityType(), tableResolver.table().getMetadata());
        var predicate = QueryDslFilterConverter.toPredicate(filters, pathBuilder);
        var orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(pagedCommand.sort(), pathBuilder, null);
        var pagedEntities = paymentRetrieveRepository.findAllByPredicate(systemTypeResult.systemType(), predicate, orderSpecifiers, pagedCommand.pageRequest());
        var mapper = mapperResolver.getMapper(systemTypeResult.systemType());
        return PagedResult.<R>builder()
                .total(pagedEntities.getTotalElements())
                .list(pagedEntities.getContent().stream().map(mapper::toResult).toList())
                .build();
    }

    @Override
    public CalculatePaymentWithPredicateResult calculatePaymentWithPredicate( PagedCommand pagedCommand) {
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());
        if (systemTypeResult.systemType() != getSystemType())
            throw new BadRequestException("system.type.not.valid");
        JalaliDateFilterValidator.ValidateDateRangeInRequireFilter(pagedCommand.filter(), getDateFieldForValidate());
        var tableResolver = resolverProcessor.getPaymentTableResolver(systemTypeResult.systemType());
        List<Filter> filters = getFilters(systemTypeResult.id());
        filters.addAll(pagedCommand.filter().getFilters());
        var pathBuilder = new PathBuilder<>(tableResolver.getEntityType(), tableResolver.table().getMetadata());
        var predicate = QueryDslFilterConverter.toPredicate(filters, pathBuilder);
        return paymentRetrieveRepository.calculateByPredicate(systemTypeResult.systemType(), predicate);
    }

    private List<Filter> getFilters(Integer systemTypeId) {
        List<Filter> filters = new LinkedList<>();
        Filter systemTypeFilter = new Filter();
        systemTypeFilter.setProperty("referencedPayment.system.id");
        systemTypeFilter.setValue(systemTypeId.toString());
        systemTypeFilter.setOperator(Filter.Operator.EQUAL);
        filters.add(systemTypeFilter);
        Filter lastStatusFilter = new Filter();
        lastStatusFilter.setProperty("lastStatus");
        lastStatusFilter.setValue(PaymentStatus.INIT.name());
        lastStatusFilter.setOperator(Filter.Operator.EQUAL);
        filters.add(lastStatusFilter);
        return filters;
    }

    abstract protected SystemTypeEnum getSystemType();

    abstract protected JalaliDateFilterValidator.DateField getDateFieldForValidate();
}
