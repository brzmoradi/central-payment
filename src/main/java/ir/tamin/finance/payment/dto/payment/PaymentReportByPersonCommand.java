package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.enums.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class PaymentReportByPersonCommand {
    private LocalDate payFromDate;
    private LocalDate payToDate;
    private PaymentStatus paymentStatus;
    private String chequeNumber;
    private Long fromAmount;
    private Long toAmount;
    private String referenceId;
    private String insuranceNumber;
    private String nationalCode;
}
