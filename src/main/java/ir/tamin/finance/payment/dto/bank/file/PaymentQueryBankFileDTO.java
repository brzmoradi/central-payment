package ir.tamin.finance.payment.dto.bank.file;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentQueryBankFileDTO {
    private Long id;
    private String nationalCode;
    private String accountNumber;
    private String firstName;
    private String lastName;
    private Long amount;
    private Integer periodPersianMonthDate;
    private Integer alphabetCode;
    private String pensionerNumber;
    private String branchCode;
    private String nationalityCode;
}
