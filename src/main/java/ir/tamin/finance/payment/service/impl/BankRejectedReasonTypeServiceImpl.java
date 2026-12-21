package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.RejectedReasonTypeResult;
import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.service.BankRejectedReasonTypeService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class BankRejectedReasonTypeServiceImpl implements BankRejectedReasonTypeService {

    private final MessageResourceHelper messageResourceHelper;

    @Override
    public PagedResult<RejectedReasonTypeResult> getAll() {
        List<RejectedReasonTypeResult> results =
                Stream.of(RejectReasonType.values())
                        .map(rejectedReasonType -> new RejectedReasonTypeResult(rejectedReasonType.name(),
                                messageResourceHelper.getMessage(rejectedReasonType.getDeclaringClass().getName() + "." + rejectedReasonType.name()))).toList();

        return PagedResult.<RejectedReasonTypeResult>builder()
                .list(results)
                .total(results.size())
                .build();
    }

    @Override
    public RejectedReasonTypeResult get(String key) {
        RejectReasonType rejectReasonType = RejectReasonType.get(key);
        return new RejectedReasonTypeResult(rejectReasonType.getCode(),
                messageResourceHelper.getMessage(rejectReasonType.getDeclaringClass().getName() + "." + rejectReasonType.name()));
    }

    @Override
    public RejectedReasonTypeResult getByName(String name) {
        RejectReasonType rejectReasonType = RejectReasonType.getByName(name);
        return new RejectedReasonTypeResult(rejectReasonType.getCode(),
                messageResourceHelper.getMessage(rejectReasonType.getDeclaringClass().getName() + "." + rejectReasonType.name()));
    }

    @Override
    public RejectedReasonTypeResult get(RejectReasonType rejectReasonType) {
        return new RejectedReasonTypeResult(rejectReasonType.getCode(),
                messageResourceHelper.getMessage(rejectReasonType.getDeclaringClass().getName() + "." + rejectReasonType.name()));
    }
}
