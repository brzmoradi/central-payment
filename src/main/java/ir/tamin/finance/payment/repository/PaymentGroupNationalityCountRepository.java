package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;

import java.util.List;

public interface PaymentGroupNationalityCountRepository {

    Long count(Long paymentGroupId, NationalityEnum nationality  , List<PaymentStatus> paymentStatusIn , List<PaymentStatus> paymentStatusNotIn);

}
