package ir.tamin.finance.payment.dto;

import lombok.Data;

@Data
public class PaymentExportDTO {
    private String nationalCode;
    private String accountNumber;
    private String firstName;
    private String lastName;
    private Long amount;
}
