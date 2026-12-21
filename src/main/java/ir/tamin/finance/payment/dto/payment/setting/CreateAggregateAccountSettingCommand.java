package ir.tamin.finance.payment.dto.payment.setting;

import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import lombok.Data;

@Data
public class CreateAggregateAccountSettingCommand {
    private Integer bankId;
    private String title;
    private String nationalIdentityNumber;
    private String accountNumber;
    private String description;
    private PaymentSourceEnum paymentSource;
    private AggregateType aggregateType;
    private Integer systemTypeId;
}
