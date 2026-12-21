package ir.tamin.finance.payment.rest.dto.payment.list;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class CreatePensionPaymentListRequest extends CreatePaymentListRequest {
    private Boolean coworker;
    private Integer postponeStartPaymentPersianMonthDate;
    private Integer postponeEndPaymentPersianMonthDate;
}
