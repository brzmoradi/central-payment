package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.AccountTypeWrapperResult;
import ir.tamin.finance.payment.enums.AccountType;
import ir.tamin.finance.payment.service.AccountTypeWrapperService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountTypeWrapperServiceImpl implements AccountTypeWrapperService {

    private final MessageResourceHelper messageResourceHelper;


    @Override
    @Cacheable(value = CacheKeyConstants.ACCOUNT_TYPE_CACHE_NAME , key = "#accountType.name()")
    public AccountTypeWrapperResult get(AccountType accountType) {
        return new AccountTypeWrapperResult(accountType, messageResourceHelper.getMessage(accountType.getDeclaringClass().getName() + "." + accountType.name()));
    }

    @Override
    @Cacheable(CacheKeyConstants.ACCOUNT_TYPE_ALL_CACHE_NAME)
    public PagedResult<AccountTypeWrapperResult> getAll() {
        List<AccountTypeWrapperResult> result = new LinkedList<>();
        for (AccountType accountType : AccountType.values()) {
            result.add(get(accountType));
        }
        return PagedResult.<AccountTypeWrapperResult>builder()
                .total(AccountType.values().length)
                .list(result)
                .build();
    }
}
