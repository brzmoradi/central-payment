package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.AggregatedPaymentQueryFileBankCommand;
import ir.tamin.finance.payment.dto.file.StatusAndNationalityConditionDto;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.repository.PaymentAggregatedQueryFileBankRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.CollectionUtils;

import java.util.stream.Stream;

@Repository
@RequiredArgsConstructor
public class PaymentAggregatedQueryFileBankRepositoryImpl implements PaymentAggregatedQueryFileBankRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public Stream<PaymentQueryBankFileDTO> getAsStream(Long paymentGroupId, StatusAndNationalityConditionDto fileSelectedDTO, AggregatedPaymentQueryFileBankCommand command) {
        if (command.aggregateType().equals(AggregateType.AGGREGATED)) {
            return getAsStreamAggregated(paymentGroupId, fileSelectedDTO, command);
        } else {
            return getAsStreamIndividual(paymentGroupId, fileSelectedDTO, command);
        }
    }

    private Stream<PaymentQueryBankFileDTO> getAsStreamIndividual(Long paymentGroupId, StatusAndNationalityConditionDto fileSelectedDTO, AggregatedPaymentQueryFileBankCommand command) {
        var payment = QPaymentEntity.paymentEntity;
        var paymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        var branch = QBranchEntity.branchEntity;

        var query = queryFactory.select(Projections.bean(PaymentQueryBankFileDTO.class,
                        payment.firstName,
                        payment.lastName,
                        Expressions.asString(command.nationalCode()).as("nationalCode"),
                        payment.amount,
                        payment.periodPersianMonthDate,
                        paymentGroupDetail.depositAccountNumber.as("accountNumber"),
                        payment.alphabetCode,
                        branch.code.as("branchCode"),
                        payment.nationality.as("nationalityCode")))
                .from(payment)
                .join(paymentGroupDetail).on(payment.id.eq(paymentGroupDetail.payment.id))
                .join(branch).on(payment.referencedPayment.branch.id.eq(branch.id))
                .where(paymentGroupDetail.paymentGroup.id.eq(paymentGroupId));

        if (!CollectionUtils.isEmpty(fileSelectedDTO.getLastStatusIn())) {
            query.where(payment.lastStatus.in(fileSelectedDTO.getLastStatusIn()));
        }

        if (!CollectionUtils.isEmpty(fileSelectedDTO.getLastStatusNotIn())) {
            query.where(payment.lastStatus.notIn(fileSelectedDTO.getLastStatusNotIn()));
        }

        return query.stream();

    }

    private Stream<PaymentQueryBankFileDTO> getAsStreamAggregated(Long paymentGroupId, StatusAndNationalityConditionDto fileSelectedDTO, AggregatedPaymentQueryFileBankCommand command) {
        var payment = QPaymentEntity.paymentEntity;
        var paymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;

        var query = queryFactory.select(payment.amount.sum().coalesce(0L), paymentGroupDetail.depositAccountNumber)
                .from(payment)
                .join(paymentGroupDetail)
                .on(payment.id.eq(paymentGroupDetail.payment.id))
                .groupBy(paymentGroupDetail.paymentGroup.id, paymentGroupDetail.depositAccountNumber)
                .where(paymentGroupDetail.paymentGroup.id.eq(paymentGroupId));

        if (!CollectionUtils.isEmpty(fileSelectedDTO.getLastStatusIn())) {
            query.where(payment.lastStatus.in(fileSelectedDTO.getLastStatusIn()));
        }

        if (!CollectionUtils.isEmpty(fileSelectedDTO.getLastStatusNotIn())) {
            query.where(payment.lastStatus.notIn(fileSelectedDTO.getLastStatusNotIn()));
        }

        return query.stream().map(item -> {
            var paymentQueryBankFileDTO = new PaymentQueryBankFileDTO();
            paymentQueryBankFileDTO.setAmount(item.get(payment.amount.sum().coalesce(0L)));
            paymentQueryBankFileDTO.setAccountNumber(item.get(paymentGroupDetail.depositAccountNumber));
            paymentQueryBankFileDTO.setNationalCode(command.nationalCode());
            paymentQueryBankFileDTO.setFirstName(command.name());
            paymentQueryBankFileDTO.setLastName(command.name());
            return paymentQueryBankFileDTO;
        });
    }
}
