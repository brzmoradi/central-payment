package ir.tamin.finance.payment.dto.returning;

public interface ReturnPaymentDetailWithNotHeadProjection {

    Long getMinId();

    Long getMaxId();

    int getTotalCount();
}