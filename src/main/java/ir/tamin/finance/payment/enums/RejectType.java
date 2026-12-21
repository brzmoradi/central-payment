package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum RejectType {
    INTERNAL_SYSTEM(1, "سیستم دفتر کل", PaymentStatus.SYSTEM_NOT_VERIFIED),
    BANK(2, "بانک" , PaymentStatus.BANK_REJECTED),
    ORIGIN_SYSTEM(3, "سامانه مبدا", PaymentStatus.ORIGIN_SYSTEM_REJECTED);

    private final Integer value;
    private final String persianTitle;
    private final PaymentStatus paymentStatus;

    private final static Map<Integer, RejectType> CACHE =
            Stream.of(RejectType.values()).collect(Collectors.toMap(RejectType::getValue, Function.identity()));

    public static RejectType get(Integer value) {
        return CACHE.get(value);
    }
}
