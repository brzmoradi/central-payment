package ir.tamin.finance.payment.rest.dto.payment.cheque;

import ir.tamin.finance.payment.util.StringUtils;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record UpdateChequeRequest(LocalDate chequeDate,
                                  String chequeNumber,
                                  @Pattern(regexp = StringUtils.STRING_DESCRIPTION_REGEX_PATTERN, message = "string.description.not.valid")
                                  String description) {
}
