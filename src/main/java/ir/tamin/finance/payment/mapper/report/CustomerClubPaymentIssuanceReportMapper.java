package ir.tamin.finance.payment.mapper.report;

import ir.tamin.finance.payment.dto.report.csv.IssuanceCustomerClubPaymentReportCsvDTO;
import ir.tamin.finance.payment.entity.report.TemporaryCustomerClubPaymentReportEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerClubPaymentIssuanceReportMapper {
    IssuanceCustomerClubPaymentReportCsvDTO map(TemporaryCustomerClubPaymentReportEntity entity);
}
