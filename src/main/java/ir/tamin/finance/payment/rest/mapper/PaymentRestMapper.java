package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.payment.PaymentRejectCommand;
import ir.tamin.finance.payment.dto.payment.PaymentReturnCommand;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.rest.dto.payment.PaymentRejectRequest;
import ir.tamin.finance.payment.rest.dto.payment.PaymentReturnRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentRestMapper {
    PaymentRejectCommand toPaymentRejectCommand(PaymentRejectRequest request, RejectType rejectType);

    PaymentReturnCommand toPaymentReturnCommand(PaymentReturnRequest request);
}
