package ir.tamin.finance.payment.mapper.file.keshavarzi;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.bank.keshavarzi.KeshavarziBankControlIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.keshavarzi.KeshavarziBankControlNonIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.keshavarzi.KeshavarziPaymentDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface KeshavarziBankFileProcessorMapper {
    KeshavarziBankControlIranianDTO mapIranian(PaymentQueryBankFileDTO dto);

    KeshavarziBankControlNonIranianDTO mapNonIranian(PaymentQueryBankFileDTO dto);

    KeshavarziPaymentDTO toPayment(PaymentQueryBankFileDTO dto);
}
