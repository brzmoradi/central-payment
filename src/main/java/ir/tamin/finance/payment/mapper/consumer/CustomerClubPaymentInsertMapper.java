package ir.tamin.finance.payment.mapper.consumer;

import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentCommand;
import ir.tamin.finance.payment.proto.club.CustomerClubPayment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerClubPaymentInsertMapper {

    CustomerClubPaymentCommand toCommand(CustomerClubPayment customerClubPayment);

}
