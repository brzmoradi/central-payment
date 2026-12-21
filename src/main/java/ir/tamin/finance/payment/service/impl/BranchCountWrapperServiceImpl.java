package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.branch.BranchCountResult;
import ir.tamin.finance.payment.enums.BranchCount;
import ir.tamin.finance.payment.service.BranchCountWrapperService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BranchCountWrapperServiceImpl implements BranchCountWrapperService {

    private final MessageResourceHelper messageResourceHelper;


    @Override
    public BranchCountResult get(BranchCount branchCount) {
        return new BranchCountResult(branchCount,
                messageResourceHelper.getMessage(branchCount.getDeclaringClass().getName() + "." + branchCount.name()));
    }

    @Override
    public PagedResult<BranchCountResult> getAll() {
        List<BranchCountResult> result = new LinkedList<>();
        for (BranchCount paymentStatus : BranchCount.values()) {
            result.add(get(paymentStatus));
        }
        return PagedResult.<BranchCountResult>builder()
                .list(result)
                .total(BranchCount.values().length)
                .build();
    }
}
