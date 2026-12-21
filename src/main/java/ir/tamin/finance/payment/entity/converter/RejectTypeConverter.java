package ir.tamin.finance.payment.entity.converter;

import ir.tamin.finance.payment.enums.RejectType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class RejectTypeConverter implements AttributeConverter<RejectType, Integer> {

    @Override
    public Integer convertToDatabaseColumn(RejectType rejectType) {
        return rejectType.getValue();
    }

    @Override
    public RejectType convertToEntityAttribute(Integer value) {
        if (null == value) {
            return null;
        }
        return RejectType.get(value);
    }
}
