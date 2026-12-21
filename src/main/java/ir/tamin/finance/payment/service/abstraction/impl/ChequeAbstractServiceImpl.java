package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.payment.ChequeResult;
import ir.tamin.finance.payment.dto.payment.cheque.CreateChequeCommand;
import ir.tamin.finance.payment.dto.payment.cheque.UpdateChequeCommand;
import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupStatusCommand;
import ir.tamin.finance.payment.entity.ChequeEntity;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.mapper.ChequeMapper;
import ir.tamin.finance.payment.repository.ChequeRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentGroupStatesService;
import ir.tamin.finance.payment.service.RejectedPaymentService;
import ir.tamin.finance.payment.service.abstraction.ChequeAbstractService;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.finance.payment.util.PersianDateUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Optional;


@RequiredArgsConstructor
public abstract class ChequeAbstractServiceImpl implements ChequeAbstractService {
    private final ChequeRepository chequeRepository;
    private final PaymentGroupService paymentGroupService;
    private final ChequeMapper chequeMapper;
    private final PaymentGroupStatesService paymentGroupStatesService;
    private final RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor;
    private final MessageResourceHelper messageResourceHelper;

    @Transactional
    @Override
    public ChequeResult createCheque(Long paymentGroupId, CreateChequeCommand createChequeCommand) {
        var paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);

        if (!paymentGroupResult.getSystem().systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }

        if (paymentGroupResult.getLastStatusEnum().equals(PaymentGroupStatus.CHEQUE_ISSUE)) {
            throw new BadRequestException("payment.group.status.cheque.issue");
        }
        if (!paymentGroupResult.getLastStatusEnum().equals(PaymentGroupStatus.SYSTEM_VERIFIED)) {
            throw new BadRequestException("payment.group.status.will.be.system.verified");
        }

        RejectedPaymentService rejectedPaymentService = rejectedPaymentServiceProcessor.getService(getSystemType());

        if (rejectedPaymentService.hasPendingRejectedPayment(paymentGroupId)) {
            throw new BadRequestException("payment.group.has.pending.rejected.payment");
        }

        var entity = chequeMapper.toEntity(createChequeCommand);
        entity.setChequeAmount(paymentGroupResult.getPaymentSum());
        var chequeResult = saveCheque(entity);
        if (paymentGroupResult.getPaymentModeEnum().equals(PaymentMode.ONLINE)) {
            if (!paymentGroupResult.getLastStatusEnum().equals(PaymentGroupStatus.SECOND_SIGNED)) {
                throw new BadRequestException("cheque.payment.group.status.not.second.signed");
            }
            paymentGroupService.updateLastStatus(paymentGroupId, PaymentGroupStatus.CHEQUE_ISSUE);
            paymentGroupStatesService.createPaymentGroupState(
                    new CreatePaymentGroupStatusCommand(paymentGroupId, PaymentGroupStatus.CHEQUE_ISSUE, createChequeCommand.description()));

        } else if (paymentGroupResult.getPaymentModeEnum().equals(PaymentMode.CHEQUE)) {
            if (!paymentGroupResult.getLastStatusEnum().equals(PaymentGroupStatus.SYSTEM_VERIFIED)) {
                throw new BadRequestException("cheque.payment.group.status.not.system.verified");
            }
            paymentGroupService.updateLastStatus(paymentGroupId, PaymentGroupStatus.CHEQUE_ISSUE);
            paymentGroupStatesService.createPaymentGroupState(
                    new CreatePaymentGroupStatusCommand(paymentGroupId, PaymentGroupStatus.CHEQUE_ISSUE, createChequeCommand.description()));

        } else {
            throw new IllegalStateException("payment.group.payment.mode.not.resolved");
        }

        var result = paymentGroupService.setChequeToGroup(paymentGroupId, chequeResult);
        return result.getCheque();
    }

    private ChequeResult saveCheque(ChequeEntity entity) {
        ChequeEntity savedCheque = chequeRepository.save(entity);
        return chequeMapper.toResult(savedCheque);
    }

    @Transactional
    @Override
    public ChequeResult updateCheque(Long paymentGroupId, UpdateChequeCommand createChequeCommand) {
        var paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);
        if (!paymentGroupResult.getSystem().systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }
        if (!paymentGroupResult.getLastStatusEnum().equals(PaymentGroupStatus.CHEQUE_ISSUE) || Objects.isNull(paymentGroupResult.getCheque())) {
            throw new BadRequestException("payment.group.status.not.cheque.issued");
        }
        var chequeEntity = chequeMapper.toEntity(paymentGroupResult.getCheque());

        if (Objects.nonNull(createChequeCommand.chequeDate()) || Objects.nonNull(createChequeCommand.chequeNumber())) {
            paymentGroupStatesService.createPaymentGroupState(
                    new CreatePaymentGroupStatusCommand(paymentGroupId, PaymentGroupStatus.CHEQUE_ISSUE, messageResourceHelper.getMessage("update.cheque.from.payment.group", chequeEntity.getChequeNumber(), PersianDateUtils.convertToShamsi(chequeEntity.getChequeDate()))));
        }

        Optional.ofNullable(createChequeCommand.chequeDate())
                .ifPresent(chequeEntity::setChequeDate);

        Optional.ofNullable(createChequeCommand.chequeNumber())
                .ifPresent(chequeEntity::setChequeNumber);

        Optional.ofNullable(createChequeCommand.description())
                .ifPresent(chequeEntity::setDescription);

        var cheque = chequeRepository.save(chequeEntity);

        return chequeMapper.toResult(cheque);
    }

    @Transactional
    @Override
    public void deleteCheque(Long paymentGroupId) {
        var paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);
        if (!paymentGroupResult.getSystem().systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }
        if (!paymentGroupResult.getLastStatusEnum().equals(PaymentGroupStatus.CHEQUE_ISSUE)
                || Objects.isNull(paymentGroupResult.getCheque())) {
            throw new BadRequestException("payment.group.status.not.cheque.issued");
        }
        paymentGroupService.deleteChequeToGroup(paymentGroupId);
    }

    public abstract SystemTypeEnum getSystemType();
}
