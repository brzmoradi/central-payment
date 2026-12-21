package ir.tamin.finance.payment.repository.customerclub;

import com.querydsl.core.Tuple;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.core.types.dsl.SimpleExpression;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.dto.rejectedpayment.CustomerClubRejectedPaymentDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCalculateDTO;
import ir.tamin.finance.payment.entity.QBankEntity;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QCustomerClubPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupEntity;
import ir.tamin.finance.payment.entity.QRejectedPaymentEntity;
import ir.tamin.finance.payment.entity.customerclub.QCustomerClubApplicationTypeEntity;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.RejectedPaymentNativeQueryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class CustomerClubRejectedPaymentNativeQueryRepositoryImpl implements RejectedPaymentNativeQueryRepository<CustomerClubRejectedPaymentDTO> {

    protected final JPAQueryFactory queryFactory;

    QRejectedPaymentEntity rejectedPayment = QRejectedPaymentEntity.rejectedPaymentEntity;
    QCustomerClubPaymentEntity qCustomerClubPaymentEntity = QCustomerClubPaymentEntity.customerClubPaymentEntity;
    QPaymentGroupDetailEntity paymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
    QPaymentGroupEntity qPaymentGroup = QPaymentGroupEntity.paymentGroupEntity;
    QPaymentEntity qPayment = QPaymentEntity.paymentEntity;
    QBankEntity bank = QBankEntity.bankEntity;
    QBranchEntity branch = QBranchEntity.branchEntity;
    QCustomerClubApplicationTypeEntity qCustomerClubApplicationType = QCustomerClubApplicationTypeEntity.customerClubApplicationTypeEntity;


    NumberExpression<Long> rejectedPaymentId = rejectedPayment.id.as("id");
    NumberExpression<Long> paymentId = qCustomerClubPaymentEntity.id.as("payment_id");
    StringExpression branchName = branch.name.as("branch_name");
    StringExpression branchCode = branch.code.as("branch_code");

    StringExpression bankCode = bank.code.as("bank_code");
    StringExpression bankTitle = bank.title.as("bank_title");
    StringExpression nationalCode = qCustomerClubPaymentEntity.nationality.as("national_code");
    NumberExpression<Long> paymentGroupId = rejectedPayment.paymentGroup.id.as("payment_group_id");

    SimpleExpression<Long> totalCount = SQLExpressions.count().over().as("total_count");

    @Override
    public Page<CustomerClubRejectedPaymentDTO> get(Integer systemTypeId, Predicate predicate, OrderSpecifier[] orderSpecifiers, Pageable pageable) {

        List<Tuple> resultTuple = queryFactory.select(
                        rejectedPaymentId,
                        paymentId,
                        qCustomerClubPaymentEntity.insuranceNumber,
                        branchName,
                        branchCode,
                        qCustomerClubPaymentEntity.amount,
                        qCustomerClubPaymentEntity.accountNumber,
                        rejectedPayment.createdDate,
                        rejectedPayment.createdBy,
                        bankCode,
                        bankTitle,
                        qCustomerClubPaymentEntity.firstName,
                        qCustomerClubPaymentEntity.lastName,
                        qCustomerClubPaymentEntity.nationality,
                        qCustomerClubPaymentEntity.nationalCode,
                        nationalCode,
                        qCustomerClubPaymentEntity.referenceId,
                        paymentGroupId,
                        rejectedPayment.rejectType,
                        rejectedPayment.description,
                        rejectedPayment.rejectReasonType,
                        rejectedPayment.rejectStatus,
                        qPaymentGroup.lastStatus,
                        qCustomerClubPaymentEntity.loanNumber,
                        qCustomerClubPaymentEntity.installmentNumber,
                        qCustomerClubPaymentEntity.storeId,
                        qCustomerClubPaymentEntity.storeName,
                        qCustomerClubPaymentEntity.applicationType,
                        qCustomerClubApplicationType.title,
                        qCustomerClubPaymentEntity.invoiceId,
                        totalCount
                )
                .from(rejectedPayment)
                .join(qCustomerClubPaymentEntity).on(rejectedPayment.payment.id.eq(qCustomerClubPaymentEntity.id))
                .leftJoin(paymentGroupDetail)
                .on(paymentGroupDetail.payment.id.eq(qCustomerClubPaymentEntity.id))
                .leftJoin(bank).on(qCustomerClubPaymentEntity.referencedPayment.bank.id.eq(bank.id))
                .leftJoin(branch).on(qCustomerClubPaymentEntity.referencedPayment.branch.id.eq(branch.id))
                .leftJoin(qCustomerClubApplicationType).on(qCustomerClubPaymentEntity.applicationType.eq(qCustomerClubApplicationType.code))
                .leftJoin(qPaymentGroup).on(paymentGroupDetail.paymentGroup.id.eq(qPaymentGroup.id))
                .where(predicate)
                .where(qCustomerClubPaymentEntity.referencedPayment.system.id.eq(systemTypeId))
                .orderBy(orderSpecifiers)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        return new PageImpl<>(
                resultTuple.stream().map(this::fromTuple).collect(Collectors.toList()),
                pageable,
                resultTuple.stream().findFirst().map(t -> t.get(totalCount)).orElse(0L)
        );
    }

    private CustomerClubRejectedPaymentDTO fromTuple(Tuple tuple) {
        CustomerClubRejectedPaymentDTO result = new CustomerClubRejectedPaymentDTO();
        result.setId(tuple.get(rejectedPaymentId));
        result.setPaymentId(tuple.get(paymentId));
        result.setInsuranceNumber(tuple.get(qCustomerClubPaymentEntity.insuranceNumber));
        result.setBranchName(tuple.get(branchName));
        result.setBranchCode(tuple.get(branchCode));
        result.setCreatedDate(tuple.get(rejectedPayment.createdDate));
        result.setCreatedBy(tuple.get(rejectedPayment.createdBy));
        result.setAmount(tuple.get(qCustomerClubPaymentEntity.amount));
        result.setAccountNumber(tuple.get(qCustomerClubPaymentEntity.accountNumber));
        result.setBankCode(tuple.get(bankCode));
        result.setRejectStatus(tuple.get(rejectedPayment.rejectStatus));
        result.setBankTitle(tuple.get(bankTitle));
        result.setPaymentGroupStatus(tuple.get(qPaymentGroup.lastStatus));
        result.setNationality(tuple.get(qCustomerClubPaymentEntity.nationality));
        result.setFirstName(tuple.get(qCustomerClubPaymentEntity.firstName));
        result.setLastName(tuple.get(qCustomerClubPaymentEntity.lastName));
        result.setNationalCode(tuple.get(qCustomerClubPaymentEntity.nationalCode));
        result.setReferenceId(tuple.get(qCustomerClubPaymentEntity.referenceId));
        result.setPaymentGroupId(tuple.get(paymentGroupId));
        result.setCreatedDate(tuple.get(rejectedPayment.createdDate));
        result.setRejectType(tuple.get(rejectedPayment.rejectType));
        result.setDescription(tuple.get(rejectedPayment.description));
        result.setLoanNumber(tuple.get(qCustomerClubPaymentEntity.loanNumber));
        result.setInstallmentNumber(tuple.get(qCustomerClubPaymentEntity.installmentNumber));
        result.setApplicationTypeCode(tuple.get(qCustomerClubPaymentEntity.applicationType));
        result.setStoreId(tuple.get(qCustomerClubPaymentEntity.storeId));
        result.setStoreName(tuple.get(qCustomerClubPaymentEntity.storeName));
        result.setInvoiceId(tuple.get(qCustomerClubPaymentEntity.invoiceId));
        result.setApplicationTypeCode(tuple.get(qCustomerClubPaymentEntity.applicationType));
        result.setApplicationTypeTitle(tuple.get(qCustomerClubApplicationType.title));
        result.setRejectReasonType(tuple.get(rejectedPayment.rejectReasonType));
        return result;
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }

    @Override
    public RejectedPaymentCalculateDTO calculate(Integer systemTypeId, Predicate predicate) {
        return queryFactory
                .select(Projections.constructor(
                        RejectedPaymentCalculateDTO.class,
                        rejectedPayment.count().coalesce(0L),
                        qPayment.amount.sum().coalesce(0L)
                ))
                .from(rejectedPayment)
                .join(rejectedPayment.payment, qPayment)
                .join(qPayment.groupDetail, paymentGroupDetail)
                .where(
                        predicate,
                        qPayment.referencedPayment.system.id.eq(systemTypeId)
                )
                .fetchOne();
    }

    @Override
    public RejectedPaymentCalculateDTO calculateByGroupId(Integer systemTypeId, Long paymentGroupId, Predicate predicate) {
       return queryFactory
                .select(Projections.constructor(
                        RejectedPaymentCalculateDTO.class,
                        rejectedPayment.count(),
                        qPayment.amount.sum().coalesce(0L)
                ))
                .from(rejectedPayment)
                .join(rejectedPayment.payment, qPayment)
                .where(
                        predicate,
                        rejectedPayment.systemType.id.eq(systemTypeId),
                        rejectedPayment.paymentGroup.id.eq(paymentGroupId)
                )
                .fetchOne();
    }
}
