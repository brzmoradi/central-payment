package ir.tamin.finance.payment.dto.file.bank.melli;

import lombok.Data;

@Data
public class MelliPaymentDTO {
    private Long amount;
    private String accountNumber;
}
