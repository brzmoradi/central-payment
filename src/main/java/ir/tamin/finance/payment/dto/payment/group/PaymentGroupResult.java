package ir.tamin.finance.payment.dto.payment.group;

import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.dto.payment.ChequeResult;
import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PaymentGroupResult {
    private Long id;
    private String title;
    private String description;
    private SystemTypeResult system;
    private BankResult bank;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Long paymentCount;
    private Long paymentSum;
    private PaymentSourceResult paymentSource;
    private PaymentSourceEnum paymentSourceEnum;
    private PaymentGroupStatus lastStatusEnum;
    private String lastStatus;
    private String paymentMode;
    private PaymentMode paymentModeEnum;
    private ChequeResult cheque;
    private String createdBy;
    private LocalDateTime createdDate;
    private AggregateAccountSettingResult aggregateAccountSetting;
    private AggregateType paymentAggregationType;
}
