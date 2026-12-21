package ir.tamin.finance.payment.service.abstraction.impl;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilder;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.entity.PaymentGroupEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.PaymentGroupMapper;
import ir.tamin.finance.payment.repository.PaymentGroupNativeRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.PaymentGroupSearchService;
import ir.tamin.finance.payment.util.QueryDslFilterConverter;
import ir.tamin.finance.payment.util.QueryDslSortConverter;
import ir.tamin.framework.ws.rest.json.Filter;
import ir.tamin.framework.ws.rest.json.FilterWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;

@RequiredArgsConstructor
public abstract class PaymentGroupSearchServiceImpl implements PaymentGroupSearchService {

    private final PaymentGroupNativeRepository repository;
    private final PaymentGroupMapper mapper;
    private final SystemTypeService systemTypeService;

    @Override
    public PagedResult<PaymentGroupResult> search(PagedCommand pagedCommand) {
        checkSystemType(pagedCommand.filter());
        PathBuilder<PaymentGroupEntity> paymentGroupPathBuilder = new PathBuilder<>(PaymentGroupEntity.class, "paymentGroupEntity");
        Predicate predicate = QueryDslFilterConverter.toPredicate(pagedCommand.filter(), paymentGroupPathBuilder);
        OrderSpecifier<?>[] orderSpecifiers = QueryDslSortConverter.toOrderSpecifiers(pagedCommand.sort(), paymentGroupPathBuilder, null);
        Page<PaymentGroupEntity> pagedEntities = repository.findAll(predicate, orderSpecifiers, pagedCommand.pageRequest());
        return PagedResult.create(pagedEntities, mapper::toResult);
    }

    private void checkSystemType(FilterWrapper filterWrapper) {
        if (filterWrapper == null) {
            throw new BadRequestException("filter.is.not.valid");
        }
        Filter filter = filterWrapper.getFilters()
                .stream()
                .filter(f -> f.getProperty().equals("system.id"))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("filter.syste.type.is.not.valid"));

        var systemTypeResult = systemTypeService.getSystemTypeById(Integer.parseInt(filter.getValue()));

        if (!systemTypeResult.systemType().equals(getSystemType())) {
            throw new BadRequestException("filter.system.type.is.not.valid");
        }
    }

    protected abstract SystemTypeEnum getSystemType();
}
