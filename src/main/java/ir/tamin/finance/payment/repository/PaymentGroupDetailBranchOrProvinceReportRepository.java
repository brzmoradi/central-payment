package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.dto.payment.PaymentGroupDetailCalculateBranchReportDTO;
import ir.tamin.finance.payment.dto.payment.PaymentGroupDetailCalculateProvinceReportDTO;

import java.util.List;

public interface PaymentGroupDetailBranchOrProvinceReportRepository {

    List<PaymentGroupDetailCalculateProvinceReportDTO> provinceReport(Long paymentGroupId);

    List<PaymentGroupDetailCalculateBranchReportDTO> branchReport(Long paymentGroupId);
}
