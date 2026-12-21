package ir.tamin.finance.payment.service.group.abstraction;

import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilder;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolver;
import ir.tamin.finance.payment.repository.payment.group.ListCalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.util.QueryDslFilterConverter;
import ir.tamin.finance.payment.util.SpecificationBuilderHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@RequiredArgsConstructor
public abstract class PaymentDetailGroupServiceImpl<R extends PaymentResult, E extends PaymentEntity> implements PaymentDetailGroupService<R> {


    private final ListCalculatePaymentGroupRepository<E> repository;
    private final PaymentResultMapperResolverProcessor<E, R> mapperResolverProcessor;
    private final PaymentGroupService paymentGroupService;


    @Override
    public PagedResult<R> getList(Long paymentGroupId, PagedCommand pagedCommand) {
        PaymentGroupResult paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);
        SystemTypeResult systemTypeResult = validateSystemType(paymentGroupResult.getSystem());
        PageRequest pageRequest = SpecificationBuilderHelper.buildPageRequest(pagedCommand.sort(), pagedCommand.pageRequest());
        PaymentTableResolver<E> paymentTableResolver = repository.getPaymentTableResolver(systemTypeResult.systemType());
        Predicate predicate = QueryDslFilterConverter.toPredicate(pagedCommand.filter(), new PathBuilder<>(paymentTableResolver.getEntityType(), paymentTableResolver.table().getMetadata()));
        Page<E> paymentGroupDetails =
                repository.getPaymentGroupDetails(systemTypeResult.systemType(), paymentGroupId, predicate, pageRequest);
        var mapper = mapperResolverProcessor.getMapper(systemTypeResult.systemType());
        return PagedResult.<R>builder().list(paymentGroupDetails.getContent().stream().map(mapper::toResult).toList())
                .total(paymentGroupDetails.getTotalElements()).build();
    }

    protected SystemTypeResult validateSystemType(SystemTypeResult systemType) {
        if (!systemType.systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }
        return systemType;
    }


}
