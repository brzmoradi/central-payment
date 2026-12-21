package ir.tamin.finance.payment.repository.payment;

import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.NumberPath;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.springframework.stereotype.Component;

@Component
public class CommonPaymentTableResolver implements PaymentTableResolver<PaymentEntity> {

    private final QPaymentEntity payment = QPaymentEntity.paymentEntity;

    @Override
    public EntityPathBase<PaymentEntity> table() {
        return payment;
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return null;
    }

    @Override
    public NumberPath<Long> id() {
        return payment.id;
    }

    @Override
    public QPaymentEntity superPaymentTable() {
        return payment;
    }

    @Override
    public Class<PaymentEntity> getEntityType() {
        return PaymentEntity.class;
    }
}
