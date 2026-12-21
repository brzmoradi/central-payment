package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.createlist.PensionPaymentGroupCreateCommand;
import ir.tamin.finance.payment.dto.customerclub.CustomerClubPaymentGroupCreateCommand;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.rest.dto.customerclub.CustomerClubPaymentGroupCreateRequest;
import ir.tamin.finance.payment.rest.dto.payment.list.CreatePensionPaymentListRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface CreatePaymentListMapper {

    @Mapping(source = "paymentSource", target = "paymentSource", qualifiedByName = "paymentSource")
    PensionPaymentGroupCreateCommand toCommand(CreatePensionPaymentListRequest request);

    @Named("paymentSource")
    default PaymentSourceEnum paymentSource(PaymentSourceEnum paymentSource) {
        return PaymentSourceEnum.getOrDefaultAsBank(paymentSource);
    }

    CustomerClubPaymentGroupCreateCommand toCommand(CustomerClubPaymentGroupCreateRequest request);
}
