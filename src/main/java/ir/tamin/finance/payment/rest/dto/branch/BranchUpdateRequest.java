package ir.tamin.finance.payment.rest.dto.branch;

import ir.tamin.finance.payment.enums.BranchCount;
import jakarta.validation.constraints.NotNull;

public record BranchUpdateRequest(@NotNull(message = "branch.count.not.null") BranchCount branchCount) {
}
