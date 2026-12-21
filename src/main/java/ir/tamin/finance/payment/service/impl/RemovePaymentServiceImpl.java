package ir.tamin.finance.payment.service.impl;

import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.payment.calculate.PaymentGroupCalculatorResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupCalculateUpdateCmd;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.dto.payment.state.CreatePaymentStatesBuCmd;
import ir.tamin.finance.payment.dto.payment.state.CreatePaymentStatesCmd;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.exception.BusinessException;
import ir.tamin.finance.payment.service.PaymentGroupCalculatorService;
import ir.tamin.finance.payment.service.PaymentGroupDetailService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.finance.payment.service.PaymentStatesService;
import ir.tamin.finance.payment.service.RemovePaymentService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.tokencontext.TokenContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RemovePaymentServiceImpl implements RemovePaymentService {
    private final PaymentService paymentService;
    private final PaymentStatesService paymentStatesService;
    private final PaymentGroupDetailService paymentGroupDetailService;
    private final PaymentGroupCalculatorService paymentGroupCalculatorService;
    private final PaymentGroupService paymentGroupService;
    private final MessageResourceHelper messageResourceHelper;
    private final TokenContext tokenContext;


    @Transactional
    public PaymentResult removePaymentFromPaymentGroupWithCalculateFromInit(Long paymentId, Long paymentGroupId) {
        PaymentGroupResult paymentGroupResult = paymentGroupService.getPaymentGroupById(paymentGroupId);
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

    @Transactional(isolation = Isolation.SERIALIZABLE)
    @Override
    public PaymentResult removePaymentFromPaymentGroupWithCalculate(Long paymentId, Long paymentGroupId, PaymentStatus paymentStatus) {
        var paymentResult = paymentService.lastStatusUpdate(paymentId, paymentStatus);
        var createPaymentStatesCmd = new CreatePaymentStatesCmd(paymentResult.getId(), paymentStatus, messageResourceHelper.getMessage("deleted.payment.from.group", paymentGroupId));
        paymentStatesService.setState(createPaymentStatesCmd);

        if (!paymentResult.getLastStatus().equals(PaymentStatus.PAID)) {
            long deletedRows = paymentGroupDetailService.deletePaymentFromPaymentGroupDetail(paymentResult.getId(), paymentGroupId);
            if (deletedRows != 1) {
                throw new IllegalArgumentException("payment not deleted from payment group");
            }
            PaymentGroupCalculatorResult paymentGroupCalculatorResult = paymentGroupCalculatorService.calculatePaymentGroup(paymentGroupId);
            var paymentGroupCalculateUpdateCmd = new PaymentGroupCalculateUpdateCmd();
            paymentGroupCalculateUpdateCmd.setCount(paymentGroupCalculatorResult.count());
            paymentGroupCalculateUpdateCmd.setSumAmount(paymentGroupCalculatorResult.sumAmount());
            paymentGroupService.updatePaymentGroupCalculation(paymentGroupId, paymentGroupCalculateUpdateCmd);
        }
        return paymentResult;
    }

    @Transactional
    @Override
    public PaymentResult removePaymentFromPaymentGroup(Long paymentId, Long paymentGroupId, PaymentStatus paymentStatus, boolean deletedRelation) {
        var paymentResult = paymentService.lastStatusUpdate(paymentId, paymentStatus);
        var createPaymentStatesCmd = new CreatePaymentStatesCmd(paymentResult.getId(), paymentStatus, messageResourceHelper.getMessage("deleted.payment.from.group", paymentGroupId));
        paymentStatesService.setState(createPaymentStatesCmd);
        if (deletedRelation) {
            long deletedRows = paymentGroupDetailService.deletePaymentFromPaymentGroupDetail(paymentResult.getId(), paymentGroupId);
            if (deletedRows != 1) {
                throw new IllegalArgumentException("payment not deleted from payment group");
            }
        }
        return paymentResult;
    }

    @Override
    public long removePaymentFromPaymentGroup(JPAQuery<Long> selectedPaymentIds, Long paymentGroupId, PaymentStatus paymentStatus, boolean deletedRelation) {
        String currentUserName = tokenContext.getCurrentUser().getName();

        long countOfChanged = paymentService.lastStatusUpdate(selectedPaymentIds, paymentStatus);
        if (deletedRelation) {
            String message = messageResourceHelper.getMessage("deleted.payment.from.group", paymentGroupId);
            long insertStateCount = paymentStatesService.insertState(selectedPaymentIds, new CreatePaymentStatesBuCmd(paymentStatus, message, currentUserName));
            long count = paymentGroupDetailService.deletePaymentFromPaymentDetailGroup(selectedPaymentIds, paymentGroupId);
        } else {
            String message = messageResourceHelper.getMessage("deleted.payment.from.group.without.removed");
            long insertStateCount = paymentStatesService.insertState(selectedPaymentIds, new CreatePaymentStatesBuCmd(paymentStatus, message, currentUserName));
        }
        return countOfChanged;
    }

    @Override
    public PaymentResult changePaymentState(Long paymentId, PaymentStatus paymentStatus) {
        var paymentResult = paymentService.lastStatusUpdate(paymentId, paymentStatus);
        var createPaymentStatesCmd = new CreatePaymentStatesCmd(paymentResult.getId(), paymentStatus, messageResourceHelper.getMessage("change.payment.state") + " " + messageResourceHelper.getMessage(paymentStatus.getDeclaringClass().getName() + "." + paymentStatus.name()));
        paymentStatesService.setState(createPaymentStatesCmd);
        return paymentResult;
    }
}
