package ir.tamin.finance.payment.repository.predicate;

import ir.tamin.finance.payment.entity.QPensionPaymentEntity;

import java.util.Objects;

public class PensionPaymentBooleanExpressionBuilder extends PaymentBooleanExpressionBuilder<PensionPaymentBooleanExpressionBuilder> {

    private final QPensionPaymentEntity queryEntity;

    private PensionPaymentBooleanExpressionBuilder(QPensionPaymentEntity queryEntity, Integer systemId) {
        super(queryEntity._super, systemId);
        this.queryEntity = queryEntity;
    }

    public PensionPaymentBooleanExpressionBuilder coworker(Boolean coWorker) {
        if (coWorker != null) {
            and(queryEntity.coworker.eq(coWorker));
        }
        return self();
    }

    public PensionPaymentBooleanExpressionBuilder postponeStartPersianMonthDate(Integer postponePersianMonthStartDate) {
        if (postponePersianMonthStartDate!=null){
            and(queryEntity.postponePaymentPersianMonthDate.goe(postponePersianMonthStartDate));
        }
        return self();
    }


    public PensionPaymentBooleanExpressionBuilder postponeEndPersianMonthDate(Integer postponePersianMonthEndDate) {
        if (postponePersianMonthEndDate!=null){
            and(queryEntity.postponePaymentPersianMonthDate.loe(postponePersianMonthEndDate));
        }
        return self();
    }

    public PensionPaymentBooleanExpressionBuilder pensionerNumber(String pensionNumber) {
        if (Objects.nonNull(pensionNumber)) {
            and(queryEntity.pensionerNumber.eq(pensionNumber));
        }
        return self();
    }

    public static PensionPaymentBooleanExpressionBuilder from(Integer systemId) {
        QPensionPaymentEntity qPensionPaymentEntity = QPensionPaymentEntity.pensionPaymentEntity;
        return new PensionPaymentBooleanExpressionBuilder(qPensionPaymentEntity, systemId);
    }

}
