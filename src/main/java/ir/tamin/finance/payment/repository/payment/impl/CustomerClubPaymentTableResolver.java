package ir.tamin.finance.payment.repository.payment.impl;

import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.NumberPath;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.entity.QCustomerClubPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolver;
import org.springframework.stereotype.Component;

@Component
public class CustomerClubPaymentTableResolver implements PaymentTableResolver<CustomerClubPaymentEntity> {

    QCustomerClubPaymentEntity customerClubPaymentEntity = QCustomerClubPaymentEntity.customerClubPaymentEntity;

    @Override
    public EntityPathBase<CustomerClubPaymentEntity> table() {
        return customerClubPaymentEntity;
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }

    @Override
    public NumberPath<Long> id() {
        return customerClubPaymentEntity.id;
    }

    @Override
    public QPaymentEntity superPaymentTable() {
        return customerClubPaymentEntity._super;
    }

    @Override
    public Class<CustomerClubPaymentEntity> getEntityType() {
        return CustomerClubPaymentEntity.class;
    }
}
