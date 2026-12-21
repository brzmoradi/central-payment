package ir.tamin.finance.payment.mapper.file.post;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.bank.post.PostBankControlIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.post.PostBankControlNonIranianDTO;
import ir.tamin.finance.payment.dto.file.bank.post.PostBankPaymentDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PostBankFileProcessorMapper {
    PostBankControlIranianDTO mapIranian(PaymentQueryBankFileDTO dto);

    PostBankControlNonIranianDTO mapNonIranian(PaymentQueryBankFileDTO dto);

    PostBankPaymentDTO mapPayment(PaymentQueryBankFileDTO dto);
}
