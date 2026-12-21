package ir.tamin.finance.payment.mapper.file;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.bank.refah.RefahBankControlIranianDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public abstract class RefahControlIranianFileMapper {

    @Mapping(target = "fatherName", constant = "نامشخص")
    @Mapping(target = "accountType", constant = "4")
    public abstract RefahBankControlIranianDTO map(PaymentQueryBankFileDTO dto);

}
