package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.QueryPaymentsConditionForCreateFileDTO;
import ir.tamin.finance.payment.dto.file.StatusAndNationalityConditionDto;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

import java.util.stream.Stream;

public interface PaymentQueryFileBankRepository {
    Stream<PaymentQueryBankFileDTO> getAsStream(SystemTypeEnum systemType, Long paymentGroupId, StatusAndNationalityConditionDto conditionDto);

    Stream<PaymentQueryBankFileDTO> getAsStream(Integer systemId, SystemTypeEnum systemType, PaymentStatus lastStatus, QueryPaymentsConditionForCreateFileDTO fileSelectedDTO);
}
