package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.payment.UpdatePaymentLastStatusCommand;
import ir.tamin.finance.payment.dto.payment.UpdatePaymentStatusCommand;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.repository.PaymentGroupRepository;
import ir.tamin.finance.payment.service.PaymentGroupDetailService;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.abstraction.paymentgroup.PaymentGroupRemoveAbstractService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.finance.payment.util.PersianDateUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public abstract class PaymentGroupRemoveAbstractServiceImpl implements PaymentGroupRemoveAbstractService {

    private final PaymentGroupRepository paymentGroupRepository;
    private final PaymentStatusService paymentStatusService;
    private final PaymentService paymentService;
    private final PaymentGroupDetailService paymentGroupDetailService;
    private final MessageResourceHelper messageResourceHelper;


    @Override
    @Transactional
    public long removePaymentGroup(Long id) {
        var paymentGroupEntity = paymentGroupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("payment.group.not.found"));

        if (!paymentGroupEntity.getSystem().getSystemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }

        if (!paymentGroupEntity.getLastStatus().equals(PaymentGroupStatus.INIT)) {
            throw new BadRequestException("payment.group.status.not.valid");
        }
        var updatePaymentStatusCommand = new UpdatePaymentStatusCommand(paymentGroupEntity.getId(), PaymentStatus.INIT, messageResourceHelper.getMessage("payment.removed.group.with.id", id, PersianDateUtils.convertToShamsi(LocalDateTime.now())));
        long updatedPaymentStatesToInitCount = paymentStatusService.updatePaymentStatusByPaymentGroup(updatePaymentStatusCommand);
        paymentService.UpdateLastStatusByPaymentGroupId(new UpdatePaymentLastStatusCommand(paymentGroupEntity.getId(), PaymentStatus.INIT));
        long deletedPaymentGroupDetailsCount = paymentGroupDetailService.deletePaymentsDetailByPaymentGroupId(paymentGroupEntity.getId());
//        if (paymentGroupEntity.getPaymentCount() != updatedPaymentStatesToInitCount || paymentGroupEntity.getPaymentCount() != deletedPaymentGroupDetailsCount) {
//            throw new BadRequestException("payment.group.delete.failed");
//        }
        paymentGroupRepository.delete(paymentGroupEntity);
        return deletedPaymentGroupDetailsCount;
    }

    public abstract SystemTypeEnum getSystemType();
}
