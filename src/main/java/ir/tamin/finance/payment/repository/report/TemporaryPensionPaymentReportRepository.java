package ir.tamin.finance.payment.repository.report;

import ir.tamin.finance.payment.entity.report.TemporaryPensionPaymentReportEntity;

import java.util.stream.Stream;

public interface TemporaryPensionPaymentReportRepository {

    Stream<TemporaryPensionPaymentReportEntity> getAll();

}
