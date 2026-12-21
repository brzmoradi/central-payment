package ir.tamin.finance.payment.mapper;

import org.springframework.stereotype.Component;

@Component
public class NullToEmptyStringMapper {

    public String map(String value) {
        return value == null ? "" : value;
    }
    public String map(Long value) {
        return value == null ? "" : value.toString();
    }

    public String map(Enum<?> value) {
        return value == null ? "" : value.name();
    }
}
