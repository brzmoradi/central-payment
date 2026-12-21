package ir.tamin.finance.payment.rest.dto.bank;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BankRequest {
    @NotBlank(message = "bank.code.not.be.empty.or.null")
    private String code;
    @NotBlank(message = "bank.title.not.be.empty.or.null")
    private String title;
    @NotBlank(message = "bank.title.en.not.be.empty.or.null")
    private String titleEn;
}
