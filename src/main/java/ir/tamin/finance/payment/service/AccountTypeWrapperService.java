package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.AccountTypeWrapperResult;
import ir.tamin.finance.payment.enums.AccountType;

public interface AccountTypeWrapperService {

    AccountTypeWrapperResult get(AccountType accountType);

    PagedResult<AccountTypeWrapperResult> getAll();
}
