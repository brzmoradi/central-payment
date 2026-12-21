package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.rest.dto.common.FileResponse;
import ir.tamin.finance.payment.service.report.PaymentGroupDetailReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${central-payment.version}/payments-group")
@RequiredArgsConstructor
public class PaymentGroupDetailReportController {

    private final PaymentGroupDetailReportService service;


    @GetMapping("/{groupId}/report/branch/pdf")
    public ApiResponse<FileResponse> reportBranches(@PathVariable Long groupId) throws Exception {
        FileResponse fileResponse = service.reportByBranch(groupId);
        return ApiResponse.ok(fileResponse);
    }

    @GetMapping("/{groupId}/report/province/pdf")
    public ApiResponse<FileResponse> reportProvince(@PathVariable Long groupId) throws Exception {
        FileResponse fileResponse = service.reportByProvince(groupId);
        return ApiResponse.ok(fileResponse);
    }

}
