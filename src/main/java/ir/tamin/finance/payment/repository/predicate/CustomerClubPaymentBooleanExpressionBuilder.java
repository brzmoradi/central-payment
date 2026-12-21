package ir.tamin.finance.payment.repository.predicate;

import ir.tamin.finance.payment.entity.QCustomerClubPaymentEntity;

public class CustomerClubPaymentBooleanExpressionBuilder extends PaymentBooleanExpressionBuilder<CustomerClubPaymentBooleanExpressionBuilder> {

    private final QCustomerClubPaymentEntity queryEntity;

    protected CustomerClubPaymentBooleanExpressionBuilder(QCustomerClubPaymentEntity queryEntity, Integer systemId) {
        super(queryEntity._super, systemId);
        this.queryEntity = queryEntity;
    }

    public CustomerClubPaymentBooleanExpressionBuilder applicationType(Integer applicationType) {
        if (applicationType != null) {
            and(queryEntity.applicationType.eq(applicationType));
        }
        return self();
    }

    public CustomerClubPaymentBooleanExpressionBuilder firstName(String firstName) {
        if (firstName != null) {
            and(queryEntity.firstName.like(firstName));
        }
        return self();
    }

    public CustomerClubPaymentBooleanExpressionBuilder lastName(String firstName) {
        if (firstName != null) {
            and(queryEntity.lastName.like(firstName));
        }
        return self();
    }


    public CustomerClubPaymentBooleanExpressionBuilder storeId(String storeId) {
        if (storeId != null) {
            and(queryEntity.storeId.eq(storeId));
        }
        return self();
    }

    public CustomerClubPaymentBooleanExpressionBuilder nationalCode(String nationalCode) {
        if (nationalCode != null) {
            and(queryEntity.nationalCode.eq(nationalCode));
        }
        return self();
    }

    public static CustomerClubPaymentBooleanExpressionBuilder from(Integer systemId) {
        QCustomerClubPaymentEntity customerClubPaymentEntity = QCustomerClubPaymentEntity.customerClubPaymentEntity;
        return new CustomerClubPaymentBooleanExpressionBuilder(customerClubPaymentEntity, systemId);
    }
}
