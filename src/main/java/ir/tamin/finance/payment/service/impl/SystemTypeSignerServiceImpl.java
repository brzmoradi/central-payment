package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.dto.signer.SystemTypeSignerCreateCommand;
import ir.tamin.finance.payment.dto.signer.SystemTypeSignerResult;
import ir.tamin.finance.payment.dto.signer.SystemTypeSignerUpdateCommand;
import ir.tamin.finance.payment.entity.SystemTypeEntity;
import ir.tamin.finance.payment.exception.BusinessException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.SystemTypeSignerMapper;
import ir.tamin.finance.payment.repository.SignSettingRepository;
import ir.tamin.finance.payment.repository.SystemTypeRepository;
import ir.tamin.finance.payment.repository.SystemTypeSignerRepository;
import ir.tamin.finance.payment.service.SystemTypeSignerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class SystemTypeSignerServiceImpl implements SystemTypeSignerService {

    private final SystemTypeSignerRepository systemTypeSignerRepository;
    private final SignSettingRepository signSettingRepository;
    private final SystemTypeRepository systemTypeRepository;
    private final SystemTypeSignerMapper systemTypeSignerMapper;


    @Override
    public SystemTypeSignerResult getSystemTypeSignerBySystemTypeId(Integer systemTypeId) {
        var systemTypeSignerEntity = systemTypeSignerRepository.findBySystemType_Id(systemTypeId)
                .orElseThrow(() -> new NotFoundException("system.type.signer.system.type.id.not.found"));
        return systemTypeSignerMapper.toResult(systemTypeSignerEntity);
    }

    @Override
    public SystemTypeSignerResult getSystemTypeSignerById(Integer id) {
        var systemTypeSignerEntity = systemTypeSignerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("system.type.signer.id.not.found"));
        return systemTypeSignerMapper.toResult(systemTypeSignerEntity);
    }

    @Override
    public SystemTypeSignerResult createSystemTypeSigner(SystemTypeSignerCreateCommand command) {
        var entity = systemTypeSignerMapper.toEntity(command);
        systemTypeSignerRepository.findBySystemType_Id(command.systemTypeId()).ifPresent(e -> {
            throw new BusinessException("system.type.signer.system.type.already.exists");
        });

        SystemTypeEntity systemTypeEntity = systemTypeRepository.findById(command.systemTypeId())
                .orElseThrow(() -> new NotFoundException("system.type.id.not.found"));

        entity.setSystemType(systemTypeEntity);
        entity = systemTypeSignerRepository.save(entity);

        return systemTypeSignerMapper.toResult(entity);
    }

    @Override
    public SystemTypeSignerResult updateSystemTypeSigner(Integer id, SystemTypeSignerUpdateCommand command) {
        var systemTypeSignerEntity = systemTypeSignerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("system.type.signer.system.type.id.not.found"));
        Optional.ofNullable(command.numberOfSigners())
                .ifPresent(value -> {
                    if (systemTypeSignerEntity.getNumberOfSigners().equals(value)) {
                        throw new BusinessException("system.type.signer.number.of.signers.did.not.modified");
                    }
                    Integer countOfSigners = signSettingRepository.countBySystemTypeId(systemTypeSignerEntity.getSystemType().getId());
                    if (countOfSigners > value) {
                        throw new BusinessException("system.type.signer.number.of.signers.higher.defined");
                    }
                    systemTypeSignerEntity.setNumberOfSigners(value);
                });
        var updatedSystemTypeSigner = systemTypeSignerRepository.save(systemTypeSignerEntity);

        return systemTypeSignerMapper.toResult(updatedSystemTypeSigner);
    }
}
