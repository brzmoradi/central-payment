package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.bank.BankCreationCommand;
import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.dto.bank.BankUpdateCommand;
import ir.tamin.finance.payment.entity.BankEntity;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.exception.BusinessException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.BankMapper;
import ir.tamin.finance.payment.repository.BankRepository;
import ir.tamin.finance.payment.service.BankService;
import ir.tamin.finance.payment.util.SpecificationBuilderHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BankServiceImpl implements BankService {

    private final BankRepository bankRepository;
    private final BankMapper bankMapper;

    @Override
    @Cacheable(value = CacheKeyConstants.BANK_CACHE_NAME, key = "#p0")
    public BankResult getBankById(Integer id) {
        return bankRepository.findById(id)
                .map(bankMapper::toResult)
                .orElseThrow(() -> new NotFoundException("bank.not.found"));
    }

    @Override
    public List<BankResult> getByIds(Collection<Integer> ids) {
        return bankRepository.findAllById(ids).stream().map(bankMapper::toResult).toList();
    }

    @Override
    public BankResult createBank(BankCreationCommand command) {
        BankEntity entity = bankMapper.toEntity(command);
        BankEntity save = bankRepository.save(entity);
        return bankMapper.toResult(save);
    }

    @Caching(evict = {
            @CacheEvict(value = CacheKeyConstants.BANK_CACHE_NAME, key = "#id"),
            @CacheEvict(value = CacheKeyConstants.BANK_CODE_CACHE_NAME, key = "#result.code")
    })
    @Override
    public BankResult updateBank(Integer id, BankUpdateCommand bankUpdateCommand) {
        if (bankUpdateCommand == null || id == null) {
            throw new BusinessException("bank.not.found");
        }
        BankEntity bankEntity = bankRepository.findById(id).orElseThrow(() -> new BusinessException("bank.not.found"));

        Optional.ofNullable(bankUpdateCommand.code()).ifPresent(bankEntity::setCode);
        Optional.ofNullable(bankUpdateCommand.title()).ifPresent(bankEntity::setTitle);
        Optional.ofNullable(bankUpdateCommand.titleEn()).ifPresent(bankEntity::setTitleEn);
        return bankMapper.toResult(bankRepository.save(bankEntity));
    }

    @Cacheable(value = CacheKeyConstants.BANK_CODE_CACHE_NAME, key = "#code")
    @Override
    public BankResult getBankByCode(String code) {
        return bankRepository.findByCode(code)
                .map(bankMapper::toResult)
                .orElseThrow(() -> new NotFoundException("bank.code.not.found"));
    }

    @Override
    @Transactional
    public BankResult updateBankFileHandleType(Integer id, BankFileHandleType bankFileHandleType) {
        if (bankFileHandleType == null) {
            throw new NotFoundException("bank.file.handle.type.mandatory");
        }
        BankEntity bankEntity = bankRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("bank.not.found"));
        bankEntity.setBankFileHandleType(bankFileHandleType);
        return bankMapper.toResult(bankRepository.save(bankEntity));
    }

    @Cacheable(
            value = CacheKeyConstants.BANK_CODE_CACHE_NAME,
            key = "#code != null ? #code : 'NULL_CODE'",
            unless = "#result == null"
    )
    @Override
    public BankResult findBankByCode(String code) {
        if (code == null) {
            return null; // skip caching if code is null
        }
        return bankRepository.findByCode(code)
                .map(bankMapper::toResult)
                .orElse(null);
    }


    @Cacheable(
            value = CacheKeyConstants.BANK_ENTITY_CODE_CACHE_NAME,
            key = "#code != null ? #code : 'NULL_CODE'",
            unless = "#result == null"
    )
    @Override
    public BankEntity findBankEntityByCode(String code) {
        if (code == null) {
            return null;
        }
        return bankRepository.findByCode(code)
                .orElse(null);
    }

    @Override
    public PagedResult<BankResult> searchBank(PagedCommand pagedCommand) {
        var specification = SpecificationBuilderHelper.<BankEntity>buildSpecification(pagedCommand.filter());
        var pageRequest = SpecificationBuilderHelper.buildPageRequest(pagedCommand.sort(), pagedCommand.pageRequest());
        Page<BankEntity> pagedEntities = bankRepository.findAll(specification, pageRequest);
        return PagedResult
                .<BankResult>builder()
                .list(pagedEntities.getContent().stream().map(bankMapper::toResult).toList())
                .total(pagedEntities.getTotalElements())
                .build();
    }

    @Override
    public PagedResult<BankResult> getActiveBanks(PagedCommand pagedCommand) {
        var specification = SpecificationBuilderHelper.<BankEntity>buildSpecification(pagedCommand.filter())
                .and((root, query, cb) -> cb.equal(root.get("isActive"), true));
        var pageRequest = SpecificationBuilderHelper.buildPageRequest(pagedCommand.sort(), pagedCommand.pageRequest());
        Page<BankEntity> pagedEntities = bankRepository.findAll(specification, pageRequest);
        return PagedResult
                .<BankResult>builder()
                .list(pagedEntities.getContent()
                        .stream().map(bankMapper::toResult)
                        .toList())
                .total(pagedEntities.getTotalElements())
                .build();
    }
}
