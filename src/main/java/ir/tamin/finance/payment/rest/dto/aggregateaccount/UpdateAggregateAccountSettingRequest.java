package ir.tamin.finance.payment.rest.dto.aggregateaccount;

import ir.tamin.finance.payment.enums.AggregateType;
import lombok.Data;

@Data
public class UpdateAggregateAccountSettingRequest {
    private String title;
    private String titleEn;
    private String description;
    private String accountNumber;
    private AggregateType aggregateType;
    private Boolean active;
}
