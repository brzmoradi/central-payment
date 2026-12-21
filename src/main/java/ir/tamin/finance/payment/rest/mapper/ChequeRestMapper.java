package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.payment.cheque.CreateChequeCommand;
import ir.tamin.finance.payment.dto.payment.cheque.UpdateChequeCommand;
import ir.tamin.finance.payment.rest.dto.payment.cheque.CreateChequeRequest;
import ir.tamin.finance.payment.rest.dto.payment.cheque.UpdateChequeRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface ChequeRestMapper {
    CreateChequeCommand toCommand(CreateChequeRequest request);

    UpdateChequeCommand toCommand(UpdateChequeRequest request);
}
