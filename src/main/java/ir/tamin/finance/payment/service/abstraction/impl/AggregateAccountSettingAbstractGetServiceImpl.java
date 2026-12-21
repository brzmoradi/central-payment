package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.AggregateAccountSettingMapper;
import ir.tamin.finance.payment.repository.AggregateAccountSettingRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.AggregateAccountSettingAbstractGetService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class AggregateAccountSettingAbstractGetServiceImpl implements AggregateAccountSettingAbstractGetService {

    private final AggregateAccountSettingRepository repository;
    private final AggregateAccountSettingMapper mapper;
    private final SystemTypeService systemTypeService;

    @Override
    public PagedResult<AggregateAccountSettingResult> get(PagedCommand pagedCommand) {
        var systemTypeResult = systemTypeService.getSystemTypeByType(getSystemType());
        var entitiesPaged = repository.findAllBySystemType_Id(systemTypeResult.id(), pagedCommand.pageRequest());

        return PagedResult.<AggregateAccountSettingResult>builder()
                .list(entitiesPaged.getContent().stream().map(mapper::toResult).toList())
                .total(entitiesPaged.getTotalElements())
                .build();
    }

    @Override
    public AggregateAccountSettingResult get(Long id) {
        var aggregateAccountSettingEntity = repository.findById(id).orElseThrow(() -> new NotFoundException("aggregate.account.setting.id.not.found"));
        if (!aggregateAccountSettingEntity.getSystemType().getSystemType().equals(getSystemType())) {
            throw new BadRequestException("aggregate.account.setting.system.type.not.valid");
        }
        return mapper.toResult(aggregateAccountSettingEntity);
    }

}
