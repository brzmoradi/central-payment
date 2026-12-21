package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.payment.PensionPaymentCommand;
import ir.tamin.finance.payment.dto.payment.PensionPaymentReportByPersonCommand;
import ir.tamin.finance.payment.rest.dto.payment.PensionPaymentRequest;
import ir.tamin.finance.payment.rest.dto.payment.report.PensionPaymentReportByPersonRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PensionPaymentRestMapper {
    PensionPaymentCommand toCommand(PensionPaymentRequest request);

    PensionPaymentReportByPersonCommand toPensionPaymentReportByPersonCommand(PensionPaymentReportByPersonRequest request);

}
