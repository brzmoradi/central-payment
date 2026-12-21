package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.bank.BankCreationCommand;
import ir.tamin.finance.payment.dto.bank.BankUpdateCommand;
import ir.tamin.finance.payment.rest.dto.bank.BankRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BankRestMapper {

    BankUpdateCommand toUpdateCommand(BankRequest bankRequest);

    BankCreationCommand toCreationCommand(BankRequest bankRequest);
}
