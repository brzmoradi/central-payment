package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.entity.QAlphabetEntity;
import ir.tamin.finance.payment.entity.QBankEntity;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QPensionPaymentEntity;
import ir.tamin.finance.payment.entity.QProvinceEntity;
import ir.tamin.finance.payment.entity.QSubSystemTypeEntity;
import ir.tamin.finance.payment.entity.report.QTemporaryPensionPaymentReportEntity;
import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.repository.report.PensionIssuanceReportRepository;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.finance.payment.util.QueryDslDateUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class PensionIssuanceReportRepositoryImpl implements PensionIssuanceReportRepository {

    private final JPAQueryFactory queryFactory;
    private final MessageResourceHelper messageResourceHelper;

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public Long insertDataInTemporaryReport(Long paymentGroupId) {
        var qTemporaryReport = QTemporaryPensionPaymentReportEntity.temporaryPensionPaymentReportEntity;
        var qPayment = QPaymentEntity.paymentEntity;
        var qPensionPayment = QPensionPaymentEntity.pensionPaymentEntity;
        var qPaymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        var qBranchEntity = QBranchEntity.branchEntity;
        var qProvinceEntity = QProvinceEntity.provinceEntity;
        var qSubSystemTypeEntity = QSubSystemTypeEntity.subSystemTypeEntity;
        var alphabetSub = new QAlphabetEntity("alphabetSub");
        var qBankEntity = QBankEntity.bankEntity;

        return queryFactory.insert(qTemporaryReport)
                .columns(
                        qTemporaryReport.id,
                        qTemporaryReport.paymentId,
                        qTemporaryReport.firstName,
                        qTemporaryReport.lastName,
                        qTemporaryReport.alphabetCode,
                        qTemporaryReport.alphabetLetter,
                        qTemporaryReport.nationalCode,
                        qTemporaryReport.coworker,
                        qTemporaryReport.nationality,
                        qTemporaryReport.amount,
                        qTemporaryReport.branchCode,
                        qTemporaryReport.branchTitle,
                        qTemporaryReport.subSystemCode,
                        qTemporaryReport.subSystemTitle,
                        qTemporaryReport.provinceCode,
                        qTemporaryReport.provinceName,
                        qTemporaryReport.pensionerNumber,
                        qTemporaryReport.bankCode,
                        qTemporaryReport.bankTitle,
                        qTemporaryReport.cityCode,
                        qTemporaryReport.cityName,
                        qTemporaryReport.calculateStartPersianDate,
                        qTemporaryReport.calculateEndPersianDate,
                        qTemporaryReport.branchManagerConfirmUser,
                        qTemporaryReport.branchManagerConfirmPersianDate,
                        qTemporaryReport.pensionConfirmUser,
                        qTemporaryReport.pensionConfirmPersianDate,
                        qTemporaryReport.financialConfirmUser,
                        qTemporaryReport.financialConfirmPersianDate,
                        qTemporaryReport.lastStatus
                )
                .select(
                        SQLExpressions.select(
                                        qPaymentGroupDetail.id,
                                        qPayment.id,
                                        qPayment.firstName,
                                        qPayment.lastName,
                                        qPayment.alphabetCode,
                                        SQLExpressions
                                                .select(alphabetSub.alphabetLetter.max())
                                                .from(alphabetSub)
                                                .where(alphabetSub.alphabetCode.eq(qPayment.alphabetCode)),
                                        qPayment.nationalCode,
                                        new CaseBuilder()
                                                .when(qPensionPayment.coworker.eq(true))
                                                .then("همکار")
                                                .otherwise("غیر همکار"),
                                        new CaseBuilder()
                                                .when(qPayment.nationality.eq(NationalityEnum.IRANIAN.getValue()))
                                                .then("ایرانی")
                                                .otherwise("غیر ایرانی"),
                                        qPayment.amount,
                                        qBranchEntity.code,
                                        qBranchEntity.name,
                                        qSubSystemTypeEntity.code,
                                        qSubSystemTypeEntity.title,
                                        qProvinceEntity.code,
                                        qProvinceEntity.name,
                                        qPensionPayment.pensionerNumber,
                                        qBankEntity.code,
                                        qBankEntity.title,
                                        qBranchEntity.city.code,
                                        qBranchEntity.city.name,
                                        QueryDslDateUtils.formatPersianDate(qPayment.calculateStartPersianDate),
                                        QueryDslDateUtils.formatPersianDate(qPayment.calculateEndPersianDate),
                                        qPensionPayment.branchManagerConfirmUser,
                                        QueryDslDateUtils.toPersianDate(qPensionPayment.branchManagerConfirmDate),
                                        qPensionPayment.pensionConfirmUser,
                                        QueryDslDateUtils.toPersianDate(qPensionPayment.pensionConfirmDate),
                                        qPensionPayment.financialConfirmUser,
                                        QueryDslDateUtils.toPersianDate(qPensionPayment.financialConfirmDate),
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
                                                .otherwise(" ")

                                )
                                .from(qPayment)
                                .join(qPaymentGroupDetail).on(qPayment.id.eq(qPaymentGroupDetail.payment.id))
                                .join(qPensionPayment).on(qPayment.id.eq(qPensionPayment.id))
                                .leftJoin(qBranchEntity).on(qPayment.referencedPayment.branch.id.eq(qBranchEntity.id))
                                .leftJoin(qProvinceEntity).on(qBranchEntity.province.id.eq(qProvinceEntity.id))
                                .leftJoin(qSubSystemTypeEntity).on(qPayment.referencedPayment.subSystem.id.eq(qSubSystemTypeEntity.id))
                                .leftJoin(qBankEntity).on(qPensionPayment.referencedPayment.bank.id.eq(qBankEntity.id))
                                .where(qPaymentGroupDetail.paymentGroup.id.eq(paymentGroupId))
                )
                .execute();
    }
}
