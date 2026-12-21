package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RequiredArgsConstructor
@Getter
public enum RejectionStatus {
    PENDING(0, "در انتظار"),
    APPROVED(1, "تایید شده"),
    REJECTED(2, "رد شده");

    private final Integer value;
    private final String title;

    private final static Map<Integer, RejectionStatus> CACHE =
            Stream.of(RejectionStatus.values())
                    .collect(Collectors.toMap(RejectionStatus::getValue, Function.identity()));

    public static RejectionStatus get(Integer value) {
        return CACHE.get(value);
    }
}
