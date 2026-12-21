package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum ExecutionStatusEnum {

    SUCCESS(1),
    FAILED(0);

    private final Integer value;

    private final static Map<Integer, ExecutionStatusEnum> CACHE =
            Stream.of(ExecutionStatusEnum.values()).collect(Collectors.toMap(ExecutionStatusEnum::getValue, Function.identity()));

    public static ExecutionStatusEnum get(Integer value) {
        return CACHE.getOrDefault(value, null);
    }

}
