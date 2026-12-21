package ir.tamin.finance.payment.mapper.report;

import ir.tamin.finance.payment.dto.report.csv.IssuancePensionPaymentReportCsvDTO;
import ir.tamin.finance.payment.entity.report.TemporaryPensionPaymentReportEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PensionPaymentIssuanceReportMapper {

    IssuancePensionPaymentReportCsvDTO map(TemporaryPensionPaymentReportEntity entity);
}
