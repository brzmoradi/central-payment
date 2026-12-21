package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.AggregateTypeResult;
import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.service.AggregationTypeWrapperService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class AggregationTypeWrapperServiceImpl implements AggregationTypeWrapperService {

    private final MessageResourceHelper messageResourceHelper;

    @Override
    public AggregateTypeResult get(Integer value) {
        return get(AggregateType.getOrGetAsDefaultIndividual(value));
    }

    @Override
    public AggregateTypeResult get(AggregateType type) {
        return new AggregateTypeResult(type.name(),
                messageResourceHelper.getMessage(type.getDeclaringClass().getName() + "." + type.name()));
    }

    @Override
    public PagedResult<AggregateTypeResult> getAll() {
        var result = Stream.of(AggregateType.values())
                .map(this::get)
                .toList();
        return PagedResult.<AggregateTypeResult>builder().list(result).total(result.size()).build();
    }
}
