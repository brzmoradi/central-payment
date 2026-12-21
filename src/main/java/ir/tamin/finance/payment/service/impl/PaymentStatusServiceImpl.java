package ir.tamin.finance.payment.service.impl;

import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.dto.payment.SetPaymentStateWithLastStatusCommand;
import ir.tamin.finance.payment.dto.payment.UpdatePaymentStatusCommand;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QPaymentStatesEntity;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.springframework.security.tokencontext.TokenContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class PaymentStatusServiceImpl implements PaymentStatusService {

    private final JPAQueryFactory queryFactory;
    private final TokenContext tokenContext;

    @Override
    @Transactional(propagation = Propagation.MANDATORY, isolation = Isolation.READ_UNCOMMITTED)
    public long updatePaymentStatusByPaymentGroup(UpdatePaymentStatusCommand updatePaymentStatusCommand) {
        QPaymentGroupDetailEntity paymentDetailEntity = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        QPaymentStatesEntity paymentStatesEntity = QPaymentStatesEntity.paymentStatesEntity;

        var select = SQLExpressions.select(
                        paymentDetailEntity.payment.id,
                        Expressions.constant(updatePaymentStatusCommand.paymentStatus()),
                        Expressions.constant(updatePaymentStatusCommand.description() == null ? "" : updatePaymentStatusCommand.description()),
                        Expressions.constant(tokenContext.getCurrentUser() == null ? "" : tokenContext.getCurrentUser().getName()),
                        Expressions.constant(LocalDateTime.now())
                ).from(paymentDetailEntity)
                .where(paymentDetailEntity.paymentGroup.id.eq(updatePaymentStatusCommand.paymentGroupId()));

        return queryFactory.insert(paymentStatesEntity)
                .columns(paymentStatesEntity.payment.id, paymentStatesEntity.status, paymentStatesEntity.description, paymentDetailEntity.createdBy, paymentDetailEntity.createdDate)
                .select(select)
                .execute();
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public long setPaymentStateByPaymentGroupId(SetPaymentStateWithLastStatusCommand command) {
        QPaymentGroupDetailEntity paymentDetailEntity = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        QPaymentStatesEntity paymentStatesEntity = QPaymentStatesEntity.paymentStatesEntity;
        QPaymentEntity paymentEntity = QPaymentEntity.paymentEntity;

        var select = SQLExpressions.select(
                        paymentDetailEntity.payment.id,
                        Expressions.constant(command.paymentStatus()),
                        Expressions.constant(command.description() == null ? "" : command.description()),
                        Expressions.constant(tokenContext.getCurrentUser() == null ? "" : tokenContext.getCurrentUser().getName()),
                        Expressions.constant(LocalDateTime.now())
                )
                .from(paymentEntity).join(paymentDetailEntity)
                .on(paymentEntity.id.eq(paymentDetailEntity.payment.id))
                .where(paymentDetailEntity.paymentGroup.id.eq(command.paymentGroupId())
                        .and(paymentEntity.lastStatus.eq(command.lastStatus())));

        return queryFactory.insert(paymentStatesEntity)
                .columns(paymentStatesEntity.payment.id,
                        paymentStatesEntity.status,
                        paymentStatesEntity.description,
                        paymentDetailEntity.createdBy,
                        paymentDetailEntity.createdDate)
                .select(select)
                .execute();
    }
}
