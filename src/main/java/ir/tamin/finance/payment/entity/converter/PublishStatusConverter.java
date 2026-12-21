package ir.tamin.finance.payment.entity.converter;

import ir.tamin.finance.payment.enums.PublishStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class PublishStatusConverter implements AttributeConverter<PublishStatus, Integer> {


    @Override
    public Integer convertToDatabaseColumn(PublishStatus publishStatus) {
        if (publishStatus == null) return null;
        return publishStatus.getValue();
    }

    @Override
    public PublishStatus convertToEntityAttribute(Integer value) {
        return PublishStatus.get(value);
    }
}
