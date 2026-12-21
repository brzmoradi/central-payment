package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.RejectionStatusResult;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.service.RejectionStatusWrapperService;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
public class RejectionStatusWrapperServiceImpl implements RejectionStatusWrapperService {

    @Override
    public PagedResult<RejectionStatusResult> getRejectionStatus() {
        var results = Stream.of(RejectionStatus.values()).map(this::get).toList();
        return PagedResult.<RejectionStatusResult>builder().list(results).total(results.size()).build();
    }

    @Override
    public RejectionStatusResult get(RejectionStatus rejectionStatus) {
        return new RejectionStatusResult(rejectionStatus.name(), rejectionStatus.getTitle());
    }
}
