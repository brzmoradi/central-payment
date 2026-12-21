package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.bank.file.BankFileHandleTypeResult;
import ir.tamin.finance.payment.enums.BankFileHandleType;

public interface BankFileHandleTypeService {

    BankFileHandleTypeResult get(BankFileHandleType bankFileHandleType);

    PagedResult<BankFileHandleTypeResult> getAll();

}
