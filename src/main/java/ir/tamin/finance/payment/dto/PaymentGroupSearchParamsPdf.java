package ir.tamin.finance.payment.dto;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class PaymentGroupSearchParamsPdf {
    private LocalDate fromDate;
    private LocalDate toDate;
    private SystemTypeEnum systemType;
    private LocalDate chequeFromDate;
    private LocalDate chequeToDate;
    private String accountNumber;
}
