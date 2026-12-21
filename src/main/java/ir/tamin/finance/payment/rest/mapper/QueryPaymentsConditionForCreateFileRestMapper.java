package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.file.QueryPaymentsConditionForCreateFileCommand;
import ir.tamin.finance.payment.rest.dto.bank.QueryPaymentsConditionForCreateFileRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface QueryPaymentsConditionForCreateFileRestMapper {

    QueryPaymentsConditionForCreateFileCommand toCommand(QueryPaymentsConditionForCreateFileRequest request);

}
