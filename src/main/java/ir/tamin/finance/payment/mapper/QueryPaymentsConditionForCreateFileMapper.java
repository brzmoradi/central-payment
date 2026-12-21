package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.file.QueryPaymentsConditionForCreateFileCommand;
import ir.tamin.finance.payment.dto.file.QueryPaymentsConditionForCreateFileDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface QueryPaymentsConditionForCreateFileMapper {
    QueryPaymentsConditionForCreateFileDTO map(QueryPaymentsConditionForCreateFileCommand command);
}
