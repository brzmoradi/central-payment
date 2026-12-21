package ir.tamin.finance.payment.dto.payment.setting;

import ir.tamin.finance.payment.enums.AggregateType;
import lombok.Data;

@Data
public class UpdateAggregateAccountSettingCommand {
    private String title;
    private String accountNumber;
    private String description;
    private AggregateType aggregateType;
    private String nationalIdentityNumber;
    private Boolean active;
}
