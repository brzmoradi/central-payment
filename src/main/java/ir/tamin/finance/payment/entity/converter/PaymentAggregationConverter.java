package ir.tamin.finance.payment.entity.converter;

import ir.tamin.finance.payment.enums.AggregateType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class PaymentAggregationConverter implements AttributeConverter<AggregateType, Integer> {
    @Override
    public Integer convertToDatabaseColumn(AggregateType paymentAggregationType) {
        if (paymentAggregationType == null) return null;
        return paymentAggregationType.getValue();
    }

    @Override
    public AggregateType convertToEntityAttribute(Integer value) {
        return AggregateType.getOrGetAsDefaultIndividual(value);
    }
}
