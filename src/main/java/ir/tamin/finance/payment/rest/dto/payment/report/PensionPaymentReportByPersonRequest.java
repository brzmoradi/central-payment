package ir.tamin.finance.payment.rest.dto.payment.report;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class PensionPaymentReportByPersonRequest extends PaymentReportByPersonRequest {
    @NotNull(message = "period.from.date.not.empty")
    private Long periodFromDate;

    @NotNull(message = "period.to.date.not.empty")
    private Long periodToDate;

    private Long pensionNumber;

    private Boolean coworker;

    private List<Integer> branchIds;

    private List<Integer> bankIds;

    @Valid
    @NotEmpty(message = "sub.system.ids.not.empty")
    private List<@NotNull(message = "sub.system.id.not.empty") Integer> subSystemIds;

}
