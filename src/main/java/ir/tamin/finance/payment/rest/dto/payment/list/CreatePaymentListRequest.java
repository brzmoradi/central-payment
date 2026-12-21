package ir.tamin.finance.payment.rest.dto.payment.list;

import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.util.PersianDateUtils;
import ir.tamin.finance.payment.util.StringUtils;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.util.List;

@Data
public class CreatePaymentListRequest {

    @NotBlank(message = "string.description.not.be.null")
    @Pattern(regexp = StringUtils.STRING_DESCRIPTION_REGEX_PATTERN, message = "string.description.not.valid")
    private String description;
    private String title;
    private List<Integer> branchIds;
    private List<Integer> subSystemIds;
    private List<Integer> bankIds;
    private List<Integer> alphabetCodes;

    @NotNull(message = "date.persian.date.from.date.nut.be.null")
    @Pattern(regexp = PersianDateUtils.PERSIAN_DATE_REGEX, message = "pattern.validation.persian.date")
    private String fromPersianDate;

    @NotNull(message = "date.persian.date.to.date.nut.be.null")
    @Pattern(regexp = PersianDateUtils.PERSIAN_DATE_REGEX, message = "pattern.validation.persian.date")
    private String toPersianDate;

    private PaymentMode paymentMode;
    private PaymentSourceEnum paymentSource;
    private Long aggregateAccountSettingId;
    private AggregateType aggregateType;

    @Valid
    private AmountLimitationRequest amountLimitation;
}
