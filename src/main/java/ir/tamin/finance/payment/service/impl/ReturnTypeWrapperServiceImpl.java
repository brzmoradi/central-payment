package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.returnedpayment.ReturnTypeResult;
import ir.tamin.finance.payment.enums.ReturnType;
import ir.tamin.finance.payment.service.ReturnTypeWrapperService;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
public class ReturnTypeWrapperServiceImpl implements ReturnTypeWrapperService {

    @Override
    public ReturnTypeResult get(ReturnType returnType) {
        if (returnType == null)
            return null;
        return new ReturnTypeResult(returnType.name(), returnType.getPersianTitle());
    }

    @Override
    public PagedResult<ReturnTypeResult> getAll() {
        var results = Stream.of(ReturnType.values()).map(this::get).toList();
        return PagedResult.<ReturnTypeResult>builder()
                .list(results)
                .total(results.size())
                .build();
    }
}
