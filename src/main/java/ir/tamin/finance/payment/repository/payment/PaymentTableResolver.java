package ir.tamin.finance.payment.repository.payment;

import com.querydsl.core.types.PathMetadata;
import com.querydsl.core.types.PathMetadataFactory;
import com.querydsl.core.types.dsl.DateTimePath;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.EnumPath;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.core.types.dsl.StringPath;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.PaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QBankEntity;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QChequeEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QProvinceEntity;
import ir.tamin.finance.payment.entity.QSubSystemTypeEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

import java.time.LocalDateTime;

public interface PaymentTableResolver<E extends PaymentEntity> {
    EntityPathBase<E> table();

    SystemTypeEnum getSystemType();

    NumberPath<Long> id();

    QPaymentEntity superPaymentTable();

    Class<E> getEntityType();

    default StringPath firstName() {
        return superPaymentTable().firstName;
    }

    default StringPath lastName() {
        return superPaymentTable().lastName;
    }

    default StringPath nationalCode() {
        return superPaymentTable().nationalCode;
    }

    default NumberPath<Long> amount() {
        return superPaymentTable().amount;
    }

    default NumberPath<Integer> bankId() {
        return superPaymentTable().referencedPayment.bank.id;
    }

    default NumberPath<Integer> alphabetCode() {
        return superPaymentTable().alphabetCode;
    }

    default NumberPath<Integer> systemTypeId() {
        return superPaymentTable().referencedPayment.system.id;
    }

    default NumberPath<Integer> subSystemTypeId() {
        return superPaymentTable().referencedPayment.subSystem.id;
    }

    default QSubSystemTypeEntity subSystemType() {
        return superPaymentTable().referencedPayment.subSystem;
    }

    default QBranchEntity branch() {
        return superPaymentTable().referencedPayment.branch;
    }

    default QProvinceEntity province() {
        QBranchEntity branch = superPaymentTable().referencedPayment.branch;
        if (branch != null && branch.province == null) {
            PathMetadata metadata = PathMetadataFactory.forProperty(branch, "province");
            return new QProvinceEntity(metadata);
        }
        return branch != null ? branch.province : null;
    }

    default QBankEntity bank() {
        return superPaymentTable().referencedPayment.bank;
    }

    default NumberPath<Long> paymentGroupDetailId() {
        return QPaymentGroupDetailEntity.paymentGroupDetailEntity.payment.id;
    }

    default NumberPath<Long> paymentGroupDetailGroupId() {
        return QPaymentGroupDetailEntity.paymentGroupDetailEntity.paymentGroup.id;
    }

    default StringPath paymentGroupDetailGroupDepositAccountNumber() {
        return QPaymentGroupDetailEntity.paymentGroupDetailEntity.depositAccountNumber;
    }

    default EntityPathBase<PaymentGroupDetailEntity> paymentGroupDetail() {
        return QPaymentGroupDetailEntity.paymentGroupDetailEntity;
    }

    default NumberPath<Long> paymentGroupDetailIdSpec() {
        return QPaymentGroupDetailEntity.paymentGroupDetailEntity.id;
    }

    default StringPath insuranceNumber() {
        return superPaymentTable().insuranceNumber;
    }

    default StringPath nationality() {
        return superPaymentTable().nationality;
    }

    default StringPath accountNumber() {
        return superPaymentTable().accountNumber;
    }

    default NumberPath<Long> calculateStartDate() {
        return superPaymentTable().calculateStartPersianDate;
    }

    default NumberPath<Long> calculateEndDate() {
        return superPaymentTable().calculateEndPersianDate;
    }

    default EnumPath<PaymentStatus> lastStatus() {
        return superPaymentTable().lastStatus;
    }

    default QChequeEntity cheque() {
        return superPaymentTable().groupDetail.paymentGroup.cheque;
    }

    default StringPath referenceId() {
        return superPaymentTable().referenceId;
    }

    default DateTimePath<LocalDateTime> referenceDate() {
        return superPaymentTable().referenceTime;
    }

    default DateTimePath<LocalDateTime> createdDate() {
        return superPaymentTable().createdDate;
    }

}
