package ir.tamin.finance.payment.mapper.file.tejarat;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.bank.tejarat.TejaratBankControlNonIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.tejarat.TejaratBankIranianControlDTO;
import ir.tamin.finance.payment.dto.file.bank.tejarat.TejaratBankPaymentDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TejaratBankFileProcessorMapper {
    TejaratBankIranianControlDTO mapIranian(PaymentQueryBankFileDTO dto);

    TejaratBankControlNonIranianDTO mapNonIranian(PaymentQueryBankFileDTO dto);

    TejaratBankPaymentDTO toPayment(PaymentQueryBankFileDTO dto);
}
