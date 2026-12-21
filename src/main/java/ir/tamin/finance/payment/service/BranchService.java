package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.branch.BranchGetAllResult;
import ir.tamin.finance.payment.dto.branch.BranchUpdateCommand;
import ir.tamin.finance.payment.dto.branch.BranchUpdateResult;
import ir.tamin.finance.payment.dto.province.ProvinceTreeResultList;

public interface BranchService {

    void syncBranches();

    ProvinceTreeResultList getAllProvincialBranches(PagedCommand pagedCommand);

    BranchUpdateResult updateBranch(BranchUpdateCommand request);

    BranchGetAllResult findBranchByCode(String branchCode);
}
