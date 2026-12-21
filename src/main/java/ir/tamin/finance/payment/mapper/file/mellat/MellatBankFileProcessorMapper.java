package ir.tamin.finance.payment.mapper.file.mellat;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.bank.mellat.MellatBankControlNonIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.mellat.MellatBankIranianControlDTO;
import ir.tamin.finance.payment.dto.file.bank.mellat.MellatPaymentDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MellatBankFileProcessorMapper {
    MellatBankIranianControlDTO mapIranian(PaymentQueryBankFileDTO dto);

    MellatBankControlNonIranianDTO mapNonIranian(PaymentQueryBankFileDTO dto);

    MellatPaymentDTO toPayment(PaymentQueryBankFileDTO dto);
}
