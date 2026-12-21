package ir.tamin.finance.payment.dto.branch;

import ir.tamin.finance.payment.enums.BranchCount;

public record BranchUpdateCommand(Integer id, BranchCount branchCount) {
}
