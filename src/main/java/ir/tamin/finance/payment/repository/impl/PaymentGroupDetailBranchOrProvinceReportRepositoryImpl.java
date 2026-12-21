package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.payment.PaymentGroupDetailCalculateBranchReportDTO;
import ir.tamin.finance.payment.dto.payment.PaymentGroupDetailCalculateProvinceReportDTO;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QProvinceEntity;
import ir.tamin.finance.payment.repository.PaymentGroupDetailBranchOrProvinceReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Repository
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentGroupDetailBranchOrProvinceReportRepositoryImpl implements PaymentGroupDetailBranchOrProvinceReportRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public List<PaymentGroupDetailCalculateProvinceReportDTO> provinceReport(Long paymentGroupId) {
        QPaymentEntity payment = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity paymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        QBranchEntity branch = QBranchEntity.branchEntity;
        QProvinceEntity province = QProvinceEntity.provinceEntity;

        NumberExpression<Long> sumAmount = payment.amount.sum().coalesce(0L);
        NumberExpression<Long> count = payment.count();
        StringExpression provinceName = province.name;
        StringExpression provinceCode = province.code;

        return queryFactory
                .select(
                        provinceCode,
                        provinceName,
                        count,
                        sumAmount
                )
                .from(payment)
                .join(paymentGroupDetail)
                .on(payment.id.eq(paymentGroupDetail.payment.id))
                .join(branch)
                .on(payment.referencedPayment.branch.id.eq(branch.id))
                .join(province)
                .on(branch.province.id.eq(province.id))
                .where(paymentGroupDetail.paymentGroup.id.eq(paymentGroupId))
                .groupBy(province.name, province.code)
                .stream().map(tuple -> new PaymentGroupDetailCalculateProvinceReportDTO(
                        tuple.get(provinceCode),
                        tuple.get(provinceName),
                        tuple.get(count),
                        tuple.get(sumAmount)
                )).toList();
    }

    @Override
    public List<PaymentGroupDetailCalculateBranchReportDTO> branchReport(Long paymentGroupId) {

        QPaymentEntity payment = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity paymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        QBranchEntity branch = QBranchEntity.branchEntity;

        NumberExpression<Long> sumAmount = payment.amount.sum().coalesce(0L).as("sumAmount");
        NumberExpression<Long> count = payment.count().as("count");
        StringExpression branchName = branch.name.as("branchName");
        StringExpression branchCode = branch.code.as("branchCode");

        return queryFactory
                .select(
                        branchCode,
                        branchName,
                        count,
                        sumAmount
                )
                .from(payment)
                .join(paymentGroupDetail)
                .on(payment.id.eq(paymentGroupDetail.payment.id))
                .join(branch)
                .on(payment.referencedPayment.branch.id.eq(branch.id))
                .where(paymentGroupDetail.paymentGroup.id.eq(paymentGroupId))
                .groupBy(branch.name, branch.code)
                .stream().map(tuple -> new PaymentGroupDetailCalculateBranchReportDTO(
                        tuple.get(branchCode),
                        tuple.get(branchName),
                        tuple.get(count),
                        tuple.get(sumAmount)
                )).toList();
    }
}
