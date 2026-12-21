package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.audit.AuditResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingAuditResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.dto.payment.setting.CreateAggregateAccountSettingCommand;
import ir.tamin.finance.payment.dto.payment.setting.UpdateAggregateAccountSettingCommand;
import ir.tamin.finance.payment.entity.AggregateAccountSettingEntity;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.AggregateAccountSettingMapper;
import ir.tamin.finance.payment.repository.AggregateAccountSettingRepository;
import ir.tamin.finance.payment.repository.envers.GenericAuditRepository;
import ir.tamin.finance.payment.service.AggregateAccountSettingService;
import ir.tamin.finance.payment.service.BankService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.util.SpecificationBuilderHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AggregateAccountSettingServiceImpl implements AggregateAccountSettingService {

    private final AggregateAccountSettingRepository repository;
    private final AggregateAccountSettingMapper mapper;
    private final BankService bankService;
    private final SystemTypeService systemTypeService;
    private final GenericAuditRepository genericAuditRepository;

    @Override
    public AggregateAccountSettingResult get(Long id) {
        return repository.findById(id)
                .map(mapper::toResult)
                .orElseThrow(() -> new NotFoundException("setting.payment.group.id.not.found"));
    }

    @Override
    public AggregateAccountSettingResult find(Long id) {
        return repository.findById(id)
                .map(mapper::toResult)
                .orElse(null);
    }

    @Transactional
    @Override
    public AggregateAccountSettingResult create(CreateAggregateAccountSettingCommand createSettingPaymentGroupCommand) {


        if (createSettingPaymentGroupCommand.getPaymentSource() == null) {
            throw new BadRequestException("setting.payment.group.payment.source.is.required");
        }
        if (createSettingPaymentGroupCommand.getTitle() == null) {
            throw new BadRequestException("setting.payment.group.title.is.required");
        }
        if (createSettingPaymentGroupCommand.getBankId() == null) {
            throw new BadRequestException("setting.payment.group.bank.is.required");
        }

        if (createSettingPaymentGroupCommand.getAccountNumber() == null) {
            throw new BadRequestException("setting.payment.group.accountNumber.is.required");
        }
        if (createSettingPaymentGroupCommand.getSystemTypeId() == null) {
            throw new BadRequestException("setting.payment.group.system.type.is.required");
        }

        bankService.getBankById(createSettingPaymentGroupCommand.getBankId());
        systemTypeService.getSystemTypeById(createSettingPaymentGroupCommand.getSystemTypeId());
        var settingPaymentGroupEntity = mapper.toEntity(createSettingPaymentGroupCommand);
        var saved = repository.save(settingPaymentGroupEntity);
        return mapper.toResult(saved);
    }

    @Transactional
    @Override
    public AggregateAccountSettingResult update(Long id, UpdateAggregateAccountSettingCommand updateAggregateAccountSettingCommand) {
        var settingPaymentGroupEntity = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("setting.payment.group.id.not.found"));

        Optional.ofNullable(updateAggregateAccountSettingCommand.getAccountNumber())
                .ifPresent(settingPaymentGroupEntity::setAccountNumber);
        Optional.ofNullable(updateAggregateAccountSettingCommand.getActive())
                .ifPresent(settingPaymentGroupEntity::setIsActive);
        Optional.ofNullable(updateAggregateAccountSettingCommand.getNationalIdentityNumber())
                .ifPresent(settingPaymentGroupEntity::setNationalIdentityNumber);
        Optional.ofNullable(updateAggregateAccountSettingCommand.getTitle())
                .ifPresent(settingPaymentGroupEntity::setTitle);
        Optional.ofNullable(updateAggregateAccountSettingCommand.getAggregateType())
                .ifPresent(settingPaymentGroupEntity::setAggregateType);
        Optional.ofNullable(updateAggregateAccountSettingCommand.getDescription())
                .ifPresent(settingPaymentGroupEntity::setDescription);

        var settingPaymentGroupEntitySaved = repository.save(settingPaymentGroupEntity);
        return mapper.toResult(settingPaymentGroupEntitySaved);
    }

    @Override
    public PagedResult<AggregateAccountSettingResult> search(PagedCommand pagedCommand) {
        Specification<AggregateAccountSettingEntity> filter = SpecificationBuilderHelper.buildSpecification(pagedCommand.filter());
        PageRequest pageRequest = SpecificationBuilderHelper.buildPageRequest(pagedCommand.sort(), pagedCommand.pageRequest());
        Page<AggregateAccountSettingEntity> response = repository.findAll(filter, pageRequest);

        return PagedResult.<AggregateAccountSettingResult>builder()
                .total(response.getTotalElements())
                .list(response.getContent().stream().map(mapper::toResult).toList())
                .build();

    }

    @Override
    @Transactional(readOnly = true)
    public PagedResult<AuditResult<AggregateAccountSettingAuditResult>> getRevisions(Long id) {
        List<AuditResult<AggregateAccountSettingEntity>> allRevisions = genericAuditRepository.getHistory(AggregateAccountSettingEntity.class, id);
        List<AuditResult<AggregateAccountSettingAuditResult>> auditResults = allRevisions.stream().map(mapper::toAuditResults).toList();
        return PagedResult.<AuditResult<AggregateAccountSettingAuditResult>>builder()
                .list(auditResults)
                .total(auditResults.size())
                .build();

    }

    @Override
    public PagedResult<AggregateAccountSettingResult> getBySystemId(Integer systemId, PagedCommand pagedCommand) {
        var pageRequest = SpecificationBuilderHelper.buildPageRequest(pagedCommand.sort(), pagedCommand.pageRequest());
        Page<AggregateAccountSettingEntity> pagedResult = repository.findAllBySystemType_Id(systemId, pageRequest);
        return PagedResult.<AggregateAccountSettingResult>builder()
                .list(pagedResult.getContent().stream().map(mapper::toResult).toList())
                .total(pagedResult.getTotalElements())
                .build();
    }

    @Override
    public void delete(Long id) {
        var settingPaymentGroupEntity = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("setting.payment.group.id.not.found"));
        repository.deleteById(settingPaymentGroupEntity.getId());
    }
}
