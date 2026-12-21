package ir.tamin.finance.payment.entity.converter;

import ir.tamin.finance.payment.enums.ExecutionStatusEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ExecutionStatusConverter implements AttributeConverter<ExecutionStatusEnum, Integer> {

    @Override
    public Integer convertToDatabaseColumn(ExecutionStatusEnum attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getValue();
    }

    @Override
    public ExecutionStatusEnum convertToEntityAttribute(Integer dbData) {
        return ExecutionStatusEnum.get(dbData);
    }
}
