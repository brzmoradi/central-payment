package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.bank.BankBaseInfoResult;

public interface BankBaseInfoService {
    PagedResult<BankBaseInfoResult> getAll();
}
