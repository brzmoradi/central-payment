package ir.tamin.finance.payment.mapper.file.saderat;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.bank.saderat.SaderatBankControlIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.saderat.SaderatBankControlNonIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.saderat.SaderatBankPaymentDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SaderatBankFileProcessorMapper {
    SaderatBankControlIranianDTO mapIranian(PaymentQueryBankFileDTO dto);

    SaderatBankControlNonIranianDTO mapNonIranian(PaymentQueryBankFileDTO dto);

    SaderatBankPaymentDTO mapPayment(PaymentQueryBankFileDTO dto);
}
