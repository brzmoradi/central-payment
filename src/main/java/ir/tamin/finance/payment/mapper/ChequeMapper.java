package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.payment.ChequeResult;
import ir.tamin.finance.payment.dto.payment.cheque.CreateChequeCommand;
import ir.tamin.finance.payment.entity.ChequeEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ChequeMapper {
    ChequeResult toResult(ChequeEntity cheque);
    ChequeEntity toEntity(CreateChequeCommand createChequeCommand);
    ChequeEntity toEntity(ChequeResult chequeResult);
}
