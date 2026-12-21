package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.AggregatedPaymentQueryFileBankCommand;
import ir.tamin.finance.payment.dto.file.StatusAndNationalityConditionDto;

import java.util.stream.Stream;

public interface PaymentAggregatedQueryFileBankRepository {

    Stream<PaymentQueryBankFileDTO> getAsStream(Long paymentGroupId, StatusAndNationalityConditionDto fileSelectedDTO, AggregatedPaymentQueryFileBankCommand command);

}
