package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.enums.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
public class PensionPaymentReportByPersonResult extends PaymentReportByPersonResult {
    private final Long pensionNumber;
    private final Boolean coworker;

    public PensionPaymentReportByPersonResult(
            String insuranceNumber,
            String firstName,
            String lastName,
            String nationality,
            String nationalCode,
            String provinceName,
            String branchName,
            Long calculateStartDate,
            Long calculateEndDate,
            Long amount,
            String subSystemTitle,
            String bankName,
            String accountNumber,
            PaymentStatus paymentStatus,
            String chequeNumber,
            LocalDate chequeDate,
            String referenceId,
            LocalDateTime referenceDate,
            Long totalCount,
            Long pensionNumber,
            Boolean coworker) {

        super(insuranceNumber, firstName, lastName, nationality, nationalCode, provinceName,
                branchName, calculateStartDate, calculateEndDate, amount, subSystemTitle,
                bankName, accountNumber, paymentStatus, chequeNumber, chequeDate, referenceId,
                referenceDate, totalCount);
        this.pensionNumber = pensionNumber;
        this.coworker = coworker;
    }
}
