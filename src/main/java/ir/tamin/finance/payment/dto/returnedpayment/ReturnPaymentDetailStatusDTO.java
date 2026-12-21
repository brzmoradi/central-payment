package ir.tamin.finance.payment.dto.returnedpayment;

import ir.tamin.finance.payment.enums.PublishStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReturnPaymentDetailStatusDTO {
    private PublishStatus status;
    private Long count;
}
