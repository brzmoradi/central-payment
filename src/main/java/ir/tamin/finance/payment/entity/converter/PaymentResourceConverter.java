package ir.tamin.finance.payment.entity.converter;

import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class PaymentResourceConverter implements AttributeConverter<PaymentSourceEnum, Integer> {
    @Override
    public Integer convertToDatabaseColumn(PaymentSourceEnum paymentSourceEnum) {
        if (paymentSourceEnum == null) return null;
        return paymentSourceEnum.getValue();
    }

    @Override
    public PaymentSourceEnum convertToEntityAttribute(Integer value) {
        return PaymentSourceEnum.find(value);
    }
}
