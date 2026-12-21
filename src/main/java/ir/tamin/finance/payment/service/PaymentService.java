package ir.tamin.finance.payment.service;


import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.payment.PaymentBranchResult;
import ir.tamin.finance.payment.dto.payment.PaymentProvinceResult;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.payment.UpdatePaymentLastStatusCommand;
import ir.tamin.finance.payment.enums.PaymentStatus;

public interface PaymentService {

    long UpdateLastStatusByPaymentGroupId(UpdatePaymentLastStatusCommand updatePaymentLastStatusCommand);

    PaymentResult getPaymentById(Long id);

    PaymentResult lastStatusUpdate(Long id, PaymentStatus status);

    long lastStatusUpdate(JPAQuery<Long> selectedPaymentIds, PaymentStatus paymentStatus);

    PagedResult<PaymentResult> getPaymentsByGroupId(Long groupId, PagedCommand pagedCommand);

    PagedResult<PaymentProvinceResult> searchProvincesPayments(PagedCommand pagedCommand);

    String generatePDFBySearchProvincesPayments(PagedCommand pagedCommand) throws Exception;

    String generatePDFBySearchBranchesPayments(PagedCommand pagedCommand) throws Exception;

    PagedResult<PaymentBranchResult> searchBranchesPayments(PagedCommand pagedCommand);
}
