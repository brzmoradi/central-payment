package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.bank.file.BankFileHandleTypeResult;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.service.BankFileHandleTypeService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class BankFileHandleTypeServiceImpl implements BankFileHandleTypeService {

    private final MessageResourceHelper messageResourceHelper;

    @Override
    public BankFileHandleTypeResult get(BankFileHandleType bankFileHandleType) {
        return new BankFileHandleTypeResult(bankFileHandleType.name(),
                messageResourceHelper.getMessage(bankFileHandleType.getDeclaringClass().getName() + "." + bankFileHandleType.name())
        );
    }

    @Override
    public PagedResult<BankFileHandleTypeResult> getAll() {
        return PagedResult.<BankFileHandleTypeResult>builder()
                .list(Stream.of(BankFileHandleType.values()).map(this::get).toList())
                .total(BankFileHandleType.values().length)
                .build();
    }
}
