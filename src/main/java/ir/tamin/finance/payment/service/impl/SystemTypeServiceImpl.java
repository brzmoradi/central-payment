package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeCreationCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeCreationResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeGetAllResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeUpdateCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeUpdateResult;
import ir.tamin.finance.payment.entity.SystemTypeEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.SystemTypeMapper;
import ir.tamin.finance.payment.repository.SystemTypeRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.util.SpecificationBuilderHelper;
import ir.tamin.framework.ws.rest.json.Filter;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.SYSTEM_TYPE_NOT_FOUND_EXCEPTION;

@Service
@RequiredArgsConstructor
public class SystemTypeServiceImpl implements SystemTypeService {

    private final SystemTypeRepository systemTypeRepository;
    private final SystemTypeMapper systemTypeMapper;

    @Override
    public SystemTypeCreationResult createSystemType(SystemTypeCreationCommand systemTypeCreationCommand) {
        var systemTypeEntity = systemTypeMapper.toEntity(systemTypeCreationCommand);
        var savedSystemType = systemTypeRepository.save(systemTypeEntity);
        return new SystemTypeCreationResult(savedSystemType.getId());
    }

    @Override
    public SystemTypeUpdateResult updateSystemType(SystemTypeUpdateCommand updateCommand) {
        var systemType = getSystemType(updateCommand);
        var savedSystemType = update(updateCommand, systemType);

        return new SystemTypeUpdateResult(savedSystemType.getId());
    }

    @Override
    public void deleteSystemTypeById(Integer id) {
        checkSystemTypeExistence(id);
        systemTypeRepository.deleteById(id);
    }

    @Override
    public SystemTypeResult getSystemTypeByCode(String code) {
        return systemTypeRepository.findByCode(code)
                .map(systemTypeMapper::toResult)
                .orElseThrow(() -> new NotFoundException(SYSTEM_TYPE_NOT_FOUND_EXCEPTION));

    }

    @Cacheable(
            value = CacheKeyConstants.SYSTEM_TYPE_ENTITY_CODE_CACHE_NAME,
            key = "#code != null ? #code : 'NULL_CODE'",
            unless = "#result == null"
    )
    @Override
    public SystemTypeEntity getSystemTypeEntityByCode(String code) {
        return systemTypeRepository.findByCode(code)
                .orElseThrow(() -> new NotFoundException(SYSTEM_TYPE_NOT_FOUND_EXCEPTION));

    }

    @Override
    public SystemTypeResult getSystemTypeById(Integer systemTypeId) {
        return systemTypeRepository.findById(systemTypeId)
                .map(systemTypeMapper::toResult)
                .orElseThrow(() -> new NotFoundException(SYSTEM_TYPE_NOT_FOUND_EXCEPTION));
    }

    @Override
    public SystemTypeResult getSystemTypeByType(SystemTypeEnum systemType) {
        return systemTypeRepository.findBySystemType(systemType)
                .stream().findFirst()
                .map(systemTypeMapper::toResult)
                .orElseThrow(() -> new NotFoundException(SYSTEM_TYPE_NOT_FOUND_EXCEPTION));

    }

    @Override
    public Optional<SystemTypeEnum> getSystemTypeFromPage(PagedCommand pagedCommand, String property) {
        Optional<SystemTypeEnum> systemTypeOpt = Optional.empty();
        if (Objects.nonNull(pagedCommand.filter())) {
            systemTypeOpt = pagedCommand.filter().getFilters().stream()
                    .filter(filter -> filter.getProperty().equals(property))
                    .findFirst()
                    .map(Filter::getValue)
                    .map(systemTypeEnum -> {
                        try {
                            return SystemTypeEnum.valueOf(systemTypeEnum);
                        } catch (IllegalArgumentException illegalArgumentException) {
                            throw new NotFoundException(SYSTEM_TYPE_NOT_FOUND_EXCEPTION);
                        }
                    });
        }
        return systemTypeOpt;
    }

    @Override
    public PagedResult<SystemTypeGetAllResult> search(PagedCommand cmd) {
        var specification = SpecificationBuilderHelper.<SystemTypeEntity>buildSpecification(cmd.filter());
        var pageRequest = SpecificationBuilderHelper.buildPageRequest(cmd.sort(), cmd.pageRequest());
        Page<SystemTypeEntity> systemTypepage = systemTypeRepository.findAll(specification, pageRequest);

        return PagedResult.create(systemTypepage, systemTypeMapper::toSystemTypeGetAllResult);
    }

    private void checkSystemTypeExistence(Integer id) {
        if (!systemTypeRepository.existsById(id))
            throw new NotFoundException(SYSTEM_TYPE_NOT_FOUND_EXCEPTION);
    }

    private SystemTypeEntity getSystemType(SystemTypeUpdateCommand updateCommand) {
        return systemTypeRepository.findById(updateCommand.id())
                .orElseThrow(() -> new NotFoundException(SYSTEM_TYPE_NOT_FOUND_EXCEPTION));
    }

    private SystemTypeEntity update(SystemTypeUpdateCommand updateCommand, SystemTypeEntity systemType) {
        systemType.setTitle(updateCommand.title());
        systemType.setTitleEn(updateCommand.titleEn());
        systemType.setDescription(updateCommand.description());
        systemType.setActive(updateCommand.active());

        return systemTypeRepository.save(systemType);
    }
}
