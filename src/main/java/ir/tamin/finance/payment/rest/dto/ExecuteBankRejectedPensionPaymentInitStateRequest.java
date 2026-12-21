package ir.tamin.finance.payment.rest.dto;

import ir.tamin.finance.payment.util.PersianDateUtils;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ExecuteBankRejectedPensionPaymentInitStateRequest {

    private Long effectivePersianDate;

    @NotNull(message = "period.persian.month.date.not.be.empty")
    @Pattern(regexp = PersianDateUtils.PERSIAN_MONTH_DATE_REGEX, message = "pattern.validation.persian.month.date")
    private String periodPersianMonthDate;
    @NotNull(message = "file.content.not.be.empty")
    private String fileContent;
    @NotNull(message = "rejected.reason.type.not.be.empty")
    private String rejectedReasonType;
}
