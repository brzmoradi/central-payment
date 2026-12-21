package ir.tamin.finance.payment.dto.returnedpayment;

import ir.tamin.finance.payment.enums.ReturnStatus;

public record ReturnStatusWrapperDTO(ReturnStatus returnStatus , Long sentCount) {
}
