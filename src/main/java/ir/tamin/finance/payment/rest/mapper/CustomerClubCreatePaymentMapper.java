package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentCommand;
import ir.tamin.finance.payment.rest.dto.payment.CustomerClubPaymentRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerClubCreatePaymentMapper {
    CustomerClubPaymentCommand map(CustomerClubPaymentRequest request);
}


