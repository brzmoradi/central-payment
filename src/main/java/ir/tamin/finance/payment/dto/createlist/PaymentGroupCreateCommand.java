package ir.tamin.finance.payment.dto.createlist;


import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import lombok.Data;

import java.util.List;

@Data
public class PaymentGroupCreateCommand {
    private String description;
    private String title;
    private List<Integer> branchIds;
    private List<Integer> subSystemIds;
    private List<Integer> bankIds;
    private List<Integer> alphabetCodes;
    private Integer fromPersianDate;
    private Integer toPersianDate;
    private PaymentMode paymentMode;
    private PaymentSourceEnum paymentSource;
    private AggregateType  aggregateType;
    private Long aggregateAccountSettingId;
    private AmountLimitationCommand amountLimitation;
}
