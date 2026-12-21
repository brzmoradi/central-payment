package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.returnedpayment.ReturnTypeResult;
import ir.tamin.finance.payment.enums.ReturnType;

public interface ReturnTypeWrapperService {
    ReturnTypeResult get(ReturnType returnType);

    PagedResult<ReturnTypeResult> getAll();
}
