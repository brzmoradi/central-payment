package ir.tamin.finance.payment.dto.file.bank.tejarat;

import lombok.Data;

@Data
public class TejaratBankPaymentDTO {
    private String accountNumber;
    private Long amount;
}
