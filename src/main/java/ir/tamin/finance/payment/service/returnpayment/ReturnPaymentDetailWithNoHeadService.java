package ir.tamin.finance.payment.service.returnpayment;

import ir.tamin.finance.payment.dto.returning.ReturnPaymentDetailWithNotHeadProjection;

public interface ReturnPaymentDetailWithNoHeadService {
    ReturnPaymentDetailWithNotHeadProjection getReturnPaymentDetailWithNotHead(Integer systemTypeId);
    int updateReturnPaymentDetail(Long headId,
                                  Integer systemTypeId,
                                  Long minId,
                                  Long maxId);
}
