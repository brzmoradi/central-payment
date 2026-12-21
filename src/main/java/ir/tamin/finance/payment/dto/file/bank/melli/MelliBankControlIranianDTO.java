package ir.tamin.finance.payment.dto.file.bank.melli;

import lombok.Data;

@Data
public class MelliBankControlIranianDTO {
    private String nationalCode;
    private String accountNumber;
    private Long amount;
}
