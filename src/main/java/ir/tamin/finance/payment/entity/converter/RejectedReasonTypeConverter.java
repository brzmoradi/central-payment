package ir.tamin.finance.payment.entity.converter;

import ir.tamin.finance.payment.enums.RejectReasonType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class RejectedReasonTypeConverter implements AttributeConverter<RejectReasonType, String> {
    @Override
    public String convertToDatabaseColumn(RejectReasonType rejectReasonType) {
        return rejectReasonType.getCode();
    }

    @Override
    public RejectReasonType convertToEntityAttribute(String value) {
        if (null == value) {
            return null;
        }
        return RejectReasonType.get(value);
    }

}
