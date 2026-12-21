package ir.tamin.finance.payment.rest.dto.payment.list;

import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class AmountLimitationRequest {
    @Pattern(regexp = "\\d+", message = "minAmountLimit must be a number")
    private String minAmountLimit;
    @Pattern(regexp = "\\d+", message = "maxAmountLimit must be a number")
    private String maxAmountLimit;
}