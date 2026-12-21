package ir.tamin.finance.payment.dto.notify;

import ir.tamin.finance.payment.enums.NotifyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CreateNotifyActionCommand {

    private Long paymentGroupId;
    private Long systemTypeId;
    private Integer totalMatched;
    private NotifyType notifyType;
}
