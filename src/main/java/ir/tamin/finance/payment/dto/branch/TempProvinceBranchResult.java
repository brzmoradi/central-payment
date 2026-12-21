package ir.tamin.finance.payment.dto.branch;

public record TempProvinceBranchResult(Integer branchId, String branchName, String branchCode, String managementCode, Integer provinceId,
                                      String provinceCode, String provinceName) {
}
