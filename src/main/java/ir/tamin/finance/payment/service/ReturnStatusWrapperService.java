package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.returnedpayment.ReturnStatusResult;
import ir.tamin.finance.payment.enums.ReturnStatus;

public interface ReturnStatusWrapperService {

    ReturnStatusResult get(ReturnStatus returnStatus);

    PagedResult<ReturnStatusResult> getAll();
}
