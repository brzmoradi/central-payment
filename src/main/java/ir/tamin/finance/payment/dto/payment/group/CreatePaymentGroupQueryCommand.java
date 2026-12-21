package ir.tamin.finance.payment.dto.payment.group;

import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePaymentGroupQueryCommand {
    private String description;
    private String title;
    private Integer systemId;
    private Integer bankId;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private Long paymentCount;
    private Long paymentSum;
    private PaymentMode paymentMode;
    private PaymentSourceEnum paymentSource;
    private Long aggregateAccountSettingId;
    private AggregateType paymentAggregationType;
}
