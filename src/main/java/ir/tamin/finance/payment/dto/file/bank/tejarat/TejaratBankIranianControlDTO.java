package ir.tamin.finance.payment.dto.file.bank.tejarat;

import lombok.Data;

@Data
public class TejaratBankIranianControlDTO {

    private String nationalCode;
    private String accountNumber;
    private Long amount;

}
