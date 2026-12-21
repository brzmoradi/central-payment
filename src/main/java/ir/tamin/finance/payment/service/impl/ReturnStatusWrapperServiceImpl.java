package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.returnedpayment.ReturnStatusResult;
import ir.tamin.finance.payment.enums.ReturnStatus;
import ir.tamin.finance.payment.service.ReturnStatusWrapperService;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
public class ReturnStatusWrapperServiceImpl implements ReturnStatusWrapperService {

    @Override
    public ReturnStatusResult get(ReturnStatus returnStatus) {
        if (returnStatus == null) {
            return null;
        }
        return new ReturnStatusResult(returnStatus.name(), returnStatus.getTitle());
    }

    @Override
    public PagedResult<ReturnStatusResult> getAll() {
        var results = Stream.of(ReturnStatus.values())
                .map(this::get)
                .toList();

        return PagedResult.<ReturnStatusResult>builder()
                .list(results)
                .total(results.size())
                .build();
    }
}
