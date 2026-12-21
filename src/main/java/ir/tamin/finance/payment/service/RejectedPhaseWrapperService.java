package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.RejectPhaseResult;
import ir.tamin.finance.payment.enums.ReturnStage;

public interface RejectedPhaseWrapperService {

    PagedResult<RejectPhaseResult> getAll();

    RejectPhaseResult get(ReturnStage returnStage);

}
