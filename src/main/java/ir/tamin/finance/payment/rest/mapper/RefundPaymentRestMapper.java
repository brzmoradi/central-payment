package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.payment.RefundPaymentCommand;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.rest.dto.payment.RefundPaymentRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface RefundPaymentRestMapper {

    RefundPaymentCommand toCommand(RefundPaymentRequest refundPaymentRequest);
}
