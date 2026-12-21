package ir.tamin.finance.payment.service.report;

public interface PensionPaymentGroupDetailIssuanceReportService {
    byte[] getPaymentGroupDetailReport(Long paymentGroupId);
}
