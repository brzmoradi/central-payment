package ir.tamin.finance.payment.mapper.file;


import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.bank.refah.RefahBankControlNonIranianDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RefahBankControlNonIranianFileMapper {
    RefahBankControlNonIranianDTO map(PaymentQueryBankFileDTO dto);
}
