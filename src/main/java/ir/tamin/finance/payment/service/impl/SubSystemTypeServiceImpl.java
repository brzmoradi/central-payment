package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeCreationCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeCreationResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeGetAllResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeUpdateCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeUpdateResult;
import ir.tamin.finance.payment.entity.SubSystemTypeEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.SubSystemTypeMapper;
import ir.tamin.finance.payment.mapper.SystemTypeMapper;
import ir.tamin.finance.payment.repository.SubSystemTypeRepository;
import ir.tamin.finance.payment.service.SubSystemTypeService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.util.SpecificationBuilderHelper;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.SUB_SYSTEM_TYPE_NOT_FOUND_EXCEPTION;

@Service
@RequiredArgsConstructor
public class SubSystemTypeServiceImpl implements SubSystemTypeService {

    private final SubSystemTypeRepository subSystemTypeRepository;
    private final SubSystemTypeMapper subSystemTypeMapper;
    private final SystemTypeMapper SystemTypeMapper;
    private final SystemTypeService systemTypeService;

    @Override
    public SubSystemTypeCreationResult createSubSystemType(SubSystemTypeCreationCommand cmd) {
        var systemTypeResult = systemTypeService.getSystemTypeById(cmd.systemTypeId());
        var subSystemType = subSystemTypeMapper.toEntity(cmd, SystemTypeMapper.toEntity(systemTypeResult));
        var savedSubsystemType = subSystemTypeRepository.save(subSystemType);
        return subSystemTypeMapper.toSubSystemTypeCreationResult(savedSubsystemType);
    }

    @Override
    public void deleteSubSystemTypeById(Integer id) {
        checkSubSystemTypeExistence(id);
        subSystemTypeRepository.deleteById(id);
    }

    @Override
    public SubSystemTypeUpdateResult updateSubSystemType(SubSystemTypeUpdateCommand cmd) {
        var subSystemType = getSubSystemType(cmd);
        var savedSubSystemType = update(cmd, subSystemType);

        return new SubSystemTypeUpdateResult(savedSubSystemType.getId());
    }

    @Override
    public SubSystemTypeResult getSubSystemTypeByCode(String code) {
        return subSystemTypeRepository.findByCode(code)
                .map(subSystemTypeMapper::toResult)
                .orElseThrow(() -> new NotFoundException("sub.system.code.not.found"));
    }


    @Cacheable(
            value = CacheKeyConstants.SUB_SYSTEM_ENTITY_CODE_CACHE_NAME,
            key = "#code != null ? #code : 'NULL_CODE'",
            unless = "#result == null"
    )
    @Override
    public SubSystemTypeEntity getSubSystemTypeEntityByCode(String code) {
        return subSystemTypeRepository.findByCode(code)
                .orElseThrow(() -> new NotFoundException("sub.system.code.not.found"));
    }

    @Override
    public PagedResult<SubSystemTypeGetAllResult> findActive(SystemTypeEnum systemType, PagedCommand pagedCommand) {
        var specification = SpecificationBuilderHelper.<SubSystemTypeEntity>buildSpecification(pagedCommand.filter());
        var pageRequest = SpecificationBuilderHelper.buildPageRequest(pagedCommand.sort(), pagedCommand.pageRequest());
        Specification<SubSystemTypeEntity> staticSpec = (root, query, cb) -> {
            Predicate p1 = cb.equal(root.get("systemType").get("systemType"), systemType);
            Predicate p2 = cb.isTrue(root.get("active"));
            return cb.and(p1, p2);
        };
        Specification<SubSystemTypeEntity> finalSpecification = staticSpec.and(specification);

        var systemTypeEntities = subSystemTypeRepository.findAll(finalSpecification, pageRequest);
        return PagedResult.create(systemTypeEntities, subSystemTypeMapper::toSubSystemTypeGetAllResult);
    }

    @Override
    public PagedResult<SubSystemTypeGetAllResult> search(PagedCommand cmd) {
        var specification = SpecificationBuilderHelper.<SubSystemTypeEntity>buildSpecification(cmd.filter());
        var pageRequest = SpecificationBuilderHelper.buildPageRequest(cmd.sort(), cmd.pageRequest());
        Page<SubSystemTypeEntity> systemTypePage = subSystemTypeRepository.findAll(specification, pageRequest);

        return PagedResult.create(systemTypePage, subSystemTypeMapper::toSubSystemTypeGetAllResult);
    }

    @Override
    public SubSystemTypeResult getSubSystemTypeById(Integer id) {
        return subSystemTypeRepository.findById(id)
                .map(subSystemTypeMapper::toResult)
                .orElseThrow(() -> new NotFoundException(SUB_SYSTEM_TYPE_NOT_FOUND_EXCEPTION));
    }

    private SubSystemTypeEntity getSubSystemType(SubSystemTypeUpdateCommand cmd) {
        return subSystemTypeRepository.findById(cmd.id())
                .orElseThrow(() -> new NotFoundException(SUB_SYSTEM_TYPE_NOT_FOUND_EXCEPTION));
    }

    private SubSystemTypeEntity update(SubSystemTypeUpdateCommand updateCommand, SubSystemTypeEntity subSystemType) {
        subSystemType.setTitle(updateCommand.title());
        subSystemType.setTitleEn(updateCommand.titleEn());
        subSystemType.setDescription(updateCommand.description());
        subSystemType.setActive(updateCommand.active());

        return subSystemTypeRepository.save(subSystemType);
    }

    private void checkSubSystemTypeExistence(Integer id) {
        if (!subSystemTypeRepository.existsById(id))
            throw new NotFoundException(SUB_SYSTEM_TYPE_NOT_FOUND_EXCEPTION);
    }

    @Override
    public List<SubSystemTypeResult> getByIds(Collection<Integer> ids) {
        return subSystemTypeRepository.findAllById(ids)
                .stream()
                .map(subSystemTypeMapper::toResult)
                .toList();
    }
}
