package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeCreationCommand;
import ir.tamin.finance.payment.rest.dto.systemtype.paymentmode.SystemTypePaymentModeCreationRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SystemTypePaymentModeRestMapper {

    SystemTypePaymentModeCreationCommand toCommand(SystemTypePaymentModeCreationRequest request);

}
