package ir.tamin.finance.payment.dto.notify;

import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.enums.NotifyStatus;
import ir.tamin.finance.payment.enums.NotifyType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NotifyActionResult {

    private Long id;
    private PaymentGroupResult paymentGroup;
    private SystemTypeResult systemType;
    private NotifyType notifyTypeEnum;
    private NotifyStatusResult notifyStatus;
    private NotifyTypeResult notifyType;
    private NotifyStatus notifyStatusEnum;
    private Integer totalMatched;
    private Integer totalSent;
    private Integer totalFailed;
    private Integer lastCursorId;
    private String errorMessage;
    private Integer retryCount;
    private LocalDateTime FinishedAt;
}
