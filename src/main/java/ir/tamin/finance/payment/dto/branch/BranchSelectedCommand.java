package ir.tamin.finance.payment.dto.branch;

import java.util.List;

public record BranchSelectedCommand(List<String> branchCodes, List<String> provinceCodes) {
}
