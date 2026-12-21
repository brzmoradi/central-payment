package ir.tamin.finance.payment.rest.dto.payment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PaymentRequest {
    @NotBlank(message = "payment.input.national.code.not.be.empty")
    private String nationalCode;
    @NotBlank(message = "payment.input.first.name.not.be.empty")
    private String firstName;
    @NotBlank(message = "payment.input.last.name.not.be.empty")
    private String lastName;
    private String branchCode;
    @NotNull(message = "payment.input.amount.number.not.be.empty")
    private Long amount;
    @NotBlank(message = "payment.input.insurance.number.not.be.empty")
    private String insuranceNumber;
    private String accountNumber;
    private String accountCode;

    @NotBlank(message = "payment.input.referenced.id.not.be.empty")
    private String referenceId;
    private String referenceDoc;
    @NotBlank(message = "payment.input.effective.date.not.be.empty")
    @Pattern(
            regexp = "^\\d{8}$",
            message = "effective.persian.date.like.yyyyMMdd"
    )
    private String effectivePersianDate;
    @NotBlank(message = "payment.input.nationality.not.be.empty")
    private String nationality;
    @NotNull(message = "payment.input.calculate.end.date.not.be.empty")
    private Long calculateStartPersianDate;
    @NotNull(message = "payment.input.calculate.end.date.not.be.empty")
    private Long calculateEndPersianDate;
    private String bankCode;
    private LocalDateTime referenceTime;
    @NotNull(message = "payment.input.system.code.not.be.empty")
    private Integer systemCode;
    @NotBlank(message = "payment.input.subsystem.code.not.be.empty")
    private String subSystemCode;

    private Integer periodPersianMonthDate;

    private Integer paymentSource;

    private Long paymentAggregationTypeAccountSettingId;
}