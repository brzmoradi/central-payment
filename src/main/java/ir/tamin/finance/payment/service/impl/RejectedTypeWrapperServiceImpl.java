package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.RejectTypeResult;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.service.RejectedTypeWrapperService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class RejectedTypeWrapperServiceImpl implements RejectedTypeWrapperService {

    @Override
    public PagedResult<RejectTypeResult> getAll() {
        var results = Stream.of(RejectType.values()).map(this::get).toList();
        return PagedResult.<RejectTypeResult>builder().list(results).total(results.size()).build();
    }

    @Override
    public RejectTypeResult get(RejectType rejectType) {
        return new RejectTypeResult(rejectType.name(), rejectType.getPersianTitle());
    }
}
