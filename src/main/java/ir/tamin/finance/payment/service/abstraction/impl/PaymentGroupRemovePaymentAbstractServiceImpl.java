package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.payment.calculate.PaymentGroupCalculatorResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupCalculateUpdateCmd;
import ir.tamin.finance.payment.dto.payment.state.CreatePaymentStatesCmd;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BusinessException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.service.PaymentGroupCalculatorService;
import ir.tamin.finance.payment.service.PaymentGroupDetailService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.finance.payment.service.PaymentStatesService;
import ir.tamin.finance.payment.service.abstraction.paymentgroup.PaymentGroupRemovePaymentAbstractService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
public abstract class PaymentGroupRemovePaymentAbstractServiceImpl implements PaymentGroupRemovePaymentAbstractService {
    private final PaymentGroupService paymentGroupService;
    private final PaymentService paymentService;
    private final MessageResourceHelper messageResourceHelper;
    private final PaymentStatesService paymentStatesService;
    private final PaymentGroupDetailService paymentGroupDetailService;
    private final PaymentGroupCalculatorService paymentGroupCalculatorService;

    @Transactional
    @Override
    public PaymentResult removePaymentFromPaymentGroupWithCalculateFromInit(Long paymentId, Long paymentGroupId) {
        var paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);
        if (!paymentGroupResult.getSystem().systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }


        if (!paymentGroupResult.getLastStatusEnum().equals(PaymentGroupStatus.INIT)) {
            throw new BusinessException("payment.group.status.will.be.init");
        }
        PaymentResult paymentResult = paymentService.lastStatusUpdate(paymentId, PaymentStatus.INIT);
        var createPaymentStatesCmd = new CreatePaymentStatesCmd(
                paymentResult.getId(),
                PaymentStatus.INIT,
                messageResourceHelper.getMessage("deleted.payment.from.group", paymentGroupId)
        );
        var paymentStatesResult = paymentStatesService.setState(createPaymentStatesCmd);
        long deletedRows = paymentGroupDetailService.deletePaymentFromPaymentGroupDetail(paymentResult.getId(), paymentGroupId);
        if (deletedRows != 1) {
            throw new IllegalArgumentException("payment not deleted from payment group");
        }
        PaymentGroupCalculatorResult paymentGroupCalculatorResult = paymentGroupCalculatorService.calculatePaymentGroup(paymentGroupId);
        var paymentGroupCalculateUpdateCmd = new PaymentGroupCalculateUpdateCmd();
        paymentGroupCalculateUpdateCmd.setCount(paymentGroupCalculatorResult.count());
        paymentGroupCalculateUpdateCmd.setSumAmount(paymentGroupCalculatorResult.sumAmount());
        paymentGroupService.updatePaymentGroupCalculation(paymentGroupResult.getId(), paymentGroupCalculateUpdateCmd);
        return paymentResult;
    }

    public abstract SystemTypeEnum getSystemType();
}
