package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.dto.sign.setting.SignSettingCreateCommand;
import ir.tamin.finance.payment.dto.sign.setting.SignSettingResult;
import ir.tamin.finance.payment.dto.sign.setting.SignSettingUpdateCommand;
import ir.tamin.finance.payment.entity.SignSettingEntity;
import ir.tamin.finance.payment.exception.BusinessException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.SignSettingMapper;
import ir.tamin.finance.payment.repository.SignSettingRepository;
import ir.tamin.finance.payment.repository.SystemTypeRepository;
import ir.tamin.finance.payment.repository.SystemTypeSignerRepository;
import ir.tamin.finance.payment.service.SignSettingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SignSettingServiceImpl implements SignSettingService {

    private final SignSettingRepository signSettingRepository;
    private final SignSettingMapper signSettingMapper;
    private final SystemTypeSignerRepository systemTypeSignerRepository;
    private final SystemTypeRepository systemTypeRepository;

    @Override
    public SignSettingResult createSignSetting(SignSettingCreateCommand signSettingCreateCommand) {

        var systemTypeEntity = systemTypeRepository.findById(signSettingCreateCommand.systemTypeId())
                .orElseThrow(() -> new NotFoundException("system.type.id.not.found"));


        var systemTypeSigner =
                systemTypeSignerRepository.findBySystemType_Id(systemTypeEntity.getId())
                        .orElseThrow(() -> new BusinessException("system.type.signer.id.not.found"));

        if (signSettingRepository.existsBySignNumberAndSystemType_Id(signSettingCreateCommand.signNumber(), signSettingCreateCommand.systemTypeId())) {
            throw new BusinessException("system.type.signer.number.already.define", signSettingCreateCommand.signNumber());
        }

        var singerExistedCount = signSettingRepository.countBySystemTypeId(signSettingCreateCommand.systemTypeId());

        if (systemTypeSigner.getNumberOfSigners() <= singerExistedCount) {
            throw new BusinessException("system.type.signer.number.of.signers.higher.defined");
        }

        if (1 + singerExistedCount != signSettingCreateCommand.signNumber()) {
            throw new BusinessException("system.type.signer.number.of.signers.priority.not.allowed");
        }

        if (1 + singerExistedCount > systemTypeSigner.getNumberOfSigners()) {
            throw new BusinessException("system.type.signer.number.of.signers.higher.defined");
        }

        var entity = signSettingMapper.toEntity(signSettingCreateCommand);
        entity.setSystemType(systemTypeEntity);
        var savedEntity = signSettingRepository.save(entity);

        return signSettingMapper.toResult(savedEntity);
    }

    @Override
    public SignSettingResult updateSignSetting(Integer id, SignSettingUpdateCommand signSettingCreateCommand) {
        SignSettingEntity signSettingEntity = signSettingRepository.findById(id).orElseThrow(() -> new NotFoundException("sign.setting.not.found.by.id"));
        Optional.ofNullable(signSettingCreateCommand.signerUser()).ifPresent(signSettingEntity::setSignerUser);
        Optional.ofNullable(signSettingCreateCommand.substituteSignerUser()).ifPresent(signSettingEntity::setSubstituteSignerUser);
        Optional.ofNullable(signSettingCreateCommand.verifyType()).ifPresent(signSettingEntity::setVerifyType);
        SignSettingEntity savedSignSettingEntity = signSettingRepository.save(signSettingEntity);
        return signSettingMapper.toResult(savedSignSettingEntity);
    }

    @Override
    public SignSettingResult getSignSettingById(Integer id) {
        SignSettingEntity signSettingEntity = signSettingRepository.findById(id).orElseThrow(() -> new NotFoundException("sign.setting.not.found.by.id"));
        return signSettingMapper.toResult(signSettingEntity);
    }

    @Override
    public List<SignSettingResult> getSignSettingBySystemTypeId(Integer systemTypeId) {
        List<SignSettingEntity> signSettingEntities = signSettingRepository.findBySystemTypeId(systemTypeId);
        if (CollectionUtils.isEmpty(signSettingEntities)) {
            throw new NotFoundException("sign.setting.not.found.by.system.type.id");
        }
        return signSettingEntities.stream().map(signSettingMapper::toResult).toList();
    }
}
