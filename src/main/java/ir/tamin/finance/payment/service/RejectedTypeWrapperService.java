package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.RejectTypeResult;
import ir.tamin.finance.payment.enums.RejectType;

public interface RejectedTypeWrapperService {

    PagedResult<RejectTypeResult> getAll();

    RejectTypeResult get(RejectType rejectType);

}
