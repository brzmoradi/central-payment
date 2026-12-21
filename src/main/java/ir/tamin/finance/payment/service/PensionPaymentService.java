package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.createlist.PensionPaymentGroupCreateCommand;
import ir.tamin.finance.payment.dto.payment.PensionPaymentCommand;
import ir.tamin.finance.payment.dto.payment.PensionPaymentReportByPersonCommand;
import ir.tamin.finance.payment.dto.payment.PensionPaymentReportByPersonResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import org.springframework.data.domain.PageRequest;

public interface PensionPaymentService {
    PensionPaymentResult createPensionPayment(PensionPaymentCommand pensionPaymentCommand);

    PensionPaymentResult getPensionPaymentById(Long id);

    String generatePensionPaymentPdfByBankProvince(PensionPaymentGroupCreateCommand command);

    String generatePensionPaymentPdfByBankBranch(PensionPaymentGroupCreateCommand command);

    String generatePensionPaymentPdfByBankBranchAlphabet(PensionPaymentGroupCreateCommand command);

    String generatePensionPaymentPdfByBankProvinceAlphabet(PensionPaymentGroupCreateCommand command);

    String generatePensionPaymentPdfByPeople(PensionPaymentGroupCreateCommand command);

    PagedResult<PensionPaymentReportByPersonResult> getDetailedReportByPerson(
            PensionPaymentReportByPersonCommand requestCommand, PageRequest pageRequest);
}
