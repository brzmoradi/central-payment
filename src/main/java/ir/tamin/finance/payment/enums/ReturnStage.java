package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RequiredArgsConstructor
@Getter
public enum ReturnStage {

    BEFORE_CHEQUE_ISSUED(0, "قبل از صدور چک"),
    AFTER_CHEQUE_ISSUED(1, "بعد از صدور چک");

    private final Integer value;
    private final String title;

    private static final Map<Integer, ReturnStage> cache =
            Stream.of(ReturnStage.values())
                    .collect(Collectors.toMap(ReturnStage::getValue, Function.identity()));

    public static ReturnStage get(Integer value) {
        return cache.get(value);
    }
}
