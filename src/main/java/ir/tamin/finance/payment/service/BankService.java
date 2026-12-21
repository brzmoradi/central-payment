package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.bank.BankCreationCommand;
import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.dto.bank.BankUpdateCommand;
import ir.tamin.finance.payment.entity.BankEntity;
import ir.tamin.finance.payment.enums.BankFileHandleType;

import java.util.Collection;
import java.util.List;

public interface BankService {

    BankResult getBankById(Integer id);

    List<BankResult> getByIds(Collection<Integer> ids);

    BankResult createBank(BankCreationCommand creationCommand);

    BankResult updateBank(Integer id, BankUpdateCommand updateCommand);

    BankResult getBankByCode(String code);

    BankResult updateBankFileHandleType(Integer id, BankFileHandleType bankFileHandleType);

    BankResult findBankByCode(String code);

    BankEntity findBankEntityByCode(String code);

    PagedResult<BankResult> searchBank(PagedCommand pagedCommand);

    PagedResult<BankResult> getActiveBanks(PagedCommand pagedCommand);
}
