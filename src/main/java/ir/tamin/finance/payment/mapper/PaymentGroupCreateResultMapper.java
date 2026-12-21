package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.createlist.CreatePaymentListResult;
import ir.tamin.finance.payment.dto.payment.calculate.CalculatePaymentGroupDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentGroupCreateResultMapper {
    CreatePaymentListResult toResult(CalculatePaymentGroupDTO calculatePaymentGroupDTO);
}
