package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.bank.ExecuteBankRejectedPaymentInitStateCommand;
import ir.tamin.finance.payment.dto.bank.QueryBankRejectedPaymentInitStateCommand;
import ir.tamin.finance.payment.rest.dto.ExecuteBankRejectedPensionPaymentInitStateRequest;
import ir.tamin.finance.payment.rest.dto.QueryBankRejectedPensionPaymentInitStateRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BankRejectedPensionPaymentInitStateMapper {

    QueryBankRejectedPaymentInitStateCommand toCommand(QueryBankRejectedPensionPaymentInitStateRequest request);

    ExecuteBankRejectedPaymentInitStateCommand toCommand(ExecuteBankRejectedPensionPaymentInitStateRequest request);

}
