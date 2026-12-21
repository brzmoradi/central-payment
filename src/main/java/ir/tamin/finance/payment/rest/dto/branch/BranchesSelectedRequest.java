package ir.tamin.finance.payment.rest.dto.branch;

import java.util.List;

public record BranchesSelectedRequest(List<String> branchCodes, List<String> provinceCodes) {
}
