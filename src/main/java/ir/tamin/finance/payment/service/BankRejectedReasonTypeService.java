package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.RejectedReasonTypeResult;
import ir.tamin.finance.payment.enums.RejectReasonType;

public interface BankRejectedReasonTypeService {

    PagedResult<RejectedReasonTypeResult> getAll();
    RejectedReasonTypeResult get(String key);
    RejectedReasonTypeResult getByName(String key);
    RejectedReasonTypeResult get(RejectReasonType rejectReasonType);
}
