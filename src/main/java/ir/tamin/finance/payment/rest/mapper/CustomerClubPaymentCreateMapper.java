package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.customerclub.CustomerClubPaymentGroupCreateCommand;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.rest.dto.customerclub.CustomerClubPaymentGroupCreateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface CustomerClubPaymentCreateMapper {

    @Mapping(source = "paymentSource", target = "paymentSource", qualifiedByName = "paymentSource")
    CustomerClubPaymentGroupCreateCommand toCommand(CustomerClubPaymentGroupCreateRequest request);

    @Named("paymentSource")
    default PaymentSourceEnum paymentSource(PaymentSourceEnum paymentSource) {
        return PaymentSourceEnum.getOrDefaultAsBank(paymentSource);
    }
}
