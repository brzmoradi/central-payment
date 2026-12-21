package ir.tamin.finance.payment.rest.dto.aggregateaccount;

import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAggregateAccountSettingRequest {
    private String description;
    @NotNull(message = "create.aggregate.account.setting.bankId.mandatory")
    private Integer bankId;
    @NotNull(message = "create.aggregate.account.setting.title.mandatory")
    private String title;

    @NotNull(message = "create.aggregate.account.setting.national.identity.number.mandatory")
    private String nationalIdentityNumber;
    @NotNull(message = "create.aggregate.account.setting.account.number.mandatory")
    private String accountNumber;
    private PaymentSourceEnum paymentSource;
    @NotNull(message = "create.aggregate.account.setting.system.type.id.mandatory")
    private Integer systemTypeId;
    @NotNull(message = "create.aggregate.account.setting.aggregate.type.mandatory")
    private AggregateType aggregateType;
}
