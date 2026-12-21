package ir.tamin.finance.payment.rest.dto.bank;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BankRejectedReasonTypeRequest {
    @NotNull
    private String rejectedReasonType;

    @NotNull
    private String fileContent;
}
