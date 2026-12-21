package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.PaymentGroupCalculatorDTO;
import ir.tamin.finance.payment.dto.payment.calculate.PaymentGroupCalculatorResult;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentGroupCalculatorMapper {
    PaymentGroupCalculatorResult toResult(PaymentGroupCalculatorDTO paymentGroupCalculatorDTO);
}
