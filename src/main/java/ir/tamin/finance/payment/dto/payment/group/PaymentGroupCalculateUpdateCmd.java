package ir.tamin.finance.payment.dto.payment.group;

import lombok.Data;

@Data
public class PaymentGroupCalculateUpdateCmd {
    private Long count;
    private Long sumAmount;
}
