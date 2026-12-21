package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.payment.SetPaymentStateWithLastStatusCommand;
import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupStatusCommand;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentGroupStatesService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.UpdatePaymentLastStatusService;
import ir.tamin.finance.payment.service.abstraction.ApprovePaymentGroupAbstractService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;


@RequiredArgsConstructor
public abstract class ApprovePaymentGroupAbstractServiceImpl implements ApprovePaymentGroupAbstractService {

    private final PaymentGroupService paymentGroupService;
    private final PaymentStatusService paymentStatusService;
    private final PaymentGroupStatesService paymentGroupStatesService;
    private final UpdatePaymentLastStatusService updatePaymentLastStatusService;

    @Transactional
    @Override
    public void approvePaymentsByPaymentGroupId(long paymentGroupId, String description) {
        var paymentGroup = paymentGroupService.getPaymentGroupById(paymentGroupId);

        if (!paymentGroup.getSystem().systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.owner");
        }

        if (!paymentGroup.getLastStatusEnum().equals(PaymentGroupStatus.CHEQUE_ISSUE)) {
            throw new BadRequestException("Payment.group.status.is.not.cheque");
        }
        paymentStatusService.setPaymentStateByPaymentGroupId(
                new SetPaymentStateWithLastStatusCommand(
                        paymentGroup.getId(),
                        PaymentStatus.PAID,
                        PaymentStatus.SYSTEM_VERIFIED,
                        description)
        );

        updatePaymentLastStatusService.updateLastStatusNative(paymentGroup.getId(), PaymentStatus.SYSTEM_VERIFIED, PaymentStatus.PAID);
        paymentGroupService.updateLastStatus(paymentGroup.getId(), PaymentGroupStatus.PAID);
        paymentGroupStatesService.createPaymentGroupState(new CreatePaymentGroupStatusCommand(paymentGroupId, PaymentGroupStatus.PAID, description));
    }

    public abstract SystemTypeEnum getSystemType();

}
