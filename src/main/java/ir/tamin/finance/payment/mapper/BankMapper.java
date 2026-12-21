package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.bank.BankCreationCommand;
import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.dto.bank.BankUpdateCommand;
import ir.tamin.finance.payment.dto.bank.file.BankFileHandleTypeResult;
import ir.tamin.finance.payment.entity.BankEntity;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.service.BankFileHandleTypeService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class BankMapper {

    @Autowired
    private BankFileHandleTypeService bankFileHandleTypeService;

    public abstract BankEntity toEntity(BankCreationCommand command);

    @Mapping(target = "bankFileHandleType", source = "bankFileHandleType")
    @Mapping(target = "bankFileHandleTypeResult", source = "bankFileHandleType")
    public abstract BankResult toResult(BankEntity bankEntity);

    public abstract BankEntity toEntity(BankUpdateCommand command);

    public abstract BankEntity toEntity(BankResult bankResult);


    public BankFileHandleTypeResult toBankFileHandleTypeResult(BankFileHandleType bankFileHandleType) {
        if (bankFileHandleType == null)
            return null;
        return bankFileHandleTypeService.get(bankFileHandleType);
    }


}
