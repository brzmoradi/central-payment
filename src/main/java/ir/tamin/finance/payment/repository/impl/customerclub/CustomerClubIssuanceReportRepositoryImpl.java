package ir.tamin.finance.payment.repository.impl.customerclub;

import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.entity.QCustomerClubPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QSubSystemTypeEntity;
import ir.tamin.finance.payment.entity.customerclub.QCustomerClubApplicationTypeEntity;
import ir.tamin.finance.payment.entity.report.QTemporaryCustomerClubPaymentReportEntity;
import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.repository.report.customerclub.CustomerClubIssuanceReportRepository;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Repository
@RequiredArgsConstructor
public class CustomerClubIssuanceReportRepositoryImpl implements CustomerClubIssuanceReportRepository {

    private final JPAQueryFactory queryFactory;
    private final MessageResourceHelper messageResourceHelper;

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public Long insertDataInTemporaryReport(Long paymentGroupId) {

        var qTemporaryReport = QTemporaryCustomerClubPaymentReportEntity.temporaryCustomerClubPaymentReportEntity;
        var qPayment = QPaymentEntity.paymentEntity;
        var qCustomerClubPayment = QCustomerClubPaymentEntity.customerClubPaymentEntity;
        var qPaymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        var qSubSystemTypeEntity = QSubSystemTypeEntity.subSystemTypeEntity;
        var qCustomerClubApplicationTypeEntity = QCustomerClubApplicationTypeEntity.customerClubApplicationTypeEntity;

        return queryFactory.insert(qTemporaryReport)
                .columns(
                        qTemporaryReport.id,
                        qTemporaryReport.paymentId,
                        qTemporaryReport.firstName,
                        qTemporaryReport.lastName,
                        qTemporaryReport.nationalCode,
                        qTemporaryReport.nationality,
                        qTemporaryReport.amount,
                        qTemporaryReport.subSystemCode,
                        qTemporaryReport.subSystemTitle,
                        qTemporaryReport.applicationType,
                        qTemporaryReport.installmentNumber,
                        qTemporaryReport.loanNumber,
                        qTemporaryReport.lastStatus
                ).select(
                        SQLExpressions.select(
                                        qPaymentGroupDetail.id,
                                        qPayment.id,
                                        qPayment.firstName,
                                        qPayment.lastName,
                                        qPayment.nationalCode,
                                        new CaseBuilder()
                                                .when(qPayment.nationality.eq(NationalityEnum.IRANIAN.getValue()))
                                                .then("ایرانی")
                                                .otherwise("غیر ایرانی"),
                                        qPayment.amount,
                                        qSubSystemTypeEntity.code,
                                        qSubSystemTypeEntity.title,
                                        qCustomerClubApplicationTypeEntity.title,
                                        qCustomerClubPayment.installmentNumber,
                                        qCustomerClubPayment.loanNumber,
                                        new CaseBuilder()
                                                .when(qPayment.lastStatus.eq(PaymentStatus.INIT))
                                                .then(messageResourceHelper.getMessage(PaymentStatus.INIT.getClass().getName() + "." + PaymentStatus.INIT.name()))
                                                .when(qPayment.lastStatus.eq(PaymentStatus.GROUPED))
                                                .then(messageResourceHelper.getMessage(PaymentStatus.GROUPED.getClass().getName() + "." + PaymentStatus.GROUPED.name()))
                                                .when(qPayment.lastStatus.eq(PaymentStatus.SENT_TO_SYSTEM))
                                                .then(messageResourceHelper.getMessage(PaymentStatus.SENT_TO_SYSTEM.getClass().getName() + "." + PaymentStatus.SENT_TO_SYSTEM.name()))
                                                .when(qPayment.lastStatus.eq(PaymentStatus.SYSTEM_VERIFIED))
                                                .then(messageResourceHelper.getMessage(PaymentStatus.SYSTEM_VERIFIED.getClass().getName() + "." + PaymentStatus.SYSTEM_VERIFIED.name()))
                                                .when(qPayment.lastStatus.eq(PaymentStatus.SYSTEM_NOT_VERIFIED))
                                                .then(messageResourceHelper.getMessage(PaymentStatus.SYSTEM_NOT_VERIFIED.getClass().getName() + "." + PaymentStatus.SYSTEM_NOT_VERIFIED.name()))
                                                .when(qPayment.lastStatus.eq(PaymentStatus.BANK_REJECTED))
                                                .then(messageResourceHelper.getMessage(PaymentStatus.BANK_REJECTED.getClass().getName() + "." + PaymentStatus.BANK_REJECTED.name()))
                                                .when(qPayment.lastStatus.eq(PaymentStatus.PAID))
                                                .then(messageResourceHelper.getMessage(PaymentStatus.PAID.getClass().getName() + "." + PaymentStatus.PAID.name()))
                                                .otherwise(" "))
                                .from(qPayment)
                                .join(qCustomerClubPayment).on(qPayment.id.eq(qCustomerClubPayment.id))
                                .join(qPaymentGroupDetail).on(qPayment.id.eq(qPaymentGroupDetail.payment.id))
                                .join(qSubSystemTypeEntity).on(qPayment.referencedPayment.subSystem.id.eq(qSubSystemTypeEntity.id))
                                .join(qCustomerClubApplicationTypeEntity).on(qCustomerClubPayment.applicationType.eq(qCustomerClubApplicationTypeEntity.code))
                                .where(qPaymentGroupDetail.paymentGroup.id.eq(paymentGroupId))
                )
                .execute();
    }
}
