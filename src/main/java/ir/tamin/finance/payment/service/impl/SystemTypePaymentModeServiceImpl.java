package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeCreationCommand;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeResult;
import ir.tamin.finance.payment.entity.SystemTypePaymentModeEntity;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.SystemTypePaymentModeMapper;
import ir.tamin.finance.payment.repository.SystemTypePaymentModeRepository;
import ir.tamin.finance.payment.service.SystemTypePaymentModeService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.util.SpecificationBuilderHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

@RequiredArgsConstructor
@Service
@Slf4j
public class SystemTypePaymentModeServiceImpl implements SystemTypePaymentModeService {

    private final SystemTypePaymentModeRepository repository;
    private final SystemTypePaymentModeMapper mapper;
    private final SystemTypeService systemTypeService;

    @Override
    public SystemTypePaymentModeResult create(SystemTypePaymentModeCreationCommand command) {
        if (command == null || command.systemTypeId() == null || command.paymentMode() == null) {
            throw new BadRequestException("system.payment.mode.command.must.not.be.null");
        }
        systemTypeService.getSystemTypeById(command.systemTypeId());

        SystemTypePaymentModeEntity entity = mapper.toEntity(command);
        SystemTypePaymentModeEntity savedEntity = repository.save(entity);
        return mapper.toResult(savedEntity);
    }

    @Override
    public SystemTypePaymentModeResult getById(Integer id) {
        return repository.findById(id).map(mapper::toResult)
                .orElseThrow(() -> new NotFoundException("system.type.payment.mode.id.not.found"));
    }


    @Override
    public PagedResult<SystemTypePaymentModeResult> getBySystemType(SystemTypeEnum systemType) {

        var systemTypePaymentModeEntities =
                repository.findBySystemType_systemTypeAndIsActiveIsTrue(systemType);

        if (CollectionUtils.isEmpty(systemTypePaymentModeEntities)) {
            throw new NotFoundException("system.type.payment.mode.not.found.by.system.type.id");
        }

        return PagedResult.<SystemTypePaymentModeResult>builder()
                .list(systemTypePaymentModeEntities.stream().map(mapper::toResult).toList())
                .total(systemTypePaymentModeEntities.size())
                .build();
    }

    @Override
    public PagedResult<SystemTypePaymentModeResult> getBySystemTypeId(Integer systemTypeId) {
        SystemTypeResult systemTypeResult = systemTypeService.getSystemTypeById(systemTypeId);
        return getBySystemType(systemTypeResult.systemType());
    }

    @Override
    public PagedResult<SystemTypePaymentModeResult> search(PagedCommand pagedCommand) {
        var specification = SpecificationBuilderHelper.<SystemTypePaymentModeEntity>buildSpecification(pagedCommand.filter());
        var pageRequest = SpecificationBuilderHelper.buildPageRequest(pagedCommand.sort(), pagedCommand.pageRequest());
        Page<SystemTypePaymentModeEntity> pagedEntities = repository.findAll(specification, pageRequest);
        return PagedResult
                .<SystemTypePaymentModeResult>builder()
                .list(pagedEntities.getContent().stream().map(mapper::toResult).toList())
                .total(pagedEntities.getTotalElements())
                .build();
    }

    @Override
    public SystemTypePaymentModeResult checkAndGet(Integer systemTypeId, PaymentMode paymentMode) {

        var systemTypeResult = systemTypeService.getSystemTypeById(systemTypeId);

        var systemTypePaymentModeEntities =
                repository.findBySystemType_systemTypeAndIsActiveIsTrue(systemTypeResult.systemType());
        if (CollectionUtils.isEmpty(systemTypePaymentModeEntities)) {
            throw new NotFoundException("system.type.payment.mode.not.found.by.system.type.id");
        }
        for (SystemTypePaymentModeEntity systemTypePaymentModeEntity : systemTypePaymentModeEntities) {
            if (systemTypePaymentModeEntity.getPaymentMode().equals(paymentMode)) {
                return mapper.toResult(systemTypePaymentModeEntity);
            }
        }
        throw new NotFoundException("system.type.payment.mode.not.found.by.system.type.id");
    }

    @Transactional
    @Override
    public SystemTypePaymentModeResult toggleActive(Integer id) {
        SystemTypePaymentModeEntity systemTypePaymentModeEntity = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("system.type.payment.mode.id.not.found"));
        systemTypePaymentModeEntity.setIsActive(!systemTypePaymentModeEntity.getIsActive());
        return mapper.toResult(repository.save(systemTypePaymentModeEntity));
    }
}
