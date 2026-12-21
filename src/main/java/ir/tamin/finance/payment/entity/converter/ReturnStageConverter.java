package ir.tamin.finance.payment.entity.converter;

import ir.tamin.finance.payment.enums.ReturnStage;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ReturnStageConverter implements AttributeConverter<ReturnStage, Integer> {

    @Override
    public Integer convertToDatabaseColumn(ReturnStage returnStage) {
        if (returnStage == null)
            return null;

        return returnStage.getValue();
    }

    @Override
    public ReturnStage convertToEntityAttribute(Integer value) {
        if (value == null)
            return null;

        return ReturnStage.get(value);
    }
}
