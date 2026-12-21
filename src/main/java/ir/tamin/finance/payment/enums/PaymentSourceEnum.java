package ir.tamin.finance.payment.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum PaymentSourceEnum {
    MARTYRS_FOUNDATION(3),
    BANK(2);

    private final Integer value;

    PaymentSourceEnum(Integer value) {
        this.value = value;
    }

    private final static Map<Integer, PaymentSourceEnum> cache =
            Stream.of(values()).collect(Collectors.toMap(PaymentSourceEnum::getValue, Function.identity()));


    public static PaymentSourceEnum getOrDefaultAsBank(PaymentSourceEnum paymentSource) {
        return paymentSource != null ? paymentSource : BANK;
    }


    public static PaymentSourceEnum getOrDefaultAsBank(Integer paymentSource) {
        return paymentSource != null ? find(paymentSource) : BANK;
    }

    public static PaymentSourceEnum find(Integer value) {
        return cache.get(value);
    }
}
