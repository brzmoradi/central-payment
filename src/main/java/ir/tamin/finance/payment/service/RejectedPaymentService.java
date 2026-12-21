package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.rejectedpayment.CreateRejectedPaymentResult;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCalculateDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCreationCommand;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentResult;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.enums.ReturnStage;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

import java.util.List;

public interface RejectedPaymentService<R extends RejectedPaymentResult> {

    CreateRejectedPaymentResult createRejectedPayment(RejectedPaymentCreationCommand cmd);

    PagedResult<R> search(PagedCommand cmd);

    PagedResult<R> searchWithGroupId(Long paymentGroupId, PagedCommand cmd);

    SystemTypeEnum getSystemType();

    RejectedPaymentCalculateDTO calculationRejectedPayment(Long paymentGroupId, PagedCommand cmd);

    RejectedPaymentCalculateDTO calculationRejectedPayment(PagedCommand cmd);

    void approveRejectedPaymentWithNoGroup(List<Long> ids);

    void removeRejectedPaymentWithNoGroup(List<Long> ids);

    void setStatus(Long id, RejectionStatus rejectionStatus, ReturnStage returnStage);

    boolean hasPendingRejectedPayment(Long paymentGroupId);

    boolean hasPendingRejectedPayment(List<Long> paymentIds);
}
