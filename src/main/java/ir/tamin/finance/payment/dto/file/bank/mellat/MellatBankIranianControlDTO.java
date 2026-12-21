package ir.tamin.finance.payment.dto.file.bank.mellat;

import lombok.Data;

@Data
public class MellatBankIranianControlDTO {

    private String nationalCode;
    private String accountNumber;
    private Long amount;

}
