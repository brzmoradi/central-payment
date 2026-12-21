package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.PaymentGroupSearchParamsPdf;
import ir.tamin.finance.payment.dto.PaymentSearchParamsPdf;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationByPeopleResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationWithAlphabetResult;
import ir.tamin.finance.payment.dto.payment.PaymentPdfReportResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

import java.util.List;

public interface PdfService {
    void checkDateFilters(PagedCommand pagedCommand, String fromDate, String toDate);

    String generatePaymentGroupPdfBankBased(List<PaymentGroupResult> list, PaymentGroupSearchParamsPdf searchParams);

    String generatePaymentGroupPdfMartyrFoundationBased(List<PaymentGroupResult> list, PaymentGroupSearchParamsPdf searchParams);

    String generateProvincesPaymentsPdf(List<PaymentPdfReportResult> list, PaymentSearchParamsPdf searchParams);

    String generateBranchesPaymentsPdf(List<PaymentPdfReportResult> list, PaymentSearchParamsPdf searchParams);

    String generatePaymentPdfByBankAndAlphabetAndCustomField(List<PaymentCalculationWithAlphabetResult> list, String listName, String variableColumn,
                                                             SystemTypeEnum systemTypeEnum);

    String generatePaymentPdfByBankAndCustomField(List<PaymentCalculationResult> list, String listName, String variableColumn,
                                                  SystemTypeEnum systemTypeEnum);

    String generatePensionPaymentsPdfByPeople(List<PaymentCalculationByPeopleResult> list, SystemTypeEnum systemTypeEnum);

}
