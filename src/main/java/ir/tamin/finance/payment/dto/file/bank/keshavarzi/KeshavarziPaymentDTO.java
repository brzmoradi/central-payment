package ir.tamin.finance.payment.dto.file.bank.keshavarzi;

import lombok.Data;

@Data
public class KeshavarziPaymentDTO {
    private String accountNumber;
    private Long amount;
}
