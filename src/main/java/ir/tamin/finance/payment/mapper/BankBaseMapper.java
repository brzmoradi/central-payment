package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.bank.BankBaseInfoResult;
import ir.tamin.finance.payment.entity.base.BankBaseInfoEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BankBaseMapper {
    BankBaseInfoResult toResult(BankBaseInfoEntity bankBaseInfoEntity);
}
