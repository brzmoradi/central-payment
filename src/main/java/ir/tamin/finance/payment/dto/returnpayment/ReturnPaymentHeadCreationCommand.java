package ir.tamin.finance.payment.dto.returnpayment;

import ir.tamin.finance.payment.enums.ReturnType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReturnPaymentHeadCreationCommand {
    private ReturnType returnType;
    private Integer systemTypeId;
    private Long countDetail;
    private Long paymentGroupId;
}
