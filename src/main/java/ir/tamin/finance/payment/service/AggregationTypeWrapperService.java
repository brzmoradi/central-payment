package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.AggregateTypeResult;
import ir.tamin.finance.payment.enums.AggregateType;

public interface AggregationTypeWrapperService {

    AggregateTypeResult get(Integer value);

    AggregateTypeResult get(AggregateType type);

    PagedResult<AggregateTypeResult> getAll();

}
