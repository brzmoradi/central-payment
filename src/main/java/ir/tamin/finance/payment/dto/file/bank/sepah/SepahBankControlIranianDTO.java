package ir.tamin.finance.payment.dto.file.bank.sepah;

import lombok.Data;

@Data
public class SepahBankControlIranianDTO {

    private String nationalCode;
    private String accountNumber;
    private Long amount;

}