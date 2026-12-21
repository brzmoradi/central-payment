package ir.tamin.finance.payment.rest.dto.payment.report;

import ir.tamin.finance.payment.enums.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class PaymentReportByPersonRequest {
    private LocalDate payFromDate;
    private LocalDate payToDate;
    @NotNull(message = "payment.status.not.empty")
    private PaymentStatus paymentStatus;
    private String chequeNumber;
    private Long fromAmount;
    private Long toAmount;
    private String referenceId;
    private String insuranceNumber;
    private String nationalCode;
}
