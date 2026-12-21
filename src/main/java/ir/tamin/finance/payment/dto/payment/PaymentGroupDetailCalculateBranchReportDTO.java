package ir.tamin.finance.payment.dto.payment;

public record PaymentGroupDetailCalculateBranchReportDTO(
                                                         String branchCode,
                                                         String branchName,
                                                         Long count,
                                                         Long sumAmount) {
}
