package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Getter
public enum PaymentGroupStatus {
    INIT(ReturnStage.BEFORE_CHEQUE_ISSUED),
    SENT_TO_SYSTEM(ReturnStage.BEFORE_CHEQUE_ISSUED),
    SYSTEM_VERIFIED(ReturnStage.BEFORE_CHEQUE_ISSUED),
    FIRST_SIGNED(null),
    SECOND_SIGNED(null),
    CHEQUE_ISSUE(ReturnStage.AFTER_CHEQUE_ISSUED),
    PAID(ReturnStage.AFTER_CHEQUE_ISSUED),
    DOCUMENT_ISSUED(ReturnStage.AFTER_CHEQUE_ISSUED);

    private final ReturnStage returnStage;


    private static final Map<ReturnStage, List<PaymentGroupStatus>> CACHE =
            Arrays.stream(values())
                    .filter(s -> s.getReturnStage() != null)
                    .collect(Collectors.groupingBy(PaymentGroupStatus::getReturnStage));


    public static List<PaymentGroupStatus> getReturnStage(ReturnStage chequePhase) {
        return CACHE.get(chequePhase);
    }

}
