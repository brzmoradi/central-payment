package ir.tamin.finance.payment.repository.report.customerclub;

import ir.tamin.finance.payment.entity.report.TemporaryCustomerClubPaymentReportEntity;

import java.util.stream.Stream;

public interface TemporaryCustomerClubPaymentReportRepository {

    Stream<TemporaryCustomerClubPaymentReportEntity> getAll();

}
