package ir.tamin.finance.payment.dto.payment.setting;

import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.dto.payment.AggregateTypeResult;
import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.enums.AggregateType;
import lombok.Data;

@Data
public class AggregateAccountSettingResult {
    private Long id;
    private String accountNumber;
    private String title;
    private String nationalIdentityNumber;
    private String description;
    private BankResult bank;
    private PaymentSourceResult paymentSource;
    private SystemTypeResult systemType;
    private AggregateTypeResult aggregateType;
    private AggregateType aggregateTypeEnum;
    private Boolean isActive;
    private String aggregateTitle;
}
