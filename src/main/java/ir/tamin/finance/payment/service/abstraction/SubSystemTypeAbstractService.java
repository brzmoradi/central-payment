package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeGetAllResult;

public interface SubSystemTypeAbstractService {

    PagedResult<SubSystemTypeGetAllResult> find(PagedCommand pagedCommand);

}
