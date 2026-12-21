package ir.tamin.finance.payment.dto.file.bank.mellat;

import lombok.Data;

@Data
public class MellatPaymentDTO {
    private String accountNumber;
    private Long amount;
}
