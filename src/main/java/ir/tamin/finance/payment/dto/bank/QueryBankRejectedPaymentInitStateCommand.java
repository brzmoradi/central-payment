package ir.tamin.finance.payment.dto.bank;

import lombok.Data;

@Data
public class QueryBankRejectedPaymentInitStateCommand {
    private Long effectivePersianDate;
    private Integer periodPersianMonthDate;
    private Integer subSystemTypeId;
    private String fileContent;
}
