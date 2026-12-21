package ir.tamin.finance.payment.dto.payment;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class CalculatePaymentGroupForPaymentFileResult {
    private Long count;
    private Long sumAmount;
    private Integer calculatePaymentGroupPersianDate;
}
