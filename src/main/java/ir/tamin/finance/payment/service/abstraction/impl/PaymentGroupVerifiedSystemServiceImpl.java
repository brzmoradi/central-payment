package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.payment.SetPaymentStateWithLastStatusCommand;
import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupStatusCommand;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentGroupStatesService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.UpdatePaymentLastStatusService;
import ir.tamin.finance.payment.service.abstraction.PaymentGroupVerifiedSystemService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
public abstract class PaymentGroupVerifiedSystemServiceImpl implements PaymentGroupVerifiedSystemService {

    private final PaymentGroupService paymentGroupService;
    private final PaymentStatusService paymentStatusService;
    private final PaymentGroupStatesService paymentGroupStatesService;
    private final UpdatePaymentLastStatusService updatePaymentLastStatusService;


    @Transactional
    @Override
    public void verifiedSystemPaymentsByPaymentGroupId(long paymentGroupId, String description) {
        var paymentGroup = paymentGroupService.getPaymentGroupById(paymentGroupId);

        if (!paymentGroup.getSystem().systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }

        if (!paymentGroup.getLastStatusEnum().equals(PaymentGroupStatus.SENT_TO_SYSTEM)) {
            throw new BadRequestException("Payment.group.status.is.not.SENT_TO_SYSTEM");
        }
        paymentStatusService.setPaymentStateByPaymentGroupId(
                new SetPaymentStateWithLastStatusCommand(
                        paymentGroup.getId(),
                        PaymentStatus.SYSTEM_VERIFIED,
                        PaymentStatus.SENT_TO_SYSTEM,
                        description)
        );
        updatePaymentLastStatusService.updateLastStatusNative(paymentGroup.getId(), PaymentStatus.SENT_TO_SYSTEM, PaymentStatus.SYSTEM_VERIFIED);
        paymentGroupService.updateLastStatus(paymentGroup.getId(), PaymentGroupStatus.SYSTEM_VERIFIED);
        paymentGroupStatesService.createPaymentGroupState(new CreatePaymentGroupStatusCommand(paymentGroupId, PaymentGroupStatus.SYSTEM_VERIFIED, description));
    }


    public abstract SystemTypeEnum getSystemType();

}
