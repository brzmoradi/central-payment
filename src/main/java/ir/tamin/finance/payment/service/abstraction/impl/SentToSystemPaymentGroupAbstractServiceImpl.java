package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.payment.SetPaymentStateWithLastStatusCommand;
import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupStatusCommand;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadCreationCommand;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadResult;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.ReturnType;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailQueryDslRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentGroupStatesService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.UpdatePaymentLastStatusService;
import ir.tamin.finance.payment.service.abstraction.SentToSystemPaymentGroupAbstractService;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
public abstract class SentToSystemPaymentGroupAbstractServiceImpl implements SentToSystemPaymentGroupAbstractService {

    private final PaymentGroupService paymentGroupService;
    private final PaymentStatusService paymentStatusService;
    private final PaymentGroupStatesService paymentGroupStatesService;
    private final UpdatePaymentLastStatusService updatePaymentLastStatusService;
    private final ReturnPaymentHeadService returnPaymentHeadService;
    private final ReturnPaymentDetailQueryDslRepository returnPaymentDetailQueryDslRepository;

    @Transactional
    @Override
    public void sentToSystemPaymentsByPaymentGroupId(long paymentGroupId, String description) {
        var paymentGroup = paymentGroupService.getPaymentGroupById(paymentGroupId);

        if (!paymentGroup.getSystem().systemType().equals(getSystemType())) {
            throw new BadRequestException("system.type.not.owner");
        }

        if (!paymentGroup.getLastStatusEnum().equals(PaymentGroupStatus.INIT)) {
            throw new BadRequestException("Payment.group.status.is.not.INIT");
        }
        paymentStatusService.setPaymentStateByPaymentGroupId(
                new SetPaymentStateWithLastStatusCommand(
                        paymentGroup.getId(),
                        PaymentStatus.SENT_TO_SYSTEM,
                        PaymentStatus.GROUPED,
                        description)
        );
        updatePaymentLastStatusService.updateLastStatusNative(paymentGroup.getId(), PaymentStatus.GROUPED, PaymentStatus.SENT_TO_SYSTEM);
        paymentGroupService.updateLastStatus(paymentGroup.getId(), PaymentGroupStatus.SENT_TO_SYSTEM);
        paymentGroupStatesService.createPaymentGroupState(new CreatePaymentGroupStatusCommand(paymentGroupId, PaymentGroupStatus.SENT_TO_SYSTEM, description));

        ReturnPaymentHeadResult returnPaymentHeadResult = returnPaymentHeadService.create(ReturnPaymentHeadCreationCommand.builder()
                .systemTypeId(paymentGroup.getSystem().id())
                .paymentGroupId(paymentGroup.getId())
                .returnType(ReturnType.GL_VERIFIED)
                .countDetail(paymentGroup.getPaymentCount())
                .build());

        returnPaymentDetailQueryDslRepository.insertReturnPaymentDetailGlVerified(paymentGroup.getId(), returnPaymentHeadResult.getId(), paymentGroup.getSystem().id());

    }

    public abstract SystemTypeEnum getSystemType();
}
