package ir.tamin.finance.payment.service.report;

import ir.tamin.finance.payment.dto.payment.PaymentGroupDetailCalculateBranchReportDTO;
import ir.tamin.finance.payment.dto.payment.PaymentGroupDetailCalculateProvinceReportDTO;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;

import java.util.List;

public interface PaymentGroupDetailReportProvinceAndBranchPdfService {

    String PaymentGroupDetailByProvince(List<PaymentGroupDetailCalculateProvinceReportDTO> list, PaymentGroupResult paymentGroupResult) throws Exception;

    String PaymentGroupDetailByBranch(List<PaymentGroupDetailCalculateBranchReportDTO> branchReportDTOS, PaymentGroupResult paymentGroupResult) throws Exception;
}
