package ir.tamin.finance.payment.service.report;

import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.repository.PaymentGroupDetailBranchOrProvinceReportRepository;
import ir.tamin.finance.payment.rest.dto.common.FileResponse;
import ir.tamin.finance.payment.service.PaymentGroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static ir.tamin.finance.payment.constant.GeneralConstants.PDF_MIME_TYPE;

@Service
@RequiredArgsConstructor
public class PaymentGroupDetailReportServiceImpl implements PaymentGroupDetailReportService {
    private final PaymentGroupDetailReportProvinceAndBranchPdfService pdfService;
    private final PaymentGroupDetailBranchOrProvinceReportRepository repository;
    private final PaymentGroupService paymentGroupService;

    @Override
    public FileResponse reportByBranch(Long paymentGroupId) throws Exception {
        PaymentGroupResult paymentGroupResult = paymentGroupService.getById(paymentGroupId);
        var paymentGroupDetailCalculateBranchReportDTOS = repository.branchReport(paymentGroupId);
        var base64 = pdfService.PaymentGroupDetailByBranch(paymentGroupDetailCalculateBranchReportDTOS, paymentGroupResult);
        return new FileResponse(base64, PDF_MIME_TYPE);
    }

    @Override
    public FileResponse reportByProvince(Long paymentGroupId) throws Exception {
        PaymentGroupResult paymentGroupResult = paymentGroupService.getById(paymentGroupId);
        var paymentGroupDetailCalculateBranchReportDTOS = repository.provinceReport(paymentGroupId);
        var base64 = pdfService.PaymentGroupDetailByProvince(paymentGroupDetailCalculateBranchReportDTOS, paymentGroupResult);
        return new FileResponse(base64, PDF_MIME_TYPE);
    }
}
