package ir.tamin.finance.payment.enums;

import ir.tamin.finance.payment.constant.NationalityConstant;
import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum NationalityEnum {
    IRANIAN(NationalityConstant.IRANIAN),
    FOREIGN(NationalityConstant.FOREIGN);

    private final String value;

    NationalityEnum(String value) {
        this.value = value;
    }

    private final static Map<String, NationalityEnum> cache = Stream.of(NationalityEnum.values())
            .collect(Collectors.toMap(NationalityEnum::getValue, Function.identity()));


    public static NationalityEnum get(String value) {
        NationalityEnum nationalityEnum = cache.get(value);
        if (nationalityEnum != null) {
            return nationalityEnum;
        }
        return FOREIGN;
    }

    public static NationalityEnum getOrNull(String value) {
        return cache.get(value);
    }


}
