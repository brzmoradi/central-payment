package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.RejectPhaseResult;
import ir.tamin.finance.payment.enums.ReturnStage;
import ir.tamin.finance.payment.service.RejectedPhaseWrapperService;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
public class RejectedPhaseWrapperServiceImpl implements RejectedPhaseWrapperService {

    @Override
    public PagedResult<RejectPhaseResult> getAll() {
        var results = Stream.of(ReturnStage.values()).map(this::get).toList();
        return PagedResult.<RejectPhaseResult>builder().list(results)
                .total(results.size()).build();
    }

    @Override
    public RejectPhaseResult get(ReturnStage returnStage) {
        return new RejectPhaseResult(returnStage.name(), returnStage.getTitle());
    }
}
