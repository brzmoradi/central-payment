package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum ReturnType {
    RECEIVED(1, "دریافت شده"),
    GL_VERIFIED(2, "سیستم حسابداری"),
    PAID(3, "پرداخت شده"),
    REJECT(4, "رد شده");

    private final Integer code;
    private final String persianTitle;

    private final static Map<Integer, ReturnType> CACHE =
            Stream.of(ReturnType.values())
                    .collect(Collectors.toMap(ReturnType::getCode, Function.identity()));

    public static ReturnType get(Integer value) {
        return CACHE.get(value);
    }

}
