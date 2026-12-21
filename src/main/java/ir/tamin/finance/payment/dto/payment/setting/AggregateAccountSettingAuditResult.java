package ir.tamin.finance.payment.dto.payment.setting;

import ir.tamin.finance.payment.dto.payment.AggregateTypeResult;
import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import lombok.Data;

@Data
public class AggregateAccountSettingAuditResult {
    private Long id;
    private String accountNumber;
    private String description;
    private String nationalIdentityNumber;
    private PaymentSourceResult paymentSource;
    private AggregateTypeResult aggregateType;
    private Boolean isActive;
}
