package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum PublishStatus {
    INIT(0),
    PENDING(1),
    PROCESSING(2),
    SENT(3),
    FAILED(4);

    private final Integer value;

    private final static Map<Integer, PublishStatus> CACHE =
            Stream.of(PublishStatus.values())
                    .collect(Collectors.toMap(PublishStatus::getValue, Function.identity()));

    public static PublishStatus get(Integer value) {
        return CACHE.get(value);
    }
}
