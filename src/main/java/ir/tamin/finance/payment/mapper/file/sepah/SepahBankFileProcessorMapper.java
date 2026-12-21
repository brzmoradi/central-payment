package ir.tamin.finance.payment.mapper.file.sepah;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.bank.sepah.SepahBankControlIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.sepah.SepahBankControlNonIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.sepah.SepahBankPaymentDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SepahBankFileProcessorMapper {
    SepahBankControlIranianDTO mapIranian(PaymentQueryBankFileDTO entity);

    SepahBankControlNonIranianDTO mapNonIranian(PaymentQueryBankFileDTO entity);

    SepahBankPaymentDTO toPayment(PaymentQueryBankFileDTO entity);
}
