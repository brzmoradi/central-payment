package ir.tamin.finance.payment.dto;

import ir.tamin.finance.payment.dto.payment.NationalityResult;


public record NationalityPaymentGroupResult(Long count, Long paymentGroupId, NationalityResult nationality) {
}
