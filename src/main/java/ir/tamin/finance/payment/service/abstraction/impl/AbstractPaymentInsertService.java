package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.payment.PaymentCommand;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.PaymentStatesEntity;
import ir.tamin.finance.payment.enums.AccountType;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.CreatePaymentCommandMapper;
import ir.tamin.finance.payment.repository.PaymentStatesRepository;
import ir.tamin.finance.payment.service.AlphabetService;
import ir.tamin.finance.payment.service.PaymentValidatorService;
import ir.tamin.finance.payment.service.abstraction.CreatePaymentService;
import ir.tamin.finance.payment.util.AccountTypeUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Slf4j
public abstract class AbstractPaymentInsertService<C extends PaymentCommand, E extends PaymentEntity> implements CreatePaymentService<C> {
    private final PaymentValidatorService paymentValidatorService;
    private final AlphabetService alphabetService;
    private final PaymentStatesRepository paymentStatesRepository;
    private final JpaRepository<E, Long> repository;
    private final CreatePaymentCommandMapper<C, E> mapper;

    @Transactional
    @Override
    public void create(C command) {
        validateCommand(command);
        var referencedEntity = paymentValidatorService.getAndValidateReferenced(command);
        validateSystemType(referencedEntity.getSystem().getSystemType());
        E entity = mapper.toEntity(command, referencedEntity);
        setAlphabetCharacter(entity);
        setAccountType(entity);
        entity.setLastStatus(PaymentStatus.INIT);
        E savedEntity = repository.save(entity);
        paymentStatesRepository.save(PaymentStatesEntity.builder()
                .payment(savedEntity)
                .status(PaymentStatus.INIT)
                .build());
    }

    protected void validateCommand(C command) {
        if (command == null) {
            throw new BadRequestException("payment.command.must.not.be.null");
        }
    }

    private void setAlphabetCharacter(E entity) {
        if (StringUtils.isEmpty(entity.getLastName())) {
            return;
        }
        char c = entity.getLastName().charAt(0);
        alphabetService.getAlphabetByAlphabetLetter(String.valueOf(c))
                .ifPresent(letterResult -> entity.setAlphabetCode(letterResult.alphabetCode()));
    }

    private void setAccountType(E entity) {
        if (StringUtils.isEmpty(entity.getAccountNumber())) {
            return;
        }
        AccountType accountType = AccountTypeUtils.detectAccountType(entity.getAccountNumber());
        entity.setAccountType(accountType);
    }

    protected void validateSystemType(SystemTypeEnum systemType) {
        if (!systemType.equals(getSystemType())) {
            throw new BadRequestException("system.type.not.valid");
        }
    }

    protected abstract SystemTypeEnum getSystemType();

}
