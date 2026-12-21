package ir.tamin.finance.payment.mapper.file.melli;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.bank.melli.MelliBankControlIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.melli.MelliBankControlNonIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.melli.MelliPaymentDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MelliBankFileProcessorMapper {

    MelliBankControlNonIranianDTO mapNonIranian(PaymentQueryBankFileDTO dto);

    MelliBankControlIranianDTO mapIranian(PaymentQueryBankFileDTO dto);

    MelliPaymentDTO toPayment(PaymentQueryBankFileDTO dto);

}
