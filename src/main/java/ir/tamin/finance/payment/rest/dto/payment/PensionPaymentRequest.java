package ir.tamin.finance.payment.rest.dto.payment;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class PensionPaymentRequest extends PaymentRequest {
    private boolean coworker;
    @NotNull(message = "payment.input.pensioner.number.not.be.empty")
    @Size(max = 12 , message = "pensioner.number.begger.than.12.character")
    private String pensionerNumber;
    private Long postponePaymentPersianMonthDate;

    private String pensionConfirmUser;
    private LocalDateTime pensionConfirmDate;

    private String financialConfirmUser;
    private LocalDateTime financialConfirmDate;

    private String branchManagerConfirmUser;
    private LocalDateTime branchManagerConfirmDate;
}
