package ir.tamin.finance.payment.rest.dto.payment;

import ir.tamin.finance.payment.util.StringUtils;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ApprovedPaidDescriptionRequest {

    @Pattern(regexp = StringUtils.STRING_DESCRIPTION_REGEX_PATTERN, message = "string.description.not.valid")
    private String description;

}
