package ir.tamin.finance.payment.dto.createlist;

import lombok.Data;

@Data
public class AmountLimitationCommand {
    private Long minAmountLimit;
    private Long maxAmountLimit;
}