package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.payment.ChequeResult;
import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupQueryCommand;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupCalculateUpdateCmd;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentStatus;

public interface PaymentGroupService {
    PaymentGroupResult createPaymentGroup(CreatePaymentGroupQueryCommand createPaymentGroupQueryCommand);

    PagedResult<PaymentGroupResult> search(PagedCommand pagedCommand);

    PaymentGroupResult getById(Long id);

    Boolean isStatusBeforeChequeIssued(Long paymentGroupId);

    String generatePDFBySearchBankBased(PagedCommand pagedCommand) throws Exception;

    String generatePDFBySearchMartyrFoundationBased(PagedCommand pagedCommand) throws Exception;

    long deletePaymentGroup(Long id);

    PaymentGroupResult updatePaymentGroupCalculation(Long id, PaymentGroupCalculateUpdateCmd createPaymentGroupCommand);

    PaymentGroupResult getPaymentGroupById(Long id);

    PaymentGroupResult setChequeToGroup(Long paymentGroupId, ChequeResult chequeResult);

    void deleteChequeToGroup(Long paymentGroupId);

    void updatePaymentGroupStatus(Long paymentGroupId, PaymentGroupStatus paymentGroupStatus, PaymentStatus paymentStatus);

    void updateLastStatus(Long paymentGroupId, PaymentGroupStatus paymentGroupStatus);
}
