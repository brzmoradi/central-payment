package ir.tamin.finance.payment.repository.report.customerclub;

public interface CustomerClubIssuanceReportRepository {
    Long insertDataInTemporaryReport(Long paymentGroupId);
}