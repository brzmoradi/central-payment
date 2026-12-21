package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.branch.BranchCountResult;
import ir.tamin.finance.payment.enums.BranchCount;

public interface BranchCountWrapperService {

    BranchCountResult get(BranchCount branchCount);

    PagedResult<BranchCountResult> getAll();

}
