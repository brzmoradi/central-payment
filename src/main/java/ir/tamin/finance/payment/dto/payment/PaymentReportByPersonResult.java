package ir.tamin.finance.payment.dto.payment;

import com.fasterxml.jackson.annotation.JsonIgnore;
import ir.tamin.finance.payment.enums.PaymentStatus;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@RequiredArgsConstructor
public class PaymentReportByPersonResult {
    private final String insuranceNumber;
    private final String firstName;
    private final String lastName;
    private final String nationality;
    private final String nationalCode;
    private final String provinceName;
    private final String branchName;
    private final Long calculateStartDate;
    private final Long calculateEndDate;
    private final Long amount;
    private final String subSystemTitle;
    private final String bankName;
    private final String accountNumber;
    private final PaymentStatus paymentStatus;
    private final String chequeNumber;
    private final LocalDate chequeDate;
    private final String referenceId;
    private final LocalDateTime referenceDate;
    @JsonIgnore
    private final Long totalCount;
}
