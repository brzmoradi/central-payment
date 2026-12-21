package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.bank.BankBaseInfoResult;
import ir.tamin.finance.payment.entity.base.BankBaseInfoEntity;
import ir.tamin.finance.payment.mapper.BankBaseMapper;
import ir.tamin.finance.payment.repository.BankBaseInfoRepository;
import ir.tamin.finance.payment.service.BankBaseInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BankBaseInfoServiceImpl implements BankBaseInfoService {

    private final BankBaseMapper bankBaseMapper;
    private final BankBaseInfoRepository bankBaseInfoRepository;

    @Override
    public PagedResult<BankBaseInfoResult> getAll() {
        Iterable<BankBaseInfoEntity> all = bankBaseInfoRepository.findAll();
        List<BankBaseInfoResult> results = new LinkedList<>();
        for (BankBaseInfoEntity entity : all) {
            results.add(bankBaseMapper.toResult(entity));
        }
        return PagedResult.<BankBaseInfoResult>builder().list(results)
                .total(results.size())
                .build();
    }
}
