package ir.tamin.finance.payment.repository.report;

public interface PensionIssuanceReportRepository {
    Long insertDataInTemporaryReport(Long paymentGroupId);
}
