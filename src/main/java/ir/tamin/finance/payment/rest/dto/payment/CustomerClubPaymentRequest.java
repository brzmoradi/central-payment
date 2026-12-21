package ir.tamin.finance.payment.rest.dto.payment;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerClubPaymentRequest extends PaymentRequest {
    private String loanNumber;
    private String installmentNumber;
    @NotNull(message = "payment.input.application.type.not.be.empty")
    private Integer applicationType;
    private String storeId;
    private String storeName;
    private String invoiceId;
    private LocalDateTime invoiceDate;
    private Integer invoicePersianDate;
}
