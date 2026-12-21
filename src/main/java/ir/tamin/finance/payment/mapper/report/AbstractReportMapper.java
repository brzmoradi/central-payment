package ir.tamin.finance.payment.mapper.report;

import ir.tamin.finance.payment.dto.report.csv.ReportCSVMarker;
import ir.tamin.finance.payment.entity.PaymentEntity;

public interface AbstractReportMapper<E extends PaymentEntity, D extends ReportCSVMarker> {
    D map(E entity);
}
