package ir.tamin.finance.payment.entity.converter;

import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.enums.RejectionStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class RejectionStatusConverter implements AttributeConverter<RejectionStatus, Integer> {
    @Override
    public Integer convertToDatabaseColumn(RejectionStatus rejectReasonType) {
        return rejectReasonType.getValue();
    }

    @Override
    public RejectionStatus convertToEntityAttribute(Integer value) {
        if (null == value) {
            return null;
        }
        return RejectionStatus.get(value);
    }

}
