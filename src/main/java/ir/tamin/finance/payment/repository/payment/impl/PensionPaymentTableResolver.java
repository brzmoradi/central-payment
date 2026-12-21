package ir.tamin.finance.payment.repository.payment.impl;

import com.querydsl.core.types.dsl.BooleanPath;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.core.types.dsl.StringPath;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolver;
import org.springframework.stereotype.Component;

@Component
public class PensionPaymentTableResolver implements PaymentTableResolver<PensionPaymentEntity> {

    private final QPensionPaymentEntity pensionPaymentEntity = QPensionPaymentEntity.pensionPaymentEntity;

    @Override
    public EntityPathBase<PensionPaymentEntity> table() {
        return pensionPaymentEntity;
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }

    @Override
    public NumberPath<Long> id() {
        return pensionPaymentEntity.id;
    }

    @Override
    public QPaymentEntity superPaymentTable() {
        return pensionPaymentEntity._super;
    }

    public BooleanPath coworker() {
        return pensionPaymentEntity.coworker;
    }

    public StringPath pensionerNumber() {
        return pensionPaymentEntity.pensionerNumber;
    }

    @Override
    public Class<PensionPaymentEntity> getEntityType() {
        return PensionPaymentEntity.class;
    }
}
