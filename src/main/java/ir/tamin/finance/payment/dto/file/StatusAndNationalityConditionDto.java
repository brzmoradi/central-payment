package ir.tamin.finance.payment.dto.file;

import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatusAndNationalityConditionDto {
    private List<PaymentStatus> lastStatusIn;
    private List<PaymentStatus> lastStatusNotIn;
    private NationalityEnum nationality;
    private boolean paymentAggregateAccount;
}
