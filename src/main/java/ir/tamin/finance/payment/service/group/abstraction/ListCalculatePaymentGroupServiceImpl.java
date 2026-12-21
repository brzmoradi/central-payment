package ir.tamin.finance.payment.service.group.abstraction;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.createlist.PaymentGroupCreateCommand;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.group.abstraction.PaymentResultMapper;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.group.ListCalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.TemporaryBranchService;
import ir.tamin.finance.payment.service.predicate.PaymentGroupCreatePredicateProcessor;
import ir.tamin.finance.payment.util.SpecificationBuilderHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
public abstract class ListCalculatePaymentGroupServiceImpl<E extends PaymentEntity, R extends PaymentResult, C extends PaymentGroupCreateCommand> implements ListCalculatePaymentGroupService<C> {

    private final PaymentResultMapperResolverProcessor<E, R> mapperResolverProcessor;
    private final ListCalculatePaymentGroupRepository<E> repository;
    private final PaymentGroupCreatePredicateProcessor<C> predicateProcessor;
    private final SystemTypeService systemTypeService;
    private final TemporaryBranchService temporaryBranchService;

    @Transactional
    @Override
    public PagedResult<R> getList(
            C command,
            Integer systemTypeId,
            PagedCommand pagedCommand
    ) {
        SystemTypeResult systemType = getSystemType(systemTypeId);
        BooleanExpression predicate = initBranchesAndGetPredicate(command, systemType);
        PaymentResultMapper<E, R> mapper =
                mapperResolverProcessor.getMapper(systemType.systemType());

        PageRequest pageRequest = SpecificationBuilderHelper.buildPageRequest(pagedCommand.sort(), pagedCommand.pageRequest());

        Page<E> paymentCalculateDetails =
                repository.getPaymentCalculateDetails(
                        systemType.systemType(),
                        CollectionUtils.isEmpty(command.getBranchIds()),
                        predicate,
                        pageRequest
                );

        List<R> resultList = paymentCalculateDetails
                .stream()
                .map(mapper::toResult)
                .toList();

        return PagedResult.<R>builder()
                .list(resultList)
                .total(paymentCalculateDetails.getTotalElements())
                .build();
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

    protected abstract Class<C> getCommandClass();
}
