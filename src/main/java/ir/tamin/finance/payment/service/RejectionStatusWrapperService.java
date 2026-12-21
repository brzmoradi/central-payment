package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.RejectionStatusResult;
import ir.tamin.finance.payment.enums.RejectionStatus;

public interface RejectionStatusWrapperService {

    PagedResult<RejectionStatusResult> getRejectionStatus();

    RejectionStatusResult get(RejectionStatus rejectionStatus);
}
