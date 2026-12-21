package ir.tamin.finance.payment.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCountRejectTypeDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentQueryWithPaymentGroupDTO;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.enums.ReturnStage;

import java.util.List;

public interface RejectedPaymentQueryDslRepository {

    List<RejectedPaymentQueryWithPaymentGroupDTO> getWithPaymentGroup(Long paymentGroupId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus);
    List<RejectedPaymentQueryWithPaymentGroupDTO> getWithPaymentGroupIdAndRejectedPaymentId(Long paymentGroupId, List<Long> rejectedPaymentId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus);
    List<RejectedPaymentCountRejectTypeDTO> getRejectTypesCountWithPaymentGroup(Long paymentGroupId, Integer systemTypeId, RejectionStatus rejectionStatus);
    RejectedPaymentCountRejectTypeDTO getCountWithPaymentGroup(Long paymentGroupId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus);
    RejectedPaymentCountRejectTypeDTO getCountWithPaymentGroup(BooleanExpression predicate);
    long setStatus(JPAQuery<Long> selectedIds, RejectionStatus rejectionStatus , String decidedBy, ReturnStage returnStage);
    JPAQuery<Long> getSelectedPaymentIds(Long paymentGroupId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus);
    JPAQuery<Long> getSelectedPaymentIds(BooleanExpression predicate);
    JPAQuery<Long> getSelectedIds(Long paymentGroupId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus);
    JPAQuery<Long> getSelectedIds(BooleanExpression predicate);
    long updateRejectionStatus(JPAQuery<Long> selectedIds, RejectionStatus rejectStatus);
    BooleanExpression getPredicate(Long paymentGroupId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus);

    long getCount(JPAQuery<Long> query);
}
