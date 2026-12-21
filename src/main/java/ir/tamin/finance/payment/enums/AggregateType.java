package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RequiredArgsConstructor
@Getter
public enum AggregateType {
    INDIVIDUAL(1),
    AGGREGATED(2);

    private final Integer value;

    private static final Map<Integer, AggregateType> cache =
            Stream.of(values())
                    .collect(Collectors.toMap(AggregateType::getValue, Function.identity()));


    public static AggregateType getOrGetAsDefaultIndividual(Integer value) {
        return cache.getOrDefault(value, INDIVIDUAL);
    }

    public static AggregateType get(Integer value) {
        return cache.get(value);
    }
}
